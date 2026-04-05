"use strict";

const fs = require("node:fs");
const path = require("node:path");
const { initializeApp, cert, applicationDefault } = require("firebase-admin/app");
const { getFirestore, FieldValue } = require("firebase-admin/firestore");

function parseArgs(argv) {
  const args = {
    file: path.resolve(__dirname, "../../../src/data/questions.json"),
    dryRun: false,
    projectId: "",
    credentials: "",
    batchSize: 500,
    collection: "question_bank"
  };

  for (let i = 2; i < argv.length; i += 1) {
    const token = argv[i];
    const next = argv[i + 1];

    if (token === "--file" && next) {
      args.file = path.resolve(process.cwd(), next);
      i += 1;
    } else if (token === "--dry-run") {
      args.dryRun = true;
    } else if (token === "--project-id" && next) {
      args.projectId = next;
      i += 1;
    } else if (token === "--credentials" && next) {
      args.credentials = path.resolve(process.cwd(), next);
      i += 1;
    } else if (token === "--batch-size" && next) {
      args.batchSize = Math.max(50, Math.min(500, Number(next) || 500));
      i += 1;
    } else if (token === "--collection" && next) {
      args.collection = next;
      i += 1;
    }
  }

  return args;
}

function assertQuestion(question, index) {
  const prefix = `Invalid question at index ${index}`;
  if (!question || typeof question !== "object") throw new Error(`${prefix}: must be object`);
  if (typeof question.id !== "string" || question.id.trim().length === 0) throw new Error(`${prefix}: id`);
  if (typeof question.category !== "string" || question.category.trim().length === 0) throw new Error(`${prefix}: category`);
  if (!["easy", "medium", "hard"].includes(question.difficulty)) throw new Error(`${prefix}: difficulty`);
  if (typeof question.question !== "string" || question.question.trim().length < 5) throw new Error(`${prefix}: question`);
  if (!Array.isArray(question.options) || question.options.length < 2) throw new Error(`${prefix}: options`);
  if (typeof question.correctAnswer !== "string" || question.correctAnswer.trim().length === 0) throw new Error(`${prefix}: correctAnswer`);
  if (!question.options.includes(question.correctAnswer)) throw new Error(`${prefix}: correctAnswer not in options`);
}

function loadQuestions(filePath) {
  const raw = fs.readFileSync(filePath, "utf8");
  const json = JSON.parse(raw);
  const questions = Array.isArray(json) ? json : json.questions;
  if (!Array.isArray(questions)) {
    throw new Error("Input must be an array or an object with .questions array");
  }
  questions.forEach(assertQuestion);
  return questions;
}

function toQuestionDoc(question) {
  return {
    id: question.id,
    category: question.category,
    difficulty: question.difficulty,
    question: question.question,
    options: question.options,
    correctAnswer: question.correctAnswer,
    isActive: true,
    updatedAt: FieldValue.serverTimestamp(),
    createdAt: FieldValue.serverTimestamp()
  };
}

async function run() {
  const args = parseArgs(process.argv);
  const questions = loadQuestions(args.file);

  console.log(`[import] File: ${args.file}`);
  console.log(`[import] Questions loaded: ${questions.length}`);
  console.log(`[import] Collection: ${args.collection}`);
  console.log(`[import] Batch size: ${args.batchSize}`);
  console.log(`[import] Dry run: ${args.dryRun ? "yes" : "no"}`);

  if (args.dryRun) {
    console.log("[import] Dry-run complete. No write performed.");
    return;
  }

  const appOptions = {};
  if (args.projectId) appOptions.projectId = args.projectId;

  if (args.credentials) {
    const serviceAccount = JSON.parse(fs.readFileSync(args.credentials, "utf8"));
    appOptions.credential = cert(serviceAccount);
  } else {
    appOptions.credential = applicationDefault();
  }

  initializeApp(appOptions);
  const db = getFirestore();
  const writer = db.bulkWriter();

  let written = 0;
  writer.onWriteError((error) => {
    console.error(`[import] Write error on ${error.documentRef.path}:`, error.message);
    if (error.failedAttempts < 3) {
      return true;
    }
    return false;
  });

  for (let i = 0; i < questions.length; i += 1) {
    const q = questions[i];
    const ref = db.collection(args.collection).doc(q.id);
    writer.set(ref, toQuestionDoc(q), { merge: true });
    written += 1;

    if (written % args.batchSize === 0) {
      await writer.flush();
      console.log(`[import] Progress: ${written}/${questions.length}`);
    }
  }

  await writer.close();
  console.log(`[import] Done. Documents upserted: ${written}`);
}

run().catch((err) => {
  console.error("[import] Failed:", err.message);
  process.exitCode = 1;
});

