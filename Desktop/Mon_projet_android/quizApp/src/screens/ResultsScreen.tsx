/**
 * Results Screen - Premium professional design
 */

import React, { useEffect, useRef } from 'react';
import { View, Text, StyleSheet, TouchableOpacity, Animated, SafeAreaView, ScrollView, useWindowDimensions } from 'react-native';
import { StackNavigationProp } from '@react-navigation/stack';
import { RouteProp } from '@react-navigation/native';
import { RootStackParamList } from '../navigation/AppNavigator';
import { getScorePercentage, getPerformanceMessage } from '../logic/ScoreCalculator';
import { saveGame } from '../logic/HistoryManager';
import { LinearGradient } from 'expo-linear-gradient';
import { MaterialCommunityIcons, Ionicons } from '@expo/vector-icons';
import { GameResult } from '../types';

type ResultsScreenNavigationProp = StackNavigationProp<RootStackParamList, 'Results'>;
type ResultsScreenRouteProp = RouteProp<RootStackParamList, 'Results'>;

interface ResultsScreenProps {
  navigation: ResultsScreenNavigationProp;
  route: ResultsScreenRouteProp;
}

export default function ResultsScreen({ navigation, route }: ResultsScreenProps) {
  const { score, totalQuestions, category, difficulty } = route.params;
  const { width } = useWindowDimensions();
  const compact = width < 380;

  const scaleAnim = useRef(new Animated.Value(0)).current;
  const fadeAnim = useRef(new Animated.Value(0)).current;
  const slideAnim = useRef(new Animated.Value(50)).current;
  const rotateAnim = useRef(new Animated.Value(0)).current;

  const percentage = getScorePercentage(score, totalQuestions);
  const message = getPerformanceMessage(percentage);

  useEffect(() => {
    const saveGameHistory = async () => {
      try {
        const result: GameResult = {
          id: `${Date.now()}-${Math.random().toString(36).slice(2, 8)}`,
          score,
          totalQuestions,
          category,
          difficulty,
          timestamp: Date.now(),
          percentage,
          answers: [],
        };
        await saveGame(result);
      } catch (error) {
        console.error('Failed to save game history:', error);
      }
    };

    saveGameHistory();

    Animated.parallel([
      Animated.spring(scaleAnim, {
        toValue: 1,
        tension: 40,
        friction: 8,
        useNativeDriver: true,
      }),
      Animated.timing(fadeAnim, {
        toValue: 1,
        duration: 600,
        useNativeDriver: true,
      }),
      Animated.timing(slideAnim, {
        toValue: 0,
        duration: 800,
        useNativeDriver: true,
      }),
    ]).start();

    Animated.loop(
      Animated.timing(rotateAnim, {
        toValue: 1,
        duration: 3000,
        useNativeDriver: true,
      })
    ).start();
  }, [category, difficulty, fadeAnim, percentage, rotateAnim, scaleAnim, score, slideAnim, totalQuestions]);

  const handlePlayAgain = () => {
    navigation.navigate('CategorySelection');
  };

  const handleGoHome = () => {
    navigation.navigate('Home');
  };

  const getScoreColor = () => {
    if (percentage > 80) return '#FFD700';
    if (percentage >= 60) return '#4CAF50';
    return '#FF6B6B';
  };

  const getIconName = () => {
    if (percentage > 80) return 'trophy-variant';
    if (percentage >= 60) return 'star-circle';
    return 'medal';
  };

  const spin = rotateAnim.interpolate({
    inputRange: [0, 1],
    outputRange: ['0deg', '360deg']
  });

  return (
    <View style={styles.container}>
      <LinearGradient
        colors={['#0A0E27', '#1a1f3a', '#0A0E27']}
        style={styles.gradient}
      >
        <SafeAreaView style={styles.safeArea}>
          <ScrollView contentContainerStyle={styles.scrollContent} showsVerticalScrollIndicator={false}>
            <Animated.View style={[styles.content, compact && styles.contentCompact, { opacity: fadeAnim }]}>
              <Animated.View style={[styles.iconContainer, compact && styles.iconContainerCompact, { transform: [{ scale: scaleAnim }, { rotate: spin }] }]}>
                <View style={[styles.iconGlow, { backgroundColor: `${getScoreColor()}20` }]} />
                <MaterialCommunityIcons name={getIconName()} size={compact ? 66 : 80} color={getScoreColor()} />
              </Animated.View>

              <Animated.View style={[styles.scoreSection, { transform: [{ translateY: slideAnim }] }]}>
                <Text style={styles.scoreLabel} maxFontSizeMultiplier={1.2}>Votre Score</Text>
                <View style={styles.scoreDisplay}>
                  <Text style={[styles.scoreValue, compact && styles.scoreValueCompact, { color: getScoreColor() }]} maxFontSizeMultiplier={1.2}>
                    {score}
                  </Text>
                  <Text style={styles.scoreDivider}>/</Text>
                  <Text style={[styles.scoreTotal, compact && styles.scoreTotalCompact]} maxFontSizeMultiplier={1.2}>{totalQuestions}</Text>
                </View>

                <View style={styles.percentageContainer} accessibilityLabel={`Résultat ${percentage} pour cent`}>
                  <View style={[styles.percentageCircle, { borderColor: getScoreColor() }]}>
                    <Text style={[styles.percentageText, { color: getScoreColor() }]} maxFontSizeMultiplier={1.2}>
                      {percentage}%
                    </Text>
                  </View>
                </View>

                <Text style={styles.message} maxFontSizeMultiplier={1.3}>{message}</Text>
              </Animated.View>

              <Animated.View style={[styles.detailsCard, { opacity: fadeAnim }]}>
                <View style={styles.detailRow}>
                  <View style={styles.detailItem}>
                    <MaterialCommunityIcons name="shape" size={24} color="#FFD700" />
                    <Text style={styles.detailLabel} maxFontSizeMultiplier={1.2}>Catégorie</Text>
                    <Text style={styles.detailValue} maxFontSizeMultiplier={1.3}>{category}</Text>
                  </View>

                  <View style={styles.dividerVertical} />

                  <View style={styles.detailItem}>
                    {difficulty === 'easy' && <MaterialCommunityIcons name="leaf" size={24} color="#4CAF50" />}
                    {difficulty === 'medium' && <MaterialCommunityIcons name="flame" size={24} color="#FF9800" />}
                    {difficulty === 'hard' && <MaterialCommunityIcons name="flash" size={24} color="#F44336" />}
                    <Text style={styles.detailLabel} maxFontSizeMultiplier={1.2}>Niveau</Text>
                    <Text style={styles.detailValue} maxFontSizeMultiplier={1.3}>
                      {difficulty === 'easy' ? 'Facile' : difficulty === 'medium' ? 'Moyen' : 'Difficile'}
                    </Text>
                  </View>
                </View>
              </Animated.View>

              <Animated.View style={[styles.buttonsContainer, { opacity: fadeAnim }]}>
                <TouchableOpacity
                  style={styles.primaryButton}
                  onPress={handlePlayAgain}
                  activeOpacity={0.8}
                  accessibilityRole="button"
                  accessibilityLabel="Rejouer"
                  accessibilityHint="Redémarre une partie en revenant aux catégories"
                >
                  <LinearGradient
                    colors={['#FFD700', '#FFA500']}
                    style={styles.buttonGradient}
                    start={{ x: 0, y: 0 }}
                    end={{ x: 1, y: 1 }}
                  >
                    <Ionicons name="refresh" size={24} color="#0A0E27" />
                    <Text style={styles.primaryButtonText} maxFontSizeMultiplier={1.2}>Rejouer</Text>
                  </LinearGradient>
                </TouchableOpacity>

                <TouchableOpacity
                  style={styles.secondaryButton}
                  onPress={handleGoHome}
                  activeOpacity={0.8}
                  accessibilityRole="button"
                  accessibilityLabel="Accueil"
                  accessibilityHint="Retourne à l'écran d'accueil"
                >
                  <Ionicons name="home" size={24} color="#FFD700" />
                  <Text style={styles.secondaryButtonText} maxFontSizeMultiplier={1.2}>Accueil</Text>
                </TouchableOpacity>
              </Animated.View>
            </Animated.View>
          </ScrollView>
        </SafeAreaView>
      </LinearGradient>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#0A0E27',
  },
  gradient: {
    flex: 1,
  },
  safeArea: {
    flex: 1,
  },
  scrollContent: {
    flexGrow: 1,
    justifyContent: 'center',
    paddingVertical: 20,
  },
  content: {
    width: '100%',
    maxWidth: 720,
    alignSelf: 'center',
    paddingHorizontal: 24,
    gap: 22,
    alignItems: 'center',
  },
  contentCompact: {
    paddingHorizontal: 16,
    gap: 16,
  },
  iconContainer: {
    width: 160,
    height: 160,
    borderRadius: 80,
    alignItems: 'center',
    justifyContent: 'center',
    position: 'relative',
  },
  iconContainerCompact: {
    width: 130,
    height: 130,
    borderRadius: 65,
  },
  iconGlow: {
    position: 'absolute',
    width: 180,
    height: 180,
    borderRadius: 90,
    opacity: 0.3,
  },
  scoreSection: {
    alignItems: 'center',
    width: '100%',
  },
  scoreLabel: {
    fontSize: 18,
    color: 'rgba(255, 255, 255, 0.65)',
    marginBottom: 16,
    letterSpacing: 2,
    textTransform: 'uppercase',
  },
  scoreDisplay: {
    flexDirection: 'row',
    alignItems: 'baseline',
    marginBottom: 24,
  },
  scoreValue: {
    fontSize: 72,
    fontWeight: 'bold',
    textShadowColor: 'rgba(255, 215, 0, 0.5)',
    textShadowOffset: { width: 0, height: 4 },
    textShadowRadius: 12,
  },
  scoreValueCompact: {
    fontSize: 60,
  },
  scoreDivider: {
    fontSize: 48,
    color: 'rgba(255, 255, 255, 0.35)',
    marginHorizontal: 8,
  },
  scoreTotal: {
    fontSize: 48,
    color: 'rgba(255, 255, 255, 0.55)',
    fontWeight: '600',
  },
  scoreTotalCompact: {
    fontSize: 40,
  },
  percentageContainer: {
    marginBottom: 24,
  },
  percentageCircle: {
    width: 120,
    height: 120,
    borderRadius: 60,
    borderWidth: 6,
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: 'rgba(255, 215, 0, 0.05)',
  },
  percentageText: {
    fontSize: 32,
    fontWeight: 'bold',
  },
  message: {
    fontSize: 20,
    fontWeight: '600',
    color: '#FFFFFF',
    textAlign: 'center',
    marginTop: 8,
    paddingHorizontal: 20,
  },
  detailsCard: {
    width: '100%',
    backgroundColor: 'rgba(255, 215, 0, 0.08)',
    borderRadius: 20,
    padding: 20,
    borderWidth: 1,
    borderColor: 'rgba(255, 215, 0, 0.2)',
  },
  detailRow: {
    flexDirection: 'row',
    justifyContent: 'space-around',
    alignItems: 'center',
  },
  detailItem: {
    flex: 1,
    alignItems: 'center',
    gap: 8,
  },
  dividerVertical: {
    width: 1,
    height: 60,
    backgroundColor: 'rgba(255, 215, 0, 0.2)',
  },
  detailLabel: {
    fontSize: 12,
    color: 'rgba(255, 255, 255, 0.55)',
    textTransform: 'uppercase',
    letterSpacing: 1,
  },
  detailValue: {
    fontSize: 16,
    fontWeight: '600',
    color: '#FFFFFF',
    textAlign: 'center',
  },
  buttonsContainer: {
    width: '100%',
    gap: 14,
  },
  primaryButton: {
    borderRadius: 50,
    overflow: 'hidden',
    shadowColor: '#FFD700',
    shadowOffset: { width: 0, height: 8 },
    shadowOpacity: 0.5,
    shadowRadius: 16,
    elevation: 12,
  },
  buttonGradient: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    paddingVertical: 16,
    gap: 12,
  },
  primaryButtonText: {
    fontSize: 20,
    fontWeight: 'bold',
    color: '#0A0E27',
  },
  secondaryButton: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    paddingVertical: 16,
    borderRadius: 50,
    borderWidth: 2,
    borderColor: 'rgba(255, 215, 0, 0.3)',
    backgroundColor: 'rgba(255, 215, 0, 0.05)',
    gap: 12,
  },
  secondaryButtonText: {
    fontSize: 18,
    fontWeight: '600',
    color: '#FFD700',
  },
});
