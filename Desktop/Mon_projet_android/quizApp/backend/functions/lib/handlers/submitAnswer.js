"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
exports.submitAnswer = void 0;
const firestore_1 = require("firebase-admin/firestore");
const https_1 = require("firebase-functions/v2/https");
const config_1 = require("../config");
const errors_1 = require("../errors");
const utils_1 = require("../utils");
const validators_1 = require("../validators");
const db = (0, firestore_1.getFirestore)();
exports.submitAnswer = (0, https_1.onCall)(async (request) => {
    const { sessionId, deviceId, questionId, selectedAnswer } = (0, validators_1.parseSubmitAnswerInput)(request.data);
    const result = await db.runTransaction(async (tx) => {
        const sessionRef = db.collection(config_1.COLLECTIONS.SESSIONS).doc(sessionId);
        const sessionSnap = await tx.get(sessionRef);
        if (!sessionSnap.exists) {
            (0, errors_1.notFound)("SESSION_NOT_FOUND");
        }
        const session = sessionSnap.data();
        if (session.deviceId !== deviceId) {
            (0, errors_1.permissionDenied)("SESSION_OWNERSHIP_MISMATCH");
        }
        if (session.status === "finished") {
            (0, errors_1.failedPrecondition)("SESSION_ALREADY_FINALIZED");
        }
        const createdAtMs = (0, utils_1.timestampToMs)(session.createdAt);
        if (Date.now() - createdAtMs > config_1.QUIZ_CONFIG.SESSION_TTL_MS) {
            (0, errors_1.failedPrecondition)("SESSION_EXPIRED");
        }
        if (!session.questionIds.includes(questionId)) {
            (0, errors_1.failedPrecondition)("QUESTION_MISMATCH");
        }
        if (session.answers?.[questionId]) {
            (0, errors_1.failedPrecondition)("ALREADY_ANSWERED");
        }
        const questionSnap = await tx.get(db.collection(config_1.COLLECTIONS.QUESTION_BANK).doc(questionId));
        if (!questionSnap.exists) {
            (0, errors_1.notFound)("QUESTION_NOT_FOUND");
        }
        const question = questionSnap.data();
        if (!Array.isArray(question.options) || !question.options.includes(selectedAnswer)) {
            (0, errors_1.failedPrecondition)("INVALID_ANSWER");
        }
        const expected = session.answerKey?.[questionId];
        if (!expected) {
            (0, errors_1.failedPrecondition)("QUESTION_MISMATCH");
        }
        const isCorrect = expected === selectedAnswer;
        const answeredCount = Object.keys(session.answers ?? {}).length + 1;
        const nextScore = (session.score ?? 0) + (isCorrect ? 1 : 0);
        const isFinished = answeredCount >= session.totalQuestions;
        const nextQuestionId = isFinished ? null : session.questionIds[answeredCount];
        tx.update(sessionRef, {
            [`answers.${questionId}`]: {
                selectedAnswer,
                isCorrect,
                answeredAt: firestore_1.Timestamp.now()
            },
            score: nextScore,
            currentIndex: answeredCount,
            status: isFinished ? "ready_to_finish" : "active",
            updatedAt: firestore_1.FieldValue.serverTimestamp()
        });
        return {
            isCorrect,
            score: nextScore,
            answeredCount,
            totalQuestions: session.totalQuestions,
            isFinished,
            nextQuestionId
        };
    });
    return result;
});
