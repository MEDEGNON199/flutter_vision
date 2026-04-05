"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
exports.ALLOWED_DIFFICULTIES = exports.QUIZ_CONFIG = exports.COLLECTIONS = void 0;
exports.COLLECTIONS = {
    QUESTION_BANK: "question_bank",
    SESSIONS: "sessions",
    ATTEMPTS: "attempts"
};
exports.QUIZ_CONFIG = {
    QUESTIONS_PER_SESSION: 15,
    SESSION_TTL_MS: 2 * 60 * 60 * 1000,
    DEVICE_ID_MIN: 16,
    DEVICE_ID_MAX: 128
};
exports.ALLOWED_DIFFICULTIES = ["easy", "medium", "hard"];
