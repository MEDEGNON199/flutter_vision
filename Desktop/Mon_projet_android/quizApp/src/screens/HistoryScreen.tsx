/**
 * History Screen - Display past game results
 * Premium dark theme inspired by Who Wants to Be a Millionaire
 */

import React, { useState, useEffect } from 'react';
import { View, Text, StyleSheet, SafeAreaView, FlatList, Alert, TouchableOpacity } from 'react-native';
import { StackNavigationProp } from '@react-navigation/stack';
import { RootStackParamList } from '../navigation/AppNavigator';
import { getHistory, clearHistory } from '../logic/HistoryManager';
import { GameResult } from '../types';
import { LinearGradient } from 'expo-linear-gradient';

type HistoryScreenNavigationProp = StackNavigationProp<RootStackParamList, 'History'>;

interface HistoryScreenProps {
  navigation: HistoryScreenNavigationProp;
}

export default function HistoryScreen({ navigation }: HistoryScreenProps) {
  const [history, setHistory] = useState<GameResult[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadHistory();
  }, []);

  const loadHistory = async () => {
    try {
      const data = await getHistory();
      setHistory(data);
    } catch (error) {
      console.error('Failed to load history:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleClearHistory = () => {
    Alert.alert(
      'Effacer l\'historique',
      'Voulez-vous vraiment effacer tout l\'historique ?',
      [
        { text: 'Annuler', style: 'cancel' },
        {
          text: 'Effacer',
          style: 'destructive',
          onPress: async () => {
            try {
              await clearHistory();
              setHistory([]);
            } catch (error) {
              Alert.alert('Erreur', 'Impossible d\'effacer l\'historique');
            }
          }
        }
      ]
    );
  };

  const formatDate = (timestamp: number) => {
    const date = new Date(timestamp);
    return date.toLocaleDateString('fr-FR', {
      day: '2-digit',
      month: '2-digit',
      year: 'numeric',
      hour: '2-digit',
      minute: '2-digit'
    });
  };

  const getScoreColor = (percentage: number) => {
    if (percentage > 80) return '#FFD700';
    if (percentage >= 60) return '#27AE60';
    return '#E74C3C';
  };

  const renderHistoryItem = ({ item }: { item: GameResult }) => (
    <View style={styles.historyItem}>
      <View style={styles.itemGlow} />
      <View style={styles.itemHeader}>
        <Text style={styles.itemScore}>
          {item.score}/{item.totalQuestions}
        </Text>
        <Text style={[styles.itemPercentage, { color: getScoreColor(item.percentage) }]}>
          {item.percentage}%
        </Text>
      </View>
      <View style={styles.itemDetails}>
        <Text style={styles.itemCategory}>{item.category}</Text>
        <Text style={styles.itemDifficulty}>
          {item.difficulty === 'easy' ? '🟢 Facile' : item.difficulty === 'medium' ? '🟡 Moyen' : '🔴 Difficile'}
        </Text>
      </View>
      <Text style={styles.itemDate}>{formatDate(item.timestamp)}</Text>
    </View>
  );

  const renderEmptyState = () => (
    <View style={styles.emptyState}>
      <Text style={styles.emptyIcon}>📊</Text>
      <Text style={styles.emptyText}>Aucun historique</Text>
      <Text style={styles.emptySubtext}>Jouez votre première partie !</Text>
    </View>
  );

  return (
    <View style={styles.container}>
      <LinearGradient
        colors={['#0D1B2A', '#1B263B', '#0D1B2A']}
        style={styles.gradient}
      >
        <SafeAreaView style={styles.safeArea}>
          <View style={styles.content}>
            <View style={styles.header}>
              <TouchableOpacity 
                style={styles.backButton}
                onPress={() => navigation.goBack()}
              >
                <Text style={styles.backIcon}>←</Text>
              </TouchableOpacity>
              <Text style={styles.title}>Historique</Text>
              <Text style={styles.subtitle}>Vos performances</Text>
            </View>

            {loading ? (
              <View style={styles.loading}>
                <Text style={styles.loadingText}>Chargement...</Text>
              </View>
            ) : (
              <FlatList
                data={history}
                renderItem={renderHistoryItem}
                keyExtractor={(item) => item.id}
                contentContainerStyle={styles.list}
                ListEmptyComponent={renderEmptyState}
                showsVerticalScrollIndicator={false}
              />
            )}

            {history.length > 0 && (
              <TouchableOpacity
                style={styles.clearButton}
                onPress={handleClearHistory}
                activeOpacity={0.8}
              >
                <Text style={styles.clearButtonText}>Effacer l&apos;historique</Text>
              </TouchableOpacity>
            )}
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
    padding: 24,
  },
  header: {
    marginBottom: 24,
    alignItems: 'center',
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
  },
  backIcon: {
    fontSize: 24,
    color: '#FFD700',
    fontWeight: 'bold',
  },
  title: {
    fontSize: 32,
    fontWeight: 'bold',
    color: '#FFD700',
    marginBottom: 8,
    textShadowColor: 'rgba(255, 215, 0, 0.5)',
    textShadowOffset: { width: 0, height: 2 },
    textShadowRadius: 8,
  },
  subtitle: {
    fontSize: 16,
    color: 'rgba(255, 255, 255, 0.7)',
  },
  loading: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
  },
  loadingText: {
    fontSize: 18,
    color: '#FFD700',
  },
  list: {
    paddingBottom: 16,
  },
  historyItem: {
    backgroundColor: 'rgba(27, 38, 59, 0.6)',
    borderRadius: 16,
    padding: 20,
    marginBottom: 12,
    borderWidth: 1,
    borderColor: 'rgba(255, 215, 0, 0.2)',
    position: 'relative',
    overflow: 'hidden',
  },
  itemGlow: {
    position: 'absolute',
    top: -50,
    left: -50,
    right: -50,
    bottom: -50,
    backgroundColor: 'rgba(255, 215, 0, 0.03)',
    borderRadius: 100,
  },
  itemHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: 12,
    zIndex: 1,
  },
  itemScore: {
    fontSize: 28,
    fontWeight: 'bold',
    color: '#FFFFFF',
  },
  itemPercentage: {
    fontSize: 24,
    fontWeight: 'bold',
  },
  itemDetails: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    marginBottom: 8,
    zIndex: 1,
  },
  itemCategory: {
    fontSize: 16,
    fontWeight: '600',
    color: '#FFFFFF',
  },
  itemDifficulty: {
    fontSize: 15,
    color: 'rgba(255, 255, 255, 0.8)',
  },
  itemDate: {
    fontSize: 13,
    color: 'rgba(255, 255, 255, 0.5)',
    zIndex: 1,
  },
  emptyState: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    paddingVertical: 60,
  },
  emptyIcon: {
    fontSize: 64,
    marginBottom: 16,
  },
  emptyText: {
    fontSize: 20,
    fontWeight: '600',
    color: '#FFD700',
    marginBottom: 8,
  },
  emptySubtext: {
    fontSize: 16,
    color: 'rgba(255, 255, 255, 0.7)',
  },
  clearButton: {
    marginTop: 16,
    paddingVertical: 16,
    alignItems: 'center',
    borderRadius: 50,
    borderWidth: 2,
    borderColor: 'rgba(192, 57, 43, 0.5)',
    backgroundColor: 'rgba(192, 57, 43, 0.1)',
  },
  clearButtonText: {
    fontSize: 16,
    fontWeight: '600',
    color: '#C0392B',
  },
});

