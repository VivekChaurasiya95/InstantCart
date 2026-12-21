import { existsSync } from "node:fs";
import { dirname, join } from "node:path";
import { fileURLToPath } from "node:url";
import { createPool } from "@instantcart/db";
import { buildApp } from "./app.js";
import { PostgresSync } from "./pg-persistence.js";

const __dirname = dirname(fileURLToPath(import.meta.url));
const rootEnvPath = join(__dirname, "..", "..", "..", ".env");
if (
  existsSync(rootEnvPath) &&
  (!process.env.DATABASE_URL || !process.env.FIREBASE_PROJECT_ID || !process.env.ADMIN_PASSCODE)
) {
  try {
    process.loadEnvFile(rootEnvPath);
  } catch {
    // Ignore if already loaded or unreadable
  }
}

const port = Number(process.env.PORT ?? 3000);
const host = process.env.HOST ?? "0.0.0.0";

const app = buildApp();

async function bootstrap() {
  if (process.env.DATABASE_URL) {
    try {
      const pool = createPool(process.env.DATABASE_URL);
      await pool.query("SELECT 1");
      const pgSync = new PostgresSync(pool);
      await pgSync.ensureSeeded();
      await pgSync.hydrateMerchants(app.services.catalog);
      app.services.pgSync = pgSync;
      console.info("Connected to PostgreSQL + PostGIS and hydrated catalog.");
    } catch (err) {
      console.warn("PostgreSQL not reachable yet (running in-memory fallback):", (err as Error).message);
    }
  }

  await app.listen({ port, host });
  console.info(`InstantCart API listening on http://${host}:${port}`);
}

bootstrap().catch((err) => {
  app.log.error(err);
  process.exit(1);
});
