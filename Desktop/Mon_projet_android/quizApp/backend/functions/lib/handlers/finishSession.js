"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
exports.finishSession = void 0;
const firestore_1 = require("firebase-admin/firestore");
const https_1 = require("firebase-functions/v2/https");
const config_1 = require("../config");
const errors_1 = require("../errors");
const utils_1 = require("../utils");
const validators_1 = require("../validators");
const db = (0, firestore_1.getFirestore)();
exports.finishSession = (0, https_1.onCall)(async (request) => {
    const { sessionId, deviceId } = (0, validators_1.parseFinishSessionInput)(request.data);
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
        const answers = session.answers ?? {};
        const score = Object.values(answers).filter((a) => a.isCorrect).length;
        const totalQuestions = session.totalQuestions;
        const pct = (0, utils_1.percentage)(score, totalQuestions);
        const now = firestore_1.Timestamp.now();
        const durationMs = Math.max(0, (0, utils_1.timestampToMs)(now) - (0, utils_1.timestampToMs)(session.createdAt));
        const attemptRef = db.collection(config_1.COLLECTIONS.ATTEMPTS).doc();
        const attemptDoc = {
            sessionId,
            deviceId,
            category: session.category,
            difficulty: session.difficulty,
            score,
            totalQuestions,
            percentage: pct,
            durationMs,
            createdAt: firestore_1.FieldValue.serverTimestamp()
        };
        tx.set(attemptRef, attemptDoc);
        tx.update(sessionRef, {
            status: "finished",
            score,
            currentIndex: totalQuestions,
            finishedAt: now,
            updatedAt: firestore_1.FieldValue.serverTimestamp()
        });
        return {
            attemptId: attemptRef.id,
            score,
            totalQuestions,
            percentage: pct,
            category: session.category,
            difficulty: session.difficulty,
            finishedAt: now.toMillis()
        };
    });
    return result;
});
