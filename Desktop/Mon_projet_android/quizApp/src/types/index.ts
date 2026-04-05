/**
 * Type definitions for Quiz Game Application
 */

// Difficulty levels
export type Difficulty = 'easy' | 'medium' | 'hard';

// Question model
export interface Question {
  id: string;
  question: string;
  options: [string, string, string, string];
  correctAnswer: string;
  category: string;
  difficulty: Difficulty;
}

// Answer model
export interface Answer {
  questionId: string;
  selectedAnswer: string;
  correctAnswer: string;
  isCorrect: boolean;
  timestamp: number;
}

// Game session model
export interface GameSession {
  id: string;
  category: string;
  difficulty: Difficulty;
  questions: Question[];
  currentQuestionIndex: number;
  score: number;
  answers: Answer[];
  startTime: number;
  isActive: boolean;
}

// Game result model
export interface GameResult {
  id: string;
  score: number;
  totalQuestions: number;
  category: string;
  difficulty: string;
  timestamp: number;
  percentage: number;
  answers: Answer[];
}

// Category model
export interface Category {
  id: string;
  name: string;
  icon: string;
  color: string;
}

// Type guards for runtime validation
export function isValidDifficulty(value: any): value is Difficulty {
  return value === 'easy' || value === 'medium' || value === 'hard';
}

export function isValidQuestion(value: any): value is Question {
  return (
    typeof value === 'object' &&
    value !== null &&
    typeof value.id === 'string' &&
    typeof value.question === 'string' &&
    Array.isArray(value.options) &&
    value.options.length === 4 &&
    typeof value.correctAnswer === 'string' &&
    typeof value.category === 'string' &&
    isValidDifficulty(value.difficulty) &&
    value.options.includes(value.correctAnswer)
  );
}

export function isValidAnswer(value: any): value is Answer {
  return (
    typeof value === 'object' &&
    value !== null &&
    typeof value.questionId === 'string' &&
    typeof value.selectedAnswer === 'string' &&
    typeof value.correctAnswer === 'string' &&
    typeof value.isCorrect === 'boolean' &&
    typeof value.timestamp === 'number'
  );
}

export function isValidGameResult(value: any): value is GameResult {
  return (
    typeof value === 'object' &&
    value !== null &&
    typeof value.id === 'string' &&
    typeof value.score === 'number' &&
    typeof value.totalQuestions === 'number' &&
    typeof value.category === 'string' &&
    typeof value.difficulty === 'string' &&
    typeof value.timestamp === 'number' &&
    typeof value.percentage === 'number' &&
    Array.isArray(value.answers)
  );
}
