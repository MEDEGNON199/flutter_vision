import { FieldValue, getFirestore, Timestamp } from "firebase-admin/firestore";
import { onCall } from "firebase-functions/v2/https";
import { COLLECTIONS, QUIZ_CONFIG } from "../config";
import { failedPrecondition, notFound, permissionDenied } from "../errors";
import type { QuestionDoc, SessionDoc } from "../types";
import { timestampToMs } from "../utils";
import { parseSubmitAnswerInput } from "../validators";

const db = getFirestore();

export const submitAnswer = onCall(async (request) => {
  const { sessionId, deviceId, questionId, selectedAnswer } = parseSubmitAnswerInput(request.data);

  const result = await db.runTransaction(async (tx) => {
    const sessionRef = db.collection(COLLECTIONS.SESSIONS).doc(sessionId);
    const sessionSnap = await tx.get(sessionRef);
    if (!sessionSnap.exists) {
      notFound("SESSION_NOT_FOUND");
    }

    const session = sessionSnap.data() as SessionDoc;
    if (session.deviceId !== deviceId) {
      permissionDenied("SESSION_OWNERSHIP_MISMATCH");
    }
    if (session.status === "finished") {
      failedPrecondition("SESSION_ALREADY_FINALIZED");
    }

    const createdAtMs = timestampToMs(session.createdAt);
    if (Date.now() - createdAtMs > QUIZ_CONFIG.SESSION_TTL_MS) {
      failedPrecondition("SESSION_EXPIRED");
    }

    if (!session.questionIds.includes(questionId)) {
      failedPrecondition("QUESTION_MISMATCH");
    }
    if (session.answers?.[questionId]) {
      failedPrecondition("ALREADY_ANSWERED");
    }

    const questionSnap = await tx.get(
      db.collection(COLLECTIONS.QUESTION_BANK).doc(questionId)
    );
    if (!questionSnap.exists) {
      notFound("QUESTION_NOT_FOUND");
    }
    const question = questionSnap.data() as QuestionDoc;

    if (!Array.isArray(question.options) || !question.options.includes(selectedAnswer)) {
      failedPrecondition("INVALID_ANSWER");
    }

    const expected = session.answerKey?.[questionId];
    if (!expected) {
      failedPrecondition("QUESTION_MISMATCH");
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
        answeredAt: Timestamp.now()
      },
      score: nextScore,
      currentIndex: answeredCount,
      status: isFinished ? "ready_to_finish" : "active",
      updatedAt: FieldValue.serverTimestamp()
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

