/**
 * Quiz API Service - Uses Firestore for questions
 */

import { collection, getDocs, query, where } from 'firebase/firestore';
import { db } from '../config/firebase';
import { Difficulty } from '../types';

export interface RemoteQuestion {
  id: string;
  question: string;
  options: string[];
  correctAnswer: string;
}

interface StartSessionInput {
  category: string;
  difficulty: string;
  deviceId: string;
}

interface StartSessionResponse {
  sessionId: string;
  category: string;
  difficulty: string;
  totalQuestions: number;
  questions: RemoteQuestion[];
}

interface SubmitAnswerInput {
  sessionId: string;
  deviceId: string;
  questionId: string;
  selectedAnswer: string;
}

interface SubmitAnswerResponse {
  isCorrect: boolean;
  score: number;
  answeredCount: number;
  totalQuestions: number;
  isFinished: boolean;
}

interface FinishSessionInput {
  sessionId: string;
  deviceId: string;
}

interface FinishSessionResponse {
  attemptId: string;
  score: number;
  totalQuestions: number;
  percentage: number;
  category: string;
  difficulty: string;
  finishedAt: number;
}

// In-memory session store
const sessions = new Map<string, {
  questions: RemoteQuestion[];
  answers: Map<string, boolean>;
  score: number;
  category: string;
  difficulty: string;
}>();

// Shuffle array using Fisher-Yates
function shuffle<T>(arr: T[]): T[] {
  const a = [...arr];
  for (let i = a.length - 1; i > 0; i--) {
    const j = Math.floor(Math.random() * (i + 1));
    [a[i], a[j]] = [a[j], a[i]];
  }
  return a;
}

export async function startSessionApi(input: StartSessionInput): Promise<StartSessionResponse> {
  const { category, difficulty } = input;

  // Fetch questions from Firestore
  const q = query(
    collection(db, 'question_bank'),
    where('category', '==', category),
    where('difficulty', '==', difficulty),
    where('isActive', '==', true)
  );

  const snapshot = await getDocs(q);
  
  if (snapshot.empty || snapshot.docs.length < 15) {
    throw new Error('INSUFFICIENT_QUESTIONS');
  }

  const allQuestions: RemoteQuestion[] = snapshot.docs.map(doc => ({
    id: doc.id,
    question: doc.data().question,
    options: doc.data().options,
    correctAnswer: doc.data().correctAnswer,
  }));

  // Shuffle and pick 15
  const selected = shuffle(allQuestions).slice(0, 15);
  
  // Shuffle options for each question
  const questions = selected.map(q => ({
    ...q,
    options: shuffle(q.options),
  }));

  const sessionId = `sess_${Date.now()}_${Math.random().toString(36).substr(2, 6)}`;

  sessions.set(sessionId, {
    questions,
    answers: new Map(),
    score: 0,
    category,
    difficulty,
  });

  return {
    sessionId,
    category,
    difficulty,
    totalQuestions: 15,
    questions,
  };
}

export async function submitAnswerApi(input: SubmitAnswerInput): Promise<SubmitAnswerResponse> {
  const { sessionId, questionId, selectedAnswer } = input;
  const session = sessions.get(sessionId);
  
  if (!session) throw new Error('SESSION_NOT_FOUND');

  const question = session.questions.find(q => q.id === questionId);
  if (!question) throw new Error('QUESTION_MISMATCH');

  const isCorrect = selectedAnswer === question.correctAnswer;
  session.answers.set(questionId, isCorrect);
  
  if (isCorrect) session.score++;

  const answeredCount = session.answers.size;
  const isFinished = answeredCount >= session.questions.length;

  return {
    isCorrect,
    score: session.score,
    answeredCount,
    totalQuestions: session.questions.length,
    isFinished,
  };
}

export async function finishSessionApi(input: FinishSessionInput): Promise<FinishSessionResponse> {
  const { sessionId } = input;
  const session = sessions.get(sessionId);
  
  if (!session) throw new Error('SESSION_NOT_FOUND');

  const score = session.score;
  const totalQuestions = session.questions.length;
  const percentage = Math.round((score / totalQuestions) * 100);

  sessions.delete(sessionId);

  return {
    attemptId: `att_${Date.now()}`,
    score,
    totalQuestions,
    percentage,
    category: session.category,
    difficulty: session.difficulty,
    finishedAt: Date.now(),
  };
}

export interface RemoteQuestion {
  id: string;
  question: string;
  options: string[];
  correctAnswer: string;
}

interface StartSessionInput {
  category: string;
  difficulty: string;
  deviceId: string;
}

interface StartSessionResponse {
  sessionId: string;
  category: string;
  difficulty: string;
  totalQuestions: number;
  questions: RemoteQuestion[];
}

interface SubmitAnswerInput {
  sessionId: string;
  deviceId: string;
  questionId: string;
  selectedAnswer: string;
}

interface SubmitAnswerResponse {
  isCorrect: boolean;
  score: number;
  answeredCount: number;
  totalQuestions: number;
  isFinished: boolean;
}

interface FinishSessionInput {
  sessionId: string;
  deviceId: string;
}

interface FinishSessionResponse {
  attemptId: string;
  score: number;
  totalQuestions: number;
  percentage: number;
  category: string;
  difficulty: string;
  finishedAt: number;
}
