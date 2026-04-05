"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
exports.shuffle = shuffle;
exports.percentage = percentage;
exports.timestampToMs = timestampToMs;
function shuffle(items) {
    const copy = [...items];
    for (let i = copy.length - 1; i > 0; i -= 1) {
        const j = Math.floor(Math.random() * (i + 1));
        [copy[i], copy[j]] = [copy[j], copy[i]];
    }
    return copy;
}
function percentage(score, totalQuestions) {
    if (totalQuestions <= 0)
        return 0;
    return Math.round((score / totalQuestions) * 100);
}
function timestampToMs(value) {
    if (!value)
        return Date.now();
    return value.toMillis();
}
