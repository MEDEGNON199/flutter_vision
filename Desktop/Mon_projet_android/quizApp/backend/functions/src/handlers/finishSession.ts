import { FieldValue, getFirestore, Timestamp } from "firebase-admin/firestore";
import { onCall } from "firebase-functions/v2/https";
import { COLLECTIONS } from "../config";
import { failedPrecondition, notFound, permissionDenied } from "../errors";
import type { AttemptDoc, SessionDoc } from "../types";
import { percentage, timestampToMs } from "../utils";
import { parseFinishSessionInput } from "../validators";

const db = getFirestore();

export const finishSession = onCall(async (request) => {
  const { sessionId, deviceId } = parseFinishSessionInput(request.data);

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

    const answers = session.answers ?? {};
    const score = Object.values(answers).filter((a) => a.isCorrect).length;
    const totalQuestions = session.totalQuestions;
    const pct = percentage(score, totalQuestions);
    const now = Timestamp.now();

    const durationMs = Math.max(0, timestampToMs(now) - timestampToMs(session.createdAt));
    const attemptRef = db.collection(COLLECTIONS.ATTEMPTS).doc();

    const attemptDoc: Omit<AttemptDoc, "createdAt"> & { createdAt: FieldValue } = {
      sessionId,
      deviceId,
      category: session.category,
      difficulty: session.difficulty,
      score,
      totalQuestions,
      percentage: pct,
      durationMs,
      createdAt: FieldValue.serverTimestamp()
    };

    tx.set(attemptRef, attemptDoc);
    tx.update(sessionRef, {
      status: "finished",
      score,
      currentIndex: totalQuestions,
      finishedAt: now,
      updatedAt: FieldValue.serverTimestamp()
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

