/**
 * Difficulty Badge Component - Display difficulty level with appropriate color
 */

import React from 'react';
import { View, Text, StyleSheet } from 'react-native';
import { Difficulty } from '../types';

interface DifficultyBadgeProps {
  difficulty: Difficulty;
}

const DIFFICULTY_CONFIG = {
  easy: {
    label: 'Facile',
    color: '#34C759',
    emoji: '🟢'
  },
  medium: {
    label: 'Moyen',
    color: '#FF9500',
    emoji: '🟡'
  },
  hard: {
    label: 'Difficile',
    color: '#FF3B30',
    emoji: '🔴'
  }
};

export default function DifficultyBadge({ difficulty }: DifficultyBadgeProps) {
  const config = DIFFICULTY_CONFIG[difficulty];

  return (
    <View style={[styles.badge, { backgroundColor: config.color }]}>
      <Text style={styles.emoji}>{config.emoji}</Text>
      <Text style={styles.label}>{config.label}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  badge: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingHorizontal: 12,
    paddingVertical: 6,
    borderRadius: 20,
    alignSelf: 'flex-start',
  },
  emoji: {
    fontSize: 14,
    marginRight: 4,
  },
  label: {
    color: '#fff',
    fontSize: 14,
    fontWeight: '600',
  },
});
