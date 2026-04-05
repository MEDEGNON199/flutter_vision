/**
 * History Manager - Manages game history with AsyncStorage + Firestore
 */

import AsyncStorage from '@react-native-async-storage/async-storage';
import { GameResult } from '../types';
import { saveGameToFirestore, getHistoryFromFirestore, clearFirestoreHistory } from '../services/firestoreHistory';

const STORAGE_KEY = '@quiz_app:game_history';

/**
 * Save a completed game to history (local + Firestore)
 */
export async function saveGame(gameResult: GameResult): Promise<void> {
  try {
    // Save locally
    const history = await getLocalHistory();
    history.push(gameResult);
    await AsyncStorage.setItem(STORAGE_KEY, JSON.stringify(history));
    
    // Save to Firestore (non-blocking)
    saveGameToFirestore(gameResult).catch(console.error);
  } catch (error) {
    console.error('Failed to save game to history:', error);
    throw new Error('Impossible de sauvegarder l\'historique');
  }
}

/**
 * Get local history from AsyncStorage
 */
async function getLocalHistory(): Promise<GameResult[]> {
  try {
    const data = await AsyncStorage.getItem(STORAGE_KEY);
    if (!data) return [];
    return JSON.parse(data);
  } catch {
    return [];
  }
}

/**
 * Retrieve all game history (local first, then Firestore as fallback)
 */
export async function getHistory(): Promise<GameResult[]> {
  try {
    const local = await getLocalHistory();
    if (local.length > 0) {
      return local.sort((a, b) => b.timestamp - a.timestamp);
    }
    // Fallback to Firestore if local is empty
    return await getHistoryFromFirestore();
  } catch (error) {
    console.error('Failed to retrieve game history:', error);
    return [];
  }
}

/**
 * Clear all game history (local + Firestore)
 */
export async function clearHistory(): Promise<void> {
  try {
    await AsyncStorage.removeItem(STORAGE_KEY);
    clearFirestoreHistory().catch(console.error);
  } catch (error) {
    console.error('Failed to clear game history:', error);
    throw new Error('Impossible d\'effacer l\'historique');
  }
}

/**
 * Get the count of games in history
 */
export async function getHistoryCount(): Promise<number> {
  try {
    const history = await getHistory();
    return history.length;
  } catch {
    return 0;
  }
}
