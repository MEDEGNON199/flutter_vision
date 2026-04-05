/**
 * Home Screen - Minimalist and elegant design
 * Single color theme with animated start button
 */

import React, { useRef, useEffect } from 'react';
import { View, Text, TouchableOpacity, Animated, StyleSheet, SafeAreaView, useWindowDimensions } from 'react-native';
import { StackNavigationProp } from '@react-navigation/stack';
import { RootStackParamList } from '../navigation/AppNavigator';
import { LinearGradient } from 'expo-linear-gradient';
import { MaterialCommunityIcons } from '@expo/vector-icons';

type HomeScreenNavigationProp = StackNavigationProp<RootStackParamList, 'Home'>;

interface HomeScreenProps {
  navigation: HomeScreenNavigationProp;
}

export default function HomeScreen({ navigation }: HomeScreenProps) {
  const { width } = useWindowDimensions();
  const compact = width < 380;

  const scaleAnim = useRef(new Animated.Value(0.8)).current;
  const fadeAnim = useRef(new Animated.Value(0)).current;
  const buttonPulse = useRef(new Animated.Value(1)).current;
  const glowAnim = useRef(new Animated.Value(0)).current;

  useEffect(() => {
    Animated.parallel([
      Animated.spring(scaleAnim, {
        toValue: 1,
        tension: 50,
        friction: 7,
        useNativeDriver: true,
      }),
      Animated.timing(fadeAnim, {
        toValue: 1,
        duration: 1200,
        useNativeDriver: true,
      })
    ]).start();

    Animated.loop(
      Animated.sequence([
        Animated.timing(buttonPulse, {
          toValue: 1.05,
          duration: 1000,
          useNativeDriver: true,
        }),
        Animated.timing(buttonPulse, {
          toValue: 1,
          duration: 1000,
          useNativeDriver: true,
        }),
      ])
    ).start();

    Animated.loop(
      Animated.sequence([
        Animated.timing(glowAnim, {
          toValue: 1,
          duration: 2000,
          useNativeDriver: true,
        }),
        Animated.timing(glowAnim, {
          toValue: 0,
          duration: 2000,
          useNativeDriver: true,
        }),
      ])
    ).start();
  }, [buttonPulse, fadeAnim, glowAnim, scaleAnim]);

  const glowOpacity = glowAnim.interpolate({
    inputRange: [0, 1],
    outputRange: [0.2, 0.6]
  });

  return (
    <View style={styles.container}>
      <LinearGradient
        colors={['#0A0E27', '#1a1f3a', '#0A0E27']}
        style={styles.gradient}
      >
        <SafeAreaView style={styles.safeArea}>
          <View style={[styles.content, compact && styles.contentCompact]}>
            <Animated.View
              style={[styles.logoSection, { opacity: fadeAnim, transform: [{ scale: scaleAnim }] }]}
            >
              <View style={[styles.logoContainer, compact && styles.logoContainerCompact]}>
                <Animated.View style={[styles.logoGlow, { opacity: glowOpacity }]} />
                <MaterialCommunityIcons
                  name="brain"
                  size={compact ? 80 : 100}
                  color="#FFD700"
                  style={styles.logoIcon}
                />
              </View>
              <Text style={[styles.appName, compact && styles.appNameCompact]} maxFontSizeMultiplier={1.15}>QuizMaster</Text>
              <Text style={styles.tagline} maxFontSizeMultiplier={1.3}>Testez vos connaissances</Text>
            </Animated.View>

            <Animated.View
              style={[styles.buttonContainer, { opacity: fadeAnim }]}
            >
              <Animated.View style={{ transform: [{ scale: buttonPulse }], width: '100%' }}>
                <TouchableOpacity
                  style={styles.startButton}
                  onPress={() => navigation.navigate('CategorySelection')}
                  activeOpacity={0.9}
                  accessibilityRole="button"
                  accessibilityLabel="Commencer le quiz"
                  accessibilityHint="Ouvre l'écran de sélection des catégories"
                >
                  <LinearGradient
                    colors={['#FFD700', '#FFA500']}
                    style={[styles.buttonGradient, compact && styles.buttonGradientCompact]}
                    start={{ x: 0, y: 0 }}
                    end={{ x: 1, y: 1 }}
                  >
                    <MaterialCommunityIcons name="play-circle" size={compact ? 28 : 32} color="#0A0E27" />
                    <Text style={[styles.buttonText, compact && styles.buttonTextCompact]} maxFontSizeMultiplier={1.2}>
                      Commencer le Quiz
                    </Text>
                  </LinearGradient>
                </TouchableOpacity>
              </Animated.View>
            </Animated.View>
          </View>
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
  content: {
    flex: 1,
    width: '100%',
    maxWidth: 920,
    alignSelf: 'center',
    justifyContent: 'space-between',
    paddingVertical: 60,
    paddingHorizontal: 24,
  },
  contentCompact: {
    paddingHorizontal: 16,
    paddingVertical: 32,
  },
  logoSection: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
  },
  logoContainer: {
    width: 200,
    height: 200,
    borderRadius: 100,
    backgroundColor: 'rgba(255, 215, 0, 0.05)',
    alignItems: 'center',
    justifyContent: 'center',
    marginBottom: 30,
    position: 'relative',
    borderWidth: 3,
    borderColor: 'rgba(255, 215, 0, 0.3)',
  },
  logoContainerCompact: {
    width: 170,
    height: 170,
    borderRadius: 85,
    marginBottom: 24,
  },
  logoGlow: {
    position: 'absolute',
    width: 240,
    height: 240,
    borderRadius: 120,
    backgroundColor: 'rgba(255, 215, 0, 0.15)',
  },
  logoIcon: {
    zIndex: 1,
  },
  appName: {
    fontSize: 52,
    fontWeight: 'bold',
    color: '#FFD700',
    marginBottom: 12,
    textShadowColor: 'rgba(255, 215, 0, 0.5)',
    textShadowOffset: { width: 0, height: 3 },
    textShadowRadius: 12,
    letterSpacing: 2,
  },
  appNameCompact: {
    fontSize: 40,
  },
  tagline: {
    fontSize: 18,
    color: 'rgba(255, 255, 255, 0.75)',
    letterSpacing: 1,
    textAlign: 'center',
  },
  buttonContainer: {
    alignItems: 'center',
    width: '100%',
  },
  startButton: {
    width: '100%',
    borderRadius: 50,
    overflow: 'hidden',
    shadowColor: '#FFD700',
    shadowOffset: { width: 0, height: 8 },
    shadowOpacity: 0.6,
    shadowRadius: 20,
    elevation: 15,
  },
  buttonGradient: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    paddingVertical: 20,
    paddingHorizontal: 40,
    gap: 12,
  },
  buttonGradientCompact: {
    paddingVertical: 16,
    paddingHorizontal: 24,
  },
  buttonText: {
    fontSize: 22,
    fontWeight: 'bold',
    color: '#0A0E27',
    letterSpacing: 1,
  },
  buttonTextCompact: {
    fontSize: 18,
  },
});
