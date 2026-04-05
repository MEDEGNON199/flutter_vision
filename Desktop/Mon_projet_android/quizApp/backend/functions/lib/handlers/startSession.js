"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
exports.startSession = void 0;
const firestore_1 = require("firebase-admin/firestore");
const https_1 = require("firebase-functions/v2/https");
const config_1 = require("../config");
const errors_1 = require("../errors");
const utils_1 = require("../utils");
const validators_1 = require("../validators");
const db = (0, firestore_1.getFirestore)();
exports.startSession = (0, https_1.onCall)(async (request) => {
    const { category, difficulty, deviceId } = (0, validators_1.parseStartSessionInput)(request.data);
    const questionsSnapshot = await db
        .collection(config_1.COLLECTIONS.QUESTION_BANK)
        .where("category", "==", category)
        .where("difficulty", "==", difficulty)
        .where("isActive", "==", true)
        .get();
    const allQuestions = questionsSnapshot.docs.map((doc) => doc.data());
    if (allQuestions.length < config_1.QUIZ_CONFIG.QUESTIONS_PER_SESSION) {
        (0, errors_1.failedPrecondition)("INSUFFICIENT_QUESTIONS");
    }
    const selected = (0, utils_1.shuffle)(allQuestions).slice(0, config_1.QUIZ_CONFIG.QUESTIONS_PER_SESSION);
    const selectedWithShuffledOptions = selected.map((q) => ({
        ...q,
        options: (0, utils_1.shuffle)(q.options)
    }));
    const questionIds = selectedWithShuffledOptions.map((q) => q.id);
    const answerKey = Object.fromEntries(selectedWithShuffledOptions.map((q) => [q.id, q.correctAnswer]));
    const sessionRef = db.collection(config_1.COLLECTIONS.SESSIONS).doc();
    const now = firestore_1.FieldValue.serverTimestamp();
    const sessionDoc = {
        deviceId,
        category,
        difficulty,
        status: "active",
        totalQuestions: config_1.QUIZ_CONFIG.QUESTIONS_PER_SESSION,
        currentIndex: 0,
        score: 0,
        questionIds,
        answerKey,
        answers: {},
        createdAt: now,
        updatedAt: now,
        finishedAt: null
    };
    await sessionRef.set(sessionDoc);
    return {
        sessionId: sessionRef.id,
        category,
        difficulty,
        totalQuestions: config_1.QUIZ_CONFIG.QUESTIONS_PER_SESSION,
        questions: selectedWithShuffledOptions.map((q) => ({
            id: q.id,
            question: q.question,
            options: q.options,
            correctAnswer: q.correctAnswer
        })),
        expiresInMs: config_1.QUIZ_CONFIG.SESSION_TTL_MS
    };
});
