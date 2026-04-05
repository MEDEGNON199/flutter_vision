# Firebase Functions (Sans Auth)

## Prérequis
- Node 20
- Firebase CLI (`npm i -g firebase-tools`)
- Projet Firebase créé

## 1) Lier le projet
```bash
firebase use --add
```

## 2) Installer les dépendances Functions
```bash
cd backend/functions
npm install
```

## 3) Build
```bash
npm run build
```

## 4) Déployer rules + indexes + functions
Depuis la racine `quizApp`:
```bash
firebase deploy --only firestore:rules,firestore:indexes
firebase deploy --only functions
```

## Endpoints disponibles
- `startSession`
- `submitAnswer`
- `finishSession`

## Import massif des questions

Script:
- `scripts/import-questions.js`

Cas simple (fichier actuel de l'app):
```bash
npm run import:questions -- --dry-run
npm run import:questions -- --project-id your-firebase-project-id
```

Avec un fichier personnalisé:
```bash
npm run import:questions -- --file ../path/to/questions.json --project-id your-firebase-project-id
```

Avec service account JSON explicite:
```bash
npm run import:questions -- --credentials ../service-account.json --project-id your-firebase-project-id
```

Options:
- `--dry-run`: valide sans écrire
- `--file`: chemin JSON (array direct ou `{ "questions": [] }`)
- `--project-id`: projet Firebase cible
- `--credentials`: JSON service account
- `--batch-size`: 50..500 (défaut 500)
- `--collection`: défaut `question_bank`

## Exemple client Expo (callable)
```ts
import { initializeApp } from "firebase/app";
import { getFunctions, httpsCallable } from "firebase/functions";

const app = initializeApp({ /* config */ });
const functions = getFunctions(app, "us-central1");

const startSession = httpsCallable(functions, "startSession");
const res = await startSession({
  category: "Science",
  difficulty: "easy",
  deviceId: "your-local-device-id"
});
```
