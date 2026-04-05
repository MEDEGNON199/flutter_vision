/**
 * Game Engine - Core business logic for game flow orchestration
 */

import { GameSession, Question, Answer, GameResult, Difficulty } from '../types';
import { selectQuestions, hasEnoughQuestions } from './QuestionSelector';
import { createAnswer, calculateScore, getScorePercentage } from './ScoreCalculator';

/**
 * Generate a unique ID
 */
function generateId(): string {
  return `${Date.now()}-${Math.random().toString(36).substr(2, 9)}`;
}

/**
 * Start a new game session
 */
export function startGame(category: string, difficulty: Difficulty): GameSession {
  // Check if we have enough questions
  if (!hasEnoughQuestions(category, difficulty, 15)) {
    throw new Error(
      `Pas assez de questions disponibles pour ${category} en niveau ${difficulty}.`
    );
  }

  // Select 15 random questions
  const questions = selectQuestions(category, difficulty, 15);

  return {
    id: generateId(),
    category,
    difficulty,
    questions,
    currentQuestionIndex: 0,
    score: 0,
    answers: [],
    startTime: Date.now(),
    isActive: true
  };
}

/**
 * Submit an answer for the current question
 */
export function submitAnswer(
  session: GameSession,
  questionId: string,
  selectedAnswer: string
): GameSession {
  // Validate that the question ID matches the current question
  const currentQuestion = session.questions[session.currentQuestionIndex];
  if (currentQuestion.id !== questionId) {
    throw new Error('Invalid question ID');
  }

  // Check if this question has already been answered
  const alreadyAnswered = session.answers.some(a => a.questionId === questionId);
  if (alreadyAnswered) {
    throw new Error('Cette question a déjà été répondue');
  }

  // Create the answer
  const answer = createAnswer(currentQuestion, selectedAnswer);

  // Update session
  const newAnswers = [...session.answers, answer];
  const newScore = calculateScore(newAnswers);
  const newIndex = session.currentQuestionIndex + 1;

  return {
    ...session,
    answers: newAnswers,
    score: newScore,
    currentQuestionIndex: newIndex,
    isActive: newIndex < session.questions.length
  };
}

/**
 * Check if the game should end
 */
export function shouldEndGame(session: GameSession): boolean {
  return session.currentQuestionIndex >= session.questions.length;
}

/**
 * Get the current game state
 */
export function getCurrentState(session: GameSession) {
  return {
    currentQuestionIndex: session.currentQuestionIndex,
    totalQuestions: session.questions.length,
    score: session.score,
    isActive: session.isActive,
    currentQuestion: session.isActive 
      ? session.questions[session.currentQuestionIndex] 
      : null
  };
}

/**
 * Get final results for a completed game
 */
export function getFinalResults(session: GameSession): GameResult {
  const totalQuestions = session.questions.length;
  const score = session.score;
  const percentage = getScorePercentage(score, totalQuestions);

  return {
    id: session.id,
    score,
    totalQuestions,
    category: session.category,
    difficulty: session.difficulty,
    timestamp: Date.now(),
    percentage,
    answers: session.answers
  };
}

/**
 * Reset game session (for starting a new game)
 */
export function resetGame(): null {
  return null;
}
