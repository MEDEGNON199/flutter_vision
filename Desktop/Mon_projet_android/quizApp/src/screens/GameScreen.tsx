import React, { useEffect, useRef, useState } from 'react';
import { View, Text, StyleSheet, SafeAreaView, TouchableOpacity, Alert, BackHandler, Animated, Vibration, useWindowDimensions } from 'react-native';
import { StackNavigationProp } from '@react-navigation/stack';
import { RouteProp } from '@react-navigation/native';
import { LinearGradient } from 'expo-linear-gradient';
import { MaterialCommunityIcons, Ionicons } from '@expo/vector-icons';
import { RootStackParamList } from '../navigation/AppNavigator';
import { playCorrectSound, playIncorrectSound } from '../utils/soundManager';
import { finishSessionApi, RemoteQuestion, startSessionApi, submitAnswerApi } from '../services/quizApi';
import { getOrCreateDeviceId } from '../services/deviceId';

type GameScreenNavigationProp = StackNavigationProp<RootStackParamList, 'Game'>;
type GameScreenRouteProp = RouteProp<RootStackParamList, 'Game'>;

interface GameScreenProps {
  navigation: GameScreenNavigationProp;
  route: GameScreenRouteProp;
}

type AnswerState = 'idle' | 'correct' | 'incorrect';
type LocalQuestion = RemoteQuestion & { correctAnswer: string };

