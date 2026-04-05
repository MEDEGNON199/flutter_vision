import { initializeApp } from "firebase-admin/app";
import { setGlobalOptions } from "firebase-functions/v2";
import { finishSession } from "./handlers/finishSession";
import { startSession } from "./handlers/startSession";
import { submitAnswer } from "./handlers/submitAnswer";

initializeApp();
setGlobalOptions({ region: "us-central1", maxInstances: 10 });

export { startSession, submitAnswer, finishSession };

