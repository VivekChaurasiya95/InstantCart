import { existsSync, readdirSync, readFileSync } from "node:fs";
import { join, dirname } from "node:path";
import { fileURLToPath } from "node:url";
import { createPool, withTransaction } from "./db.js";

const __dirname = dirname(fileURLToPath(import.meta.url));
const rootEnvPath = join(__dirname, "..", "..", "..", ".env");
if (!process.env.DATABASE_URL && existsSync(rootEnvPath)) {
  process.loadEnvFile(rootEnvPath);
}
const migrationsDir = join(__dirname, "..", "migrations");

async function runMigrations(): Promise<void> {
  const pool = createPool();
  try {
    await pool.query(`
      CREATE TABLE IF NOT EXISTS _migrations (
        filename TEXT PRIMARY KEY,
        applied_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
      )
    `);

    const files = readdirSync(migrationsDir)
      .filter((f) => f.endsWith(".sql"))
      .sort();

    for (const file of files) {
      const existing = await pool.query(`SELECT 1 FROM _migrations WHERE filename = $1`, [file]);
      if ((existing.rowCount ?? 0) > 0) {
        continue;
      }
      const sql = readFileSync(join(migrationsDir, file), "utf8");
      await withTransaction(pool, async (client) => {
        await client.query(sql);
        await client.query(`INSERT INTO _migrations (filename) VALUES ($1)`, [file]);
      });
      console.info(`Applied migration: ${file}`);
    }
  } finally {
    await pool.end();
  }
}

runMigrations().catch((err) => {
  console.error("Migration failed:", err);
  process.exit(1);
});

