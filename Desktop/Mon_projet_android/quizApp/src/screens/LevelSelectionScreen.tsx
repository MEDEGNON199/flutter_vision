/**
 * Level Selection Screen - Display difficulty level options
 * Premium dark theme with professional icons
 */

import React from 'react';
import { View, Text, StyleSheet, SafeAreaView, TouchableOpacity, ScrollView, useWindowDimensions } from 'react-native';
import { StackNavigationProp } from '@react-navigation/stack';
import { RouteProp } from '@react-navigation/native';
import { RootStackParamList } from '../navigation/AppNavigator';
import { Difficulty } from '../types';
import { LinearGradient } from 'expo-linear-gradient';
import { Ionicons } from '@expo/vector-icons';

type LevelSelectionScreenNavigationProp = StackNavigationProp<
  RootStackParamList,
  'LevelSelection'
>;
type LevelSelectionScreenRouteProp = RouteProp<RootStackParamList, 'LevelSelection'>;

interface LevelSelectionScreenProps {
  navigation: LevelSelectionScreenNavigationProp;
  route: LevelSelectionScreenRouteProp;
}

const DIFFICULTY_LEVELS: {
  difficulty: Difficulty;
  label: string;
  colors: [string, string];
  icon: 'leaf' | 'flame' | 'flash';
  description: string;
}[] = [
  {
    difficulty: 'easy',
    label: 'Facile',
    colors: ['#145A32', '#27AE60'],
    icon: 'leaf',
    description: 'Questions simples pour débuter'
  },
  {
    difficulty: 'medium',
    label: 'Moyen',
    colors: ['#B7950B', '#F39C12'],
    icon: 'flame',
    description: 'Un défi équilibré'
  },
  {
    difficulty: 'hard',
    label: 'Difficile',
    colors: ['#78281F', '#C0392B'],
    icon: 'flash',
    description: 'Pour les experts'
  },
];

