# Cloud Functions Contracts (Sans Auth)

## 1) `startSession`

### Input
```json
{
  "category": "Science",
  "difficulty": "easy",
  "deviceId": "uuid-local-device"
}
```

### Output
```json
{
  "sessionId": "sess_abc123",
  "category": "Science",
  "difficulty": "easy",
  "totalQuestions": 15,
  "questions": [
    {
      "id": "sci_easy_1",
      "question": "Quelle est la planète la plus proche du Soleil ?",
      "options": ["Mercure", "Vénus", "Mars", "Terre"]
    }
  ],
  "expiresAt": 0
}
```

### Errors
- `INVALID_ARGUMENT`
- `INSUFFICIENT_QUESTIONS`
- `INTERNAL`

---

## 2) `submitAnswer`

### Input
```json
{
  "sessionId": "sess_abc123",
  "deviceId": "uuid-local-device",
  "questionId": "sci_easy_1",
  "selectedAnswer": "Mercure"
}
```

### Output
```json
{
  "isCorrect": true,
  "score": 4,
  "answeredCount": 5,
  "totalQuestions": 15,
  "isFinished": false,
  "nextQuestionId": "sci_easy_6"
}
```

### Errors
- `SESSION_NOT_FOUND`
- `SESSION_OWNERSHIP_MISMATCH`
- `SESSION_EXPIRED`
- `ALREADY_ANSWERED`
- `QUESTION_MISMATCH`
- `INVALID_ANSWER`

---

## 3) `finishSession`

### Input
```json
{
  "sessionId": "sess_abc123",
  "deviceId": "uuid-local-device"
}
```

### Output
```json
{
  "attemptId": "att_789",
  "score": 11,
  "totalQuestions": 15,
  "percentage": 73,
  "category": "Science",
  "difficulty": "easy",
  "finishedAt": 0
}
```

### Errors
- `SESSION_NOT_FOUND`
- `SESSION_OWNERSHIP_MISMATCH`
- `SESSION_ALREADY_FINALIZED`
- `INTERNAL`

---

## Notes d’implémentation

- Les réponses correctes ne doivent jamais être renvoyées au client.
- `submitAnswer` est l’unique source de vérité du score.
- `finishSession` doit recalculer le score à partir de `answers` pour sécurité.
- Ajouter App Check plus tard pour réduire les abus sans imposer d’auth.

