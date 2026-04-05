/**
 * Score Calculator - Pure functions for score calculation
 */

import { Answer, Question } from '../types';

/**
 * Calculate total score from an array of answers
 */
export function calculateScore(answers: Answer[]): number {
  return answers.filter(answer => answer.isCorrect).length;
}

/**
 * Check if a selected answer is correct
 */
export function isCorrect(question: Question, selectedAnswer: string): boolean {
  return question.correctAnswer === selectedAnswer;
}

/**
 * Calculate score percentage
 */
export function getScorePercentage(score: number, total: number): number {
  if (total === 0) return 0;
  return Math.round((score / total) * 100);
}

/**
 * Get performance message based on score percentage
 * > 80%: Excellent
 * 60-80%: Bien joué
 * < 60%: Bon effort
 */
export function getPerformanceMessage(percentage: number): string {
  if (percentage > 80) {
    return "Excellent ! Vous maîtrisez le sujet !";
  } else if (percentage >= 60) {
    return "Bien joué ! Continuez comme ça !";
  } else {
    return "Bon effort ! Réessayez pour vous améliorer !";
  }
}

/**
 * Create an Answer object from a question and selected answer
 */
export function createAnswer(
  question: Question,
  selectedAnswer: string
): Answer {
  return {
    questionId: question.id,
    selectedAnswer,
    correctAnswer: question.correctAnswer,
    isCorrect: isCorrect(question, selectedAnswer),
    timestamp: Date.now()
  };
}
