/**
 * Question Selector - Handles question retrieval and randomization
 */

import { Question, Difficulty } from '../types';
import questionsData from '../data/questions.json';

/**
 * Fisher-Yates shuffle algorithm
 * Randomly shuffles an array in place
 */
function shuffleArray<T>(array: T[]): T[] {
  const shuffled = [...array];
  for (let i = shuffled.length - 1; i > 0; i--) {
    const j = Math.floor(Math.random() * (i + 1));
    [shuffled[i], shuffled[j]] = [shuffled[j], shuffled[i]];
  }
  return shuffled;
}

/**
 * Check if there are enough questions for a given category and difficulty
 */
export function hasEnoughQuestions(
  category: string,
  difficulty: Difficulty,
  count: number
): boolean {
  const filtered = questionsData.questions.filter(
    (q) => q.category === category && q.difficulty === difficulty
  );
  return filtered.length >= count;
}

/**
 * Select random questions for a given category and difficulty
 * Returns exactly 'count' unique questions
 */
export function selectQuestions(
  category: string,
  difficulty: Difficulty,
  count: number
): Question[] {
  // Filter questions by category and difficulty
  const filtered = questionsData.questions.filter(
    (q) => q.category === category && q.difficulty === difficulty
  );

  // Check if we have enough questions
  if (filtered.length < count) {
    throw new Error(
      `Pas assez de questions disponibles pour ${category} en niveau ${difficulty}. ` +
      `Requis: ${count}, Disponible: ${filtered.length}`
    );
  }

  // Shuffle and take the first 'count' questions
  const shuffled = shuffleArray(filtered);
  const selected = shuffled.slice(0, count);

  // Shuffle options for each question
  return selected.map(q => shuffleOptions(q));
}

/**
 * Shuffle the answer options for a question
 * Preserves the correct answer
 */
export function shuffleOptions(question: Question): Question {
  const shuffledOptions = shuffleArray([...question.options]) as [string, string, string, string];
  
  return {
    ...question,
    options: shuffledOptions
  };
}

/**
 * Get all available categories
 */
export function getAvailableCategories(): string[] {
  const categories = new Set(questionsData.questions.map(q => q.category));
  return Array.from(categories);
}

/**
 * Get question count for a specific category and difficulty
 */
export function getQuestionCount(category: string, difficulty: Difficulty): number {
  return questionsData.questions.filter(
    (q) => q.category === category && q.difficulty === difficulty
  ).length;
}
