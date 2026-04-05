# Firebase Backend Schema (Sans Auth)

## Objectif
Backend quiz sans authentification utilisateur, basé sur un `deviceId` généré côté mobile.

## Collections

### `question_bank/{questionId}`
Source de vérité des questions. Lecture client bloquée (accès via Cloud Functions seulement).

Exemple:
```json
{
  "id": "sci_easy_1",
  "category": "Science",
  "difficulty": "easy",
  "question": "Quelle est la planète la plus proche du Soleil ?",
  "options": ["Mercure", "Vénus", "Mars", "Terre"],
  "correctAnswer": "Mercure",
  "isActive": true,
  "createdAt": 0,
  "updatedAt": 0
}
```

### `sessions/{sessionId}`
Session de jeu active/terminée par appareil.

Exemple:
```json
{
  "deviceId": "a1b2c3d4-e5f6-....",
  "category": "Science",
  "difficulty": "easy",
  "status": "active",
  "totalQuestions": 15,
  "currentIndex": 3,
  "score": 2,
  "questionIds": ["sci_easy_1", "sci_easy_7"],
  "answerKey": {
    "sci_easy_1": "Mercure",
    "sci_easy_7": "32"
  },
  "answers": {
    "sci_easy_1": {
      "selectedAnswer": "Mercure",
      "isCorrect": true,
      "answeredAt": 0
    }
  },
  "createdAt": 0,
  "updatedAt": 0,
  "finishedAt": null
}
```

### `attempts/{attemptId}`
Historique finalisé des parties.

Exemple:
```json
{
  "sessionId": "session_123",
  "deviceId": "a1b2c3d4-e5f6-....",
  "category": "Science",
  "difficulty": "easy",
  "score": 11,
  "totalQuestions": 15,
  "percentage": 73,
  "durationMs": 218000,
  "createdAt": 0
}
```

### `leaderboard_daily/{yyyy-mm-dd}/entries/{entryId}` (optionnel)
Classement public minimal (sans données sensibles).

Exemple:
```json
{
  "deviceIdHash": "7f9a...f1",
  "score": 12,
  "percentage": 80,
  "category": "Science",
  "difficulty": "hard",
  "createdAt": 0
}
```

## Flux métier

1. `startSession(category, difficulty, deviceId)`
- Sélectionne 15 questions actives
- Crée `sessions/{sessionId}`
- Retourne les questions sans `correctAnswer`

2. `submitAnswer(sessionId, questionId, selectedAnswer, deviceId)`
- Vérifie propriétaire (`deviceId`) + session active
- Empêche double réponse
- Recalcule `isCorrect` côté serveur
- Met à jour score / progression

3. `finishSession(sessionId, deviceId)`
- Vérifie propriétaire
- Fige la session
- Écrit `attempts`
- (optionnel) pousse une entrée leaderboard

## Validation côté serveur

- `deviceId`: string non vide, longueur 16-128
- `difficulty`: `easy | medium | hard`
- `category`: whitelist (ou table de config)
- `selectedAnswer`: doit exister dans les options de la question
- session expirée refusée (TTL recommandé: 2 heures)

