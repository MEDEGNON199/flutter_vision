import { Timestamp } from "firebase-admin/firestore";

export interface QuestionDoc {
  id: string;
  category: string;
  difficulty: "easy" | "medium" | "hard";
  question: string;
  options: string[];
  correctAnswer: string;
  isActive: boolean;
  createdAt?: Timestamp;
  updatedAt?: Timestamp;
}

export interface SessionAnswer {
  selectedAnswer: string;
  isCorrect: boolean;
  answeredAt: Timestamp;
}

export interface SessionDoc {
  deviceId: string;
  category: string;
  difficulty: "easy" | "medium" | "hard";
  status: "active" | "ready_to_finish" | "finished";
  totalQuestions: number;
  currentIndex: number;
  score: number;
  questionIds: string[];
  answerKey: Record<string, string>;
  answers: Record<string, SessionAnswer>;
  createdAt: Timestamp;
  updatedAt: Timestamp;
  finishedAt: Timestamp | null;
}

export interface AttemptDoc {
  sessionId: string;
  deviceId: string;
  category: string;
  difficulty: "easy" | "medium" | "hard";
  score: number;
  totalQuestions: number;
  percentage: number;
  durationMs: number;
  createdAt: Timestamp;
}