export default function LevelSelectionScreen({ navigation, route }: LevelSelectionScreenProps) {
  const { category } = route.params;
  const { width } = useWindowDimensions();
  const compact = width < 380;

  const handleLevelSelect = (difficulty: Difficulty) => {
    navigation.navigate('Game', { category, difficulty });
  };

  return (
    <View style={styles.container}>
      <LinearGradient
        colors={['#0D1B2A', '#1B263B', '#0D1B2A']}
        style={styles.gradient}
      >
        <SafeAreaView style={styles.safeArea}>
          <ScrollView
            contentContainerStyle={styles.scrollContent}
            showsVerticalScrollIndicator={false}
          >
            <View style={[styles.content, compact && styles.contentCompact]}>
              <View style={styles.header}>
                <TouchableOpacity
                  style={styles.backButton}
                  onPress={() => navigation.goBack()}
                  accessibilityRole="button"
                  accessibilityLabel="Retour"
                  accessibilityHint="Revient à la sélection des catégories"
                  hitSlop={{ top: 8, bottom: 8, left: 8, right: 8 }}
                >
                  <Ionicons name="arrow-back" size={24} color="#FFD700" />
                </TouchableOpacity>
                <View style={styles.headerTextContainer}>
                  <Text style={styles.category} maxFontSizeMultiplier={1.3}>{category}</Text>
                  <Text style={styles.title} maxFontSizeMultiplier={1.2}>Choisissez un niveau</Text>
                  <Text style={styles.subtitle} maxFontSizeMultiplier={1.3}>Sélectionnez votre difficulté</Text>
                </View>
              </View>

              <View style={styles.levels}>
                {DIFFICULTY_LEVELS.map((level) => (
                  <TouchableOpacity
                    key={level.difficulty}
                    style={styles.levelCardWrapper}
                    onPress={() => handleLevelSelect(level.difficulty)}
                    activeOpacity={0.8}
                    accessibilityRole="button"
                    accessibilityLabel={`Niveau ${level.label}`}
                    accessibilityHint={level.description}
                  >
                    <LinearGradient
                      colors={level.colors}
                      style={[styles.levelCard, compact && styles.levelCardCompact]}
                      start={{ x: 0, y: 0 }}
                      end={{ x: 1, y: 1 }}
                    >
                      <View style={styles.levelGlow} />
                      <View style={[styles.levelIconContainer, compact && styles.levelIconContainerCompact]}>
                        <Ionicons name={level.icon} size={compact ? 42 : 50} color="#FFFFFF" />
                      </View>
                      <Text style={styles.levelLabel} maxFontSizeMultiplier={1.2}>{level.label}</Text>
                      <Text style={styles.levelDescription} maxFontSizeMultiplier={1.3}>{level.description}</Text>
                    </LinearGradient>
                  </TouchableOpacity>
                ))}
              </View>
            </View>
          </ScrollView>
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
  scrollContent: {
    flexGrow: 1,
    paddingVertical: 18,
  },
  content: {
    width: '100%',
    maxWidth: 780,
    alignSelf: 'center',
    paddingHorizontal: 24,
  },
  contentCompact: {
    paddingHorizontal: 16,
  },
  header: {
    marginBottom: 26,
    position: 'relative',
  },
  backButton: {
    position: 'absolute',
    left: 0,
    top: 0,
    width: 44,
    height: 44,
    borderRadius: 22,
    backgroundColor: 'rgba(255, 215, 0, 0.2)',
    alignItems: 'center',
    justifyContent: 'center',
    borderWidth: 1,
    borderColor: 'rgba(255, 215, 0, 0.3)',
    zIndex: 10,
  },
  headerTextContainer: {
    alignItems: 'center',
    paddingTop: 10,
  },
  category: {
    fontSize: 18,
    color: 'rgba(255, 255, 255, 0.75)',
    marginBottom: 8,
    textAlign: 'center',
  },
  title: {
    fontSize: 28,
    fontWeight: 'bold',
    color: '#FFD700',
    textShadowColor: 'rgba(255, 215, 0, 0.5)',
    textShadowOffset: { width: 0, height: 2 },
    textShadowRadius: 8,
    marginBottom: 6,
    textAlign: 'center',
  },
  subtitle: {
    fontSize: 15,
    color: 'rgba(255, 255, 255, 0.68)',
    textAlign: 'center',
  },
  levels: {
    gap: 16,
  },
  levelCardWrapper: {
    borderRadius: 24,
    overflow: 'hidden',
    shadowColor: '#FFD700',
    shadowOffset: { width: 0, height: 0 },
    shadowOpacity: 0.3,
    shadowRadius: 12,
    elevation: 8,
  },
  levelCard: {
    padding: 32,
    alignItems: 'center',
    justifyContent: 'center',
    borderWidth: 2,
    borderColor: 'rgba(255, 215, 0, 0.3)',
    borderRadius: 24,
    position: 'relative',
    overflow: 'hidden',
    minHeight: 180,
  },
  levelCardCompact: {
    paddingHorizontal: 20,
    paddingVertical: 24,
    minHeight: 160,
  },
  levelGlow: {
    position: 'absolute',
    top: -50,
    left: -50,
    right: -50,
    bottom: -50,
    backgroundColor: 'rgba(255, 255, 255, 0.05)',
    borderRadius: 100,
  },
  levelIconContainer: {
    width: 90,
    height: 90,
    borderRadius: 45,
    backgroundColor: 'rgba(255, 255, 255, 0.2)',
    alignItems: 'center',
    justifyContent: 'center',
    marginBottom: 16,
    borderWidth: 2,
    borderColor: 'rgba(255, 255, 255, 0.3)',
    zIndex: 1,
  },
  levelIconContainerCompact: {
    width: 78,
    height: 78,
    borderRadius: 39,
  },
  levelLabel: {
    fontSize: 28,
    fontWeight: 'bold',
    color: '#FFFFFF',
    zIndex: 1,
    marginBottom: 8,
  },
  levelDescription: {
    fontSize: 15,
    color: 'rgba(255, 255, 255, 0.92)',
    zIndex: 1,
    textAlign: 'center',
  },
});
