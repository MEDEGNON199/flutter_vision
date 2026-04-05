export const COLLECTIONS = {
  QUESTION_BANK: "question_bank",
  SESSIONS: "sessions",
  ATTEMPTS: "attempts"
} as const;

export const QUIZ_CONFIG = {
  QUESTIONS_PER_SESSION: 15,
  SESSION_TTL_MS: 2 * 60 * 60 * 1000,
  DEVICE_ID_MIN: 16,
  DEVICE_ID_MAX: 128
} as const;

export const ALLOWED_DIFFICULTIES = ["easy", "medium", "hard"] as const;
export type Difficulty = (typeof ALLOWED_DIFFICULTIES)[number];

