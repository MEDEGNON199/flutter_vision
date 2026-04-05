# Backend Starter (Firebase Sans Auth)

## Fichiers
- `firestore-schema.md`: modèle de données
- `firestore.rules`: règles de sécurité Firestore
- `firestore.indexes.json`: indexes Firestore
- `functions-contracts.md`: contrats API Cloud Functions

## Ordre recommandé
1. Créer le projet Firebase et activer Firestore + Functions.
2. Déployer rules + indexes.
3. Importer les questions dans `question_bank`.
4. Implémenter `startSession`, `submitAnswer`, `finishSession`.
5. Brancher l’app Expo sur ces endpoints.

