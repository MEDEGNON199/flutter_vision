import { ALLOWED_DIFFICULTIES, Difficulty, QUIZ_CONFIG } from "./config";
import { invalidArgument } from "./errors";

export interface StartSessionInput {
  category: string;
  difficulty: Difficulty;
  deviceId: string;
}

export interface SubmitAnswerInput {
  sessionId: string;
  deviceId: string;
  questionId: string;
  selectedAnswer: string;
}

export interface FinishSessionInput {
  sessionId: string;
  deviceId: string;
}

function asNonEmptyString(value: unknown, field: string): string {
  if (typeof value !== "string" || value.trim().length === 0) {
    invalidArgument(`${field} is required`);
  }
  return value.trim();
}

function validateDeviceId(deviceId: string): string {
  if (
    deviceId.length < QUIZ_CONFIG.DEVICE_ID_MIN ||
    deviceId.length > QUIZ_CONFIG.DEVICE_ID_MAX
  ) {
    invalidArgument("deviceId length is invalid");
  }
  return deviceId;
}

export function parseStartSessionInput(data: unknown): StartSessionInput {
  if (typeof data !== "object" || data === null) {
    invalidArgument("Invalid payload");
  }

  const payload = data as Record<string, unknown>;
  const category = asNonEmptyString(payload.category, "category");
  const rawDifficulty = asNonEmptyString(payload.difficulty, "difficulty");
  const deviceId = validateDeviceId(asNonEmptyString(payload.deviceId, "deviceId"));

  if (!ALLOWED_DIFFICULTIES.includes(rawDifficulty as Difficulty)) {
    invalidArgument("difficulty must be easy|medium|hard");
  }

  return {
    category,
    difficulty: rawDifficulty as Difficulty,
    deviceId
  };
}

export function parseSubmitAnswerInput(data: unknown): SubmitAnswerInput {
  if (typeof data !== "object" || data === null) {
    invalidArgument("Invalid payload");
  }
  const payload = data as Record<string, unknown>;

  return {
    sessionId: asNonEmptyString(payload.sessionId, "sessionId"),
    deviceId: validateDeviceId(asNonEmptyString(payload.deviceId, "deviceId")),
    questionId: asNonEmptyString(payload.questionId, "questionId"),
    selectedAnswer: asNonEmptyString(payload.selectedAnswer, "selectedAnswer")
  };
}

export function parseFinishSessionInput(data: unknown): FinishSessionInput {
  if (typeof data !== "object" || data === null) {
    invalidArgument("Invalid payload");
  }
  const payload = data as Record<string, unknown>;

  return {
    sessionId: asNonEmptyString(payload.sessionId, "sessionId"),
    deviceId: validateDeviceId(asNonEmptyString(payload.deviceId, "deviceId"))
  };
}