export default function GameScreen({ navigation, route }: GameScreenProps) {
  const { width } = useWindowDimensions();
  const compact = width < 380;
  const { category, difficulty } = route.params;

  const [loading, setLoading] = useState(true);
  const [sessionId, setSessionId] = useState<string | null>(null);
  const [deviceId, setDeviceId] = useState<string | null>(null);
  const [questions, setQuestions] = useState<LocalQuestion[]>([]);
  const [currentIndex, setCurrentIndex] = useState(0);
  const [score, setScore] = useState(0);

  const [selectedAnswer, setSelectedAnswer] = useState<string | null>(null);
  const [answerStates, setAnswerStates] = useState<Map<string, AnswerState>>(new Map());
  const [isAnswered, setIsAnswered] = useState(false);
  const [colorAnims, setColorAnims] = useState<Map<string, Animated.Value>>(new Map());
  const pulseAnim = useRef(new Animated.Value(1)).current;

  const [lifelines, setLifelines] = useState({
    reveal: true,
    fiftyFifty: true,
    twoChoices: true,
    callFriend: true,
  });
  const [hiddenOptions, setHiddenOptions] = useState<Set<string>>(new Set());
  const [friendAnswer, setFriendAnswer] = useState<string | null>(null);

  const totalQuestions = questions.length;
  const currentQuestion = questions[currentIndex];

  useEffect(() => {
    const startRemoteGame = async () => {
      try {
        const localDeviceId = await getOrCreateDeviceId();
        const response = await startSessionApi({ category, difficulty, deviceId: localDeviceId });

        const normalizedQuestions: LocalQuestion[] = response.questions.map((q) => ({
          ...q,
          options: q.options.slice(0, 4),
          correctAnswer: q.correctAnswer ?? '',
        }));

        if (normalizedQuestions.some((q) => !q.correctAnswer)) {
          throw new Error('Réponses correctes manquantes dans la session.');
        }

        setDeviceId(localDeviceId);
        setSessionId(response.sessionId);
        setQuestions(normalizedQuestions);
        setCurrentIndex(0);
        setScore(0);
      } catch (error) {
        const message = `${error}`;
        if (message.includes('INSUFFICIENT_QUESTIONS')) {
          Alert.alert(
            'Questions insuffisantes',
            'Cette catégorie/niveau ne contient pas encore assez de questions sur le serveur.',
            [{ text: 'OK', onPress: () => navigation.goBack() }]
          );
          return;
        }
        Alert.alert('Erreur', 'Impossible de démarrer la partie depuis le serveur.', [
          { text: 'OK', onPress: () => navigation.goBack() }
        ]);
      } finally {
        setLoading(false);
      }
    };

    startRemoteGame();
  }, [category, difficulty, navigation]);

  useEffect(() => {
    if (!questions[currentIndex]) return;
    setSelectedAnswer(null);
    setAnswerStates(new Map());
    setColorAnims(new Map());
    setIsAnswered(false);
    setHiddenOptions(new Set());
    setFriendAnswer(null);
  }, [currentIndex, questions]);

  useEffect(() => {
    if (selectedAnswer && !isAnswered) {
      Animated.loop(
        Animated.sequence([
          Animated.timing(pulseAnim, {
            toValue: 1.05,
            duration: 500,
            useNativeDriver: true,
          }),
          Animated.timing(pulseAnim, {
            toValue: 1,
            duration: 500,
            useNativeDriver: true,
          }),
        ])
      ).start();
    } else {
      pulseAnim.setValue(1);
    }
  }, [selectedAnswer, isAnswered, pulseAnim]);

  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => {
      Alert.alert(
        'Quitter la partie',
        'Voulez-vous vraiment quitter la partie en cours ?',
        [
          { text: 'Non', style: 'cancel' },
          { text: 'Oui', onPress: () => navigation.goBack() }
        ]
      );
      return true;
    });

    return () => backHandler.remove();
  }, [navigation]);

  const getButtonColor = (option: string) => {
    const state = answerStates.get(option) || 'idle';
    const animValue = colorAnims.get(option);

    if (!animValue) {
      return '#1B263B';
    }

    if (state === 'correct') {
      return animValue.interpolate({
        inputRange: [0, 1],
        outputRange: ['#1B263B', '#28a745'],
      });
    }
    if (state === 'incorrect') {
      return animValue.interpolate({
        inputRange: [0, 1],
        outputRange: ['#1B263B', '#dc3545'],
      });
    }

    return '#1B263B';
  };

  const completeGame = async (serverScore: number) => {
    if (!sessionId || !deviceId) {
      navigation.replace('Results', {
        score: serverScore,
        totalQuestions,
        category,
        difficulty,
      });
      return;
    }

    try {
      const final = await finishSessionApi({ sessionId, deviceId });
      navigation.replace('Results', {
        score: final.score,
        totalQuestions: final.totalQuestions,
        category: final.category,
        difficulty: final.difficulty,
      });
    } catch {
      navigation.replace('Results', {
        score: serverScore,
        totalQuestions,
        category,
        difficulty,
      });
    }
  };

  const handleAnswerSelect = (answer: string) => {
    if (isAnswered || !currentQuestion || !sessionId || !deviceId) return;

    const isCorrect = answer === currentQuestion.correctAnswer;
    setSelectedAnswer(answer);
    setIsAnswered(true);

    const resultStates = new Map<string, AnswerState>();
    const newColorAnims = new Map<string, Animated.Value>();

    if (isCorrect) {
      resultStates.set(answer, 'correct');
      const anim = new Animated.Value(0);
      newColorAnims.set(answer, anim);
      Animated.spring(anim, { toValue: 1, useNativeDriver: false, tension: 50, friction: 7 }).start();
    } else {
      resultStates.set(answer, 'incorrect');
      resultStates.set(currentQuestion.correctAnswer, 'correct');
      const incorrectAnim = new Animated.Value(0);
      const correctAnim = new Animated.Value(0);
      newColorAnims.set(answer, incorrectAnim);
      newColorAnims.set(currentQuestion.correctAnswer, correctAnim);
      Animated.spring(incorrectAnim, { toValue: 1, useNativeDriver: false, tension: 50, friction: 7 }).start();
      Animated.spring(correctAnim, { toValue: 1, useNativeDriver: false, tension: 50, friction: 7 }).start();
    }

    setAnswerStates(resultStates);
    setColorAnims(newColorAnims);

    if (isCorrect) {
      playCorrectSound();
      Vibration.vibrate(200);
    } else {
      playIncorrectSound();
      Vibration.vibrate([0, 100, 100, 100]);
    }

    setTimeout(async () => {
      try {
        const submit = await submitAnswerApi({
          sessionId,
          deviceId,
          questionId: currentQuestion.id,
          selectedAnswer: answer
        });

        setScore(submit.score);

        if (submit.isFinished || submit.answeredCount >= totalQuestions) {
          await completeGame(submit.score);
          return;
        }

        setCurrentIndex(submit.answeredCount);
      } catch {
        Alert.alert('Erreur', 'Impossible d’envoyer la réponse au serveur.');
      }
    }, 1500);
  };

  const useRevealLifeline = () => {
    if (!lifelines.reveal || isAnswered || !currentQuestion) return;
    const resultStates = new Map<string, AnswerState>();
    const newColorAnims = new Map<string, Animated.Value>();
    resultStates.set(currentQuestion.correctAnswer, 'correct');
    const anim = new Animated.Value(0);
    newColorAnims.set(currentQuestion.correctAnswer, anim);
    setAnswerStates(resultStates);
    setColorAnims(newColorAnims);
    setLifelines({ ...lifelines, reveal: false });
    Animated.spring(anim, { toValue: 1, useNativeDriver: false, tension: 50, friction: 7 }).start();
  };

  const useFiftyFiftyLifeline = () => {
    if (!lifelines.fiftyFifty || isAnswered || !currentQuestion) return;
    const wrongAnswers = currentQuestion.options.filter((opt) => opt !== currentQuestion.correctAnswer);
    const toHide = wrongAnswers.sort(() => Math.random() - 0.5).slice(0, 2);
    setHiddenOptions(new Set(toHide));
    setLifelines({ ...lifelines, fiftyFifty: false });
  };

  const useTwoChoicesLifeline = () => {
    if (!lifelines.twoChoices || isAnswered || !currentQuestion) return;
    const wrongAnswers = currentQuestion.options.filter((opt) => opt !== currentQuestion.correctAnswer);
    const keepWrong = wrongAnswers[Math.floor(Math.random() * wrongAnswers.length)];
    const toHide = currentQuestion.options.filter(
      (opt) => opt !== currentQuestion.correctAnswer && opt !== keepWrong
    );
    setHiddenOptions(new Set(toHide));
    setLifelines({ ...lifelines, twoChoices: false });
  };

  const useCallFriendLifeline = () => {
    if (!lifelines.callFriend || isAnswered || !currentQuestion) return;
    const correctIndex = currentQuestion.options.indexOf(currentQuestion.correctAnswer);
    const letter = String.fromCharCode(65 + correctIndex);
    setFriendAnswer(`La bonne réponse est ${letter}`);
    setLifelines({ ...lifelines, callFriend: false });
    setTimeout(() => setFriendAnswer(null), 3000);
  };

  if (loading || !currentQuestion) {
    return (
      <View style={styles.container}>
        <View style={styles.loading}>
          <Text style={styles.loadingText}>Chargement...</Text>
        </View>
      </View>
    );
  }

  const questionNumber = currentIndex + 1;

  return (
    <View style={styles.container}>
      <LinearGradient colors={['#0D1B2A', '#1B263B', '#0D1B2A']} style={styles.gradient}>
        <SafeAreaView style={styles.safeArea}>
          <View style={[styles.content, compact && styles.contentCompact, { maxWidth: 860, alignSelf: 'center', width: '100%' }]}>
            <View style={styles.header}>
              <View style={styles.progressContainer}>
                <Text style={[styles.progressText, compact && styles.progressTextCompact]} maxFontSizeMultiplier={1.2}>
                  Question {questionNumber}/{totalQuestions}
                </Text>
                <View style={styles.progressBar}>
                  <View style={[styles.progressFill, { width: `${(questionNumber / totalQuestions) * 100}%` }]} />
                </View>
              </View>
              <View style={styles.scoreContainer}>
                <Text style={styles.scoreLabel} maxFontSizeMultiplier={1.2}>Score</Text>
                <Text style={styles.scoreValue} maxFontSizeMultiplier={1.2}>{score}</Text>
              </View>
            </View>

            <View style={styles.questionContainer}>
              <View style={styles.questionGlow} />
              <Text style={[styles.question, compact && styles.questionCompact]} maxFontSizeMultiplier={1.25}>
                {currentQuestion.question}
              </Text>
            </View>

            <View style={styles.optionsContainer}>
              {currentQuestion.options.map((option, index) => {
                const buttonColor = getButtonColor(option);
                const animValue = colorAnims.get(option) || new Animated.Value(0);
                const isHidden = hiddenOptions.has(option);
                if (isHidden) return null;

                return (
                  <Animated.View
                    key={option}
                    style={[
                      styles.optionWrapper,
                      {
                        transform: [{
                          scale: animValue.interpolate({
                            inputRange: [0, 0.5, 1],
                            outputRange: [1, 1.05, 1],
                          })
                        }]
                      }
                    ]}
                  >
                    <TouchableOpacity
                      onPress={() => handleAnswerSelect(option)}
                      disabled={isAnswered}
                      activeOpacity={0.8}
                      accessibilityRole="button"
                      accessibilityState={{ disabled: isAnswered, selected: selectedAnswer === option }}
                      accessibilityLabel={`Réponse ${String.fromCharCode(65 + index)}. ${option}`}
                      accessibilityHint="Valide cette réponse"
                    >
                      <Animated.View style={[styles.optionButton, { backgroundColor: buttonColor }]}>
                        <View style={styles.optionContent}>
                          <View style={styles.optionLetter}>
                            <Text style={styles.optionLetterText} allowFontScaling={false}>
                              {String.fromCharCode(65 + index)}
                            </Text>
                          </View>
                          <Text style={[styles.optionText, compact && styles.optionTextCompact]} maxFontSizeMultiplier={1.3}>
                            {option}
                          </Text>
                        </View>
                      </Animated.View>
                    </TouchableOpacity>
                  </Animated.View>
                );
              })}
            </View>

            {friendAnswer && (
              <View style={styles.chatContainer} accessibilityLiveRegion="polite">
                <View style={styles.chatBubble}>
                  <View style={styles.chatHeader}>
                    <Ionicons name="person-circle" size={32} color="#FFD700" />
                    <Text style={styles.chatName} maxFontSizeMultiplier={1.2}>Ton Ami</Text>
                  </View>
                  <View style={styles.chatMessageBubble}>
                    <Text style={styles.chatMessageText} maxFontSizeMultiplier={1.2}>{friendAnswer}</Text>
                    <View style={styles.chatTriangle} />
                  </View>
                </View>
              </View>
            )}

            <View style={[styles.lifelinesContainer, compact && styles.lifelinesContainerCompact]}>
              <TouchableOpacity
                style={[styles.lifelineButton, !lifelines.reveal && styles.lifelineDisabled]}
                onPress={useRevealLifeline}
                disabled={!lifelines.reveal || isAnswered}
                accessibilityRole="button"
                accessibilityLabel="Joker révéler la réponse"
                accessibilityState={{ disabled: !lifelines.reveal || isAnswered }}
              >
                <MaterialCommunityIcons name="lightbulb-on" size={28} color={lifelines.reveal ? '#FFD700' : '#666'} />
                <Text style={[styles.lifelineLabel, !lifelines.reveal && styles.lifelineLabelDisabled]}>Révéler</Text>
              </TouchableOpacity>

              <TouchableOpacity
                style={[styles.lifelineButton, !lifelines.fiftyFifty && styles.lifelineDisabled]}
                onPress={useFiftyFiftyLifeline}
                disabled={!lifelines.fiftyFifty || isAnswered}
                accessibilityRole="button"
                accessibilityLabel="Joker cinquante cinquante"
                accessibilityState={{ disabled: !lifelines.fiftyFifty || isAnswered }}
              >
                <MaterialCommunityIcons name="numeric-5-box-multiple" size={28} color={lifelines.fiftyFifty ? '#FFD700' : '#666'} />
                <Text style={[styles.lifelineLabel, !lifelines.fiftyFifty && styles.lifelineLabelDisabled]}>50/50</Text>
              </TouchableOpacity>

              <TouchableOpacity
                style={[styles.lifelineButton, !lifelines.twoChoices && styles.lifelineDisabled]}
                onPress={useTwoChoicesLifeline}
                disabled={!lifelines.twoChoices || isAnswered}
                accessibilityRole="button"
                accessibilityLabel="Joker deux choix"
                accessibilityState={{ disabled: !lifelines.twoChoices || isAnswered }}
              >
                <MaterialCommunityIcons name="target" size={28} color={lifelines.twoChoices ? '#FFD700' : '#666'} />
                <Text style={[styles.lifelineLabel, !lifelines.twoChoices && styles.lifelineLabelDisabled]}>2 Choix</Text>
              </TouchableOpacity>

              <TouchableOpacity
                style={[styles.lifelineButton, !lifelines.callFriend && styles.lifelineDisabled]}
                onPress={useCallFriendLifeline}
                disabled={!lifelines.callFriend || isAnswered}
                accessibilityRole="button"
                accessibilityLabel="Joker appel à un ami"
                accessibilityState={{ disabled: !lifelines.callFriend || isAnswered }}
              >
                <Ionicons name="people" size={28} color={lifelines.callFriend ? '#FFD700' : '#666'} />
                <Text style={[styles.lifelineLabel, !lifelines.callFriend && styles.lifelineLabelDisabled]}>Ami</Text>
              </TouchableOpacity>
            </View>
          </View>
        </SafeAreaView>
      </LinearGradient>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#0D1B2A',
  },
  gradient: {
    flex: 1,
  },
  safeArea: {
    flex: 1,
  },
  content: {
    flex: 1,
    paddingHorizontal: 20,
    paddingTop: 20,
  },
  contentCompact: {
    paddingHorizontal: 14,
    paddingTop: 14,
  },
  loading: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: '#0D1B2A',
  },
  loadingText: {
    fontSize: 18,
    color: '#FFD700',
  },
  header: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: 30,
  },
  progressContainer: {
    flex: 1,
    marginRight: 20,
  },
  progressText: {
    fontSize: 14,
    color: '#FFD700',
    marginBottom: 8,
    fontWeight: '600',
  },
  progressTextCompact: {
    fontSize: 13,
  },
  progressBar: {
    height: 6,
    backgroundColor: 'rgba(255, 215, 0, 0.2)',
    borderRadius: 3,
    overflow: 'hidden',
  },
  progressFill: {
    height: '100%',
    backgroundColor: '#FFD700',
    borderRadius: 3,
  },
  scoreContainer: {
    alignItems: 'center',
    backgroundColor: 'rgba(255, 215, 0, 0.1)',
    paddingHorizontal: 16,
    paddingVertical: 8,
    borderRadius: 12,
    borderWidth: 1,
    borderColor: 'rgba(255, 215, 0, 0.3)',
  },
  scoreLabel: {
    fontSize: 12,
    color: '#FFD700',
    marginBottom: 2,
  },
  scoreValue: {
    fontSize: 24,
    fontWeight: 'bold',
    color: '#FFD700',
  },
  questionContainer: {
    backgroundColor: 'rgba(27, 38, 59, 0.6)',
    borderRadius: 20,
    padding: 24,
    marginBottom: 40,
    borderWidth: 1,
    borderColor: 'rgba(255, 215, 0, 0.2)',
    position: 'relative',
    overflow: 'hidden',
  },
  questionGlow: {
    position: 'absolute',
    top: -50,
    left: -50,
    right: -50,
    bottom: -50,
    backgroundColor: 'rgba(255, 215, 0, 0.05)',
    borderRadius: 100,
  },
  question: {
    fontSize: 20,
    fontWeight: '600',
    color: '#FFFFFF',
    lineHeight: 30,
    textAlign: 'center',
    zIndex: 1,
  },
  questionCompact: {
    fontSize: 18,
    lineHeight: 26,
  },
  optionsContainer: {
    flex: 1,
    justifyContent: 'center',
    gap: 16,
  },
  optionWrapper: {
    marginBottom: 4,
  },
  optionButton: {
    borderRadius: 50,
    paddingVertical: 18,
    paddingHorizontal: 20,
    minHeight: 56,
    borderWidth: 2,
    borderColor: 'rgba(255, 215, 0, 0.3)',
    backgroundColor: '#1B263B',
  },
  optionContent: {
    flexDirection: 'row',
    alignItems: 'center',
  },
  optionLetter: {
    width: 36,
    height: 36,
    borderRadius: 18,
    backgroundColor: 'rgba(255, 215, 0, 0.2)',
    alignItems: 'center',
    justifyContent: 'center',
    marginRight: 16,
    borderWidth: 1,
    borderColor: 'rgba(255, 215, 0, 0.4)',
  },
  optionLetterText: {
    fontSize: 18,
    fontWeight: 'bold',
    color: '#FFD700',
  },
  optionText: {
    flex: 1,
    fontSize: 16,
    fontWeight: '500',
    color: '#FFFFFF',
  },
  optionTextCompact: {
    fontSize: 14,
  },
  chatContainer: {
    position: 'absolute',
    top: '35%',
    left: 15,
    right: 15,
    zIndex: 100,
  },
  chatBubble: {
    backgroundColor: 'rgba(13, 27, 42, 0.98)',
    borderRadius: 20,
    padding: 15,
    shadowColor: '#FFD700',
    shadowOffset: { width: 0, height: 0 },
    shadowOpacity: 0.6,
    shadowRadius: 20,
    elevation: 15,
    borderWidth: 2,
    borderColor: 'rgba(255, 215, 0, 0.3)',
  },
  chatHeader: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 12,
    paddingBottom: 10,
    borderBottomWidth: 1,
    borderBottomColor: 'rgba(255, 215, 0, 0.2)',
  },
  chatName: {
    fontSize: 16,
    fontWeight: 'bold',
    color: '#FFD700',
    marginLeft: 10,
  },
  chatMessageBubble: {
    backgroundColor: 'rgba(255, 215, 0, 0.15)',
    borderRadius: 15,
    padding: 15,
    position: 'relative',
    borderWidth: 1,
    borderColor: 'rgba(255, 215, 0, 0.3)',
  },
  chatMessageText: {
    fontSize: 18,
    fontWeight: '600',
    color: '#FFD700',
    textAlign: 'center',
  },
  chatTriangle: {
    position: 'absolute',
    top: -8,
    left: 20,
    width: 0,
    height: 0,
    borderLeftWidth: 8,
    borderRightWidth: 8,
    borderBottomWidth: 8,
    borderLeftColor: 'transparent',
    borderRightColor: 'transparent',
    borderBottomColor: 'rgba(255, 215, 0, 0.3)',
  },
  lifelinesContainer: {
    flexDirection: 'row',
    justifyContent: 'space-around',
    flexWrap: 'wrap',
    gap: 10,
    paddingVertical: 12,
    paddingHorizontal: 5,
    backgroundColor: 'rgba(27, 38, 59, 0.5)',
    borderRadius: 15,
    marginTop: 10,
    marginBottom: 10,
  },
  lifelinesContainerCompact: {
    justifyContent: 'center',
    paddingHorizontal: 10,
  },
  lifelineButton: {
    alignItems: 'center',
    justifyContent: 'center',
    width: 65,
    height: 65,
    minWidth: 44,
    minHeight: 44,
    borderRadius: 32.5,
    backgroundColor: 'rgba(255, 215, 0, 0.15)',
    borderWidth: 2,
    borderColor: '#FFD700',
  },
  lifelineDisabled: {
    opacity: 0.3,
    borderColor: '#666',
    backgroundColor: 'rgba(102, 102, 102, 0.1)',
  },
  lifelineLabel: {
    fontSize: 9,
    color: '#FFD700',
    fontWeight: '600',
    marginTop: 3,
  },
  lifelineLabelDisabled: {
    color: '#666',
  },
});
