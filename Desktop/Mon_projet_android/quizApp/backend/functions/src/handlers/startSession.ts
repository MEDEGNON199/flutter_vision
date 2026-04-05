import { FieldValue, getFirestore } from "firebase-admin/firestore";
import { onCall } from "firebase-functions/v2/https";
import { COLLECTIONS, QUIZ_CONFIG } from "../config";
import { failedPrecondition } from "../errors";
import type { QuestionDoc, SessionDoc } from "../types";
import { shuffle } from "../utils";
import { parseStartSessionInput } from "../validators";

const db = getFirestore();

export const startSession = onCall(async (request) => {
  const { category, difficulty, deviceId } = parseStartSessionInput(request.data);

  const questionsSnapshot = await db
    .collection(COLLECTIONS.QUESTION_BANK)
    .where("category", "==", category)
    .where("difficulty", "==", difficulty)
    .where("isActive", "==", true)
    .get();

  const allQuestions = questionsSnapshot.docs.map((doc) => doc.data() as QuestionDoc);
  if (allQuestions.length < QUIZ_CONFIG.QUESTIONS_PER_SESSION) {
    failedPrecondition("INSUFFICIENT_QUESTIONS");
  }

  const selected = shuffle(allQuestions).slice(0, QUIZ_CONFIG.QUESTIONS_PER_SESSION);
  const selectedWithShuffledOptions = selected.map((q) => ({
    ...q,
    options: shuffle(q.options)
  }));

  const questionIds = selectedWithShuffledOptions.map((q) => q.id);
  const answerKey = Object.fromEntries(
    selectedWithShuffledOptions.map((q) => [q.id, q.correctAnswer])
  );

  const sessionRef = db.collection(COLLECTIONS.SESSIONS).doc();
  const now = FieldValue.serverTimestamp();

  const sessionDoc: Omit<SessionDoc, "createdAt" | "updatedAt"> & {
    createdAt: FieldValue;
    updatedAt: FieldValue;
  } = {
    deviceId,
    category,
    difficulty,
    status: "active",
    totalQuestions: QUIZ_CONFIG.QUESTIONS_PER_SESSION,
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
    totalQuestions: QUIZ_CONFIG.QUESTIONS_PER_SESSION,
    questions: selectedWithShuffledOptions.map((q) => ({
      id: q.id,
      question: q.question,
      options: q.options,
      correctAnswer: q.correctAnswer
    })),
    expiresInMs: QUIZ_CONFIG.SESSION_TTL_MS
  };
});
