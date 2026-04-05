/**
 * Firestore History Service
 * Saves and retrieves game history from Firebase Firestore
 */

import {
  collection,
  addDoc,
  getDocs,
  query,
  orderBy,
  deleteDoc,
  doc,
  serverTimestamp,
  getDoc,
} from 'firebase/firestore';
import { db } from '../config/firebase';
import { GameResult } from '../types';
import AsyncStorage from '@react-native-async-storage/async-storage';

const ATTEMPTS_COLLECTION = 'attempts';
const DEVICE_ID_KEY = '@quiz_app:device_id';

/**
 * Get or create a unique device ID
 */
export async function getDeviceId(): Promise<string> {
  try {
    let deviceId = await AsyncStorage.getItem(DEVICE_ID_KEY);
    if (!deviceId) {
      deviceId = `device_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`;
      await AsyncStorage.setItem(DEVICE_ID_KEY, deviceId);
    }
    return deviceId;
  } catch {
    return `device_${Date.now()}`;
  }
}

/**
 * Save a game result to Firestore
 */
export async function saveGameToFirestore(result: GameResult): Promise<void> {
  try {
    const deviceId = await getDeviceId();
    await addDoc(collection(db, ATTEMPTS_COLLECTION), {
      deviceId,
      score: result.score,
      totalQuestions: result.totalQuestions,
      category: result.category,
      difficulty: result.difficulty,
      percentage: result.percentage,
      createdAt: serverTimestamp(),
    });
    console.log('Game saved to Firestore');
  } catch (error) {
    console.error('Failed to save to Firestore:', error);
    // Fallback silently - local storage still works
  }
}

/**
 * Get game history from Firestore for this device
 */
export async function getHistoryFromFirestore(): Promise<GameResult[]> {
  try {
    const deviceId = await getDeviceId();
    const q = query(
      collection(db, ATTEMPTS_COLLECTION),
      orderBy('createdAt', 'desc')
    );
    const snapshot = await getDocs(q);
    
    return snapshot.docs
      .map(doc => ({
        id: doc.id,
        ...doc.data(),
        timestamp: doc.data().createdAt?.toMillis() ?? Date.now(),
        answers: [],
      }))
      .filter((item: any) => item.deviceId === deviceId) as GameResult[];
  } catch (error) {
    console.error('Failed to get history from Firestore:', error);
    return [];
  }
}

/**
 * Delete all history for this device from Firestore
 */
export async function clearFirestoreHistory(): Promise<void> {
  try {
    const history = await getHistoryFromFirestore();
    const deletePromises = history.map(item =>
      deleteDoc(doc(db, ATTEMPTS_COLLECTION, item.id))
    );
    await Promise.all(deletePromises);
    console.log('Firestore history cleared');
  } catch (error) {
    console.error('Failed to clear Firestore history:', error);
  }
}
