"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
exports.invalidArgument = invalidArgument;
exports.notFound = notFound;
exports.failedPrecondition = failedPrecondition;
exports.permissionDenied = permissionDenied;
const https_1 = require("firebase-functions/v2/https");
function invalidArgument(message) {
    throw new https_1.HttpsError("invalid-argument", message);
}
function notFound(message) {
    throw new https_1.HttpsError("not-found", message);
}
function failedPrecondition(message) {
    throw new https_1.HttpsError("failed-precondition", message);
}
function permissionDenied(message) {
    throw new https_1.HttpsError("permission-denied", message);
}
