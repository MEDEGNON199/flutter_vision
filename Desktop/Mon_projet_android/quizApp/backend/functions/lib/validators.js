"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
exports.parseStartSessionInput = parseStartSessionInput;
exports.parseSubmitAnswerInput = parseSubmitAnswerInput;
exports.parseFinishSessionInput = parseFinishSessionInput;
const config_1 = require("./config");
const errors_1 = require("./errors");
function asNonEmptyString(value, field) {
    if (typeof value !== "string" || value.trim().length === 0) {
        (0, errors_1.invalidArgument)(`${field} is required`);
    }
    return value.trim();
}
function validateDeviceId(deviceId) {
    if (deviceId.length < config_1.QUIZ_CONFIG.DEVICE_ID_MIN ||
        deviceId.length > config_1.QUIZ_CONFIG.DEVICE_ID_MAX) {
        (0, errors_1.invalidArgument)("deviceId length is invalid");
    }
    return deviceId;
}
function parseStartSessionInput(data) {
    if (typeof data !== "object" || data === null) {
        (0, errors_1.invalidArgument)("Invalid payload");
    }
    const payload = data;
    const category = asNonEmptyString(payload.category, "category");
    const rawDifficulty = asNonEmptyString(payload.difficulty, "difficulty");
    const deviceId = validateDeviceId(asNonEmptyString(payload.deviceId, "deviceId"));
    if (!config_1.ALLOWED_DIFFICULTIES.includes(rawDifficulty)) {
        (0, errors_1.invalidArgument)("difficulty must be easy|medium|hard");
    }
    return {
        category,
        difficulty: rawDifficulty,
        deviceId
    };
}
function parseSubmitAnswerInput(data) {
    if (typeof data !== "object" || data === null) {
        (0, errors_1.invalidArgument)("Invalid payload");
    }
    const payload = data;
    return {
        sessionId: asNonEmptyString(payload.sessionId, "sessionId"),
        deviceId: validateDeviceId(asNonEmptyString(payload.deviceId, "deviceId")),
        questionId: asNonEmptyString(payload.questionId, "questionId"),
        selectedAnswer: asNonEmptyString(payload.selectedAnswer, "selectedAnswer")
    };
}
function parseFinishSessionInput(data) {
    if (typeof data !== "object" || data === null) {
        (0, errors_1.invalidArgument)("Invalid payload");
    }
    const payload = data;
    return {
        sessionId: asNonEmptyString(payload.sessionId, "sessionId"),
        deviceId: validateDeviceId(asNonEmptyString(payload.deviceId, "deviceId"))
    };
}
