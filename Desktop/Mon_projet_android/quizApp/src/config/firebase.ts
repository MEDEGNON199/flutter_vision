/**
 * Firebase Configuration
 */

import { initializeApp, getApps } from 'firebase/app';
import { getFirestore } from 'firebase/firestore';

const firebaseConfig = {
  apiKey: "AIzaSyCMWNqzWFVjaBiYeLF60AGMjJXywcUSyEA",
  authDomain: "quizmaster-20ca8.firebaseapp.com",
  projectId: "quizmaster-20ca8",
  storageBucket: "quizmaster-20ca8.firebasestorage.app",
  messagingSenderId: "1080291480125",
  appId: "1:1080291480125:web:d9fb8237ee0d7c033c5054"
};

// Initialize Firebase (avoid duplicate initialization)
const app = getApps().length === 0 ? initializeApp(firebaseConfig) : getApps()[0];

export const db = getFirestore(app);
export default app;
