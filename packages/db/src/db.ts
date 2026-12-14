import { Pool, PoolClient, QueryResult, QueryResultRow } from "pg";
import { DomainError } from "@instantcart/shared-kernel";

export type { Pool, PoolClient };

export interface Queryable {
  query<T extends QueryResultRow = QueryResultRow>(
    text: string,
    values?: unknown[]
  ): Promise<QueryResult<T>>;
}

export class OptimisticLockError extends DomainError {
  constructor(entityType: string, entityId: string, expectedVersion: number) {
    super(
      "OPTIMISTIC_LOCK_CONFLICT",
      `Optimistic lock conflict on ${entityType}(${entityId}) at version ${expectedVersion}`,
      409,
      { entityType, entityId, expectedVersion }
    );
  }
}

export function createPool(connectionString = process.env.DATABASE_URL): Pool {
  if (!connectionString) {
    throw new Error("DATABASE_URL is required");
  }
  return new Pool({ connectionString, max: 20 });
}

export async function withTransaction<T>(
  pool: Pool,
  fn: (client: PoolClient) => Promise<T>
): Promise<T> {
  const client = await pool.connect();
  try {
    await client.query("BEGIN");
    const result = await fn(client);
    await client.query("COMMIT");
    return result;
  } catch (error) {
    await client.query("ROLLBACK");
    throw error;
  } finally {
    client.release();
  }
}

export function assertOptimisticUpdate(
  rowCount: number | null,
  entityType: string,
  entityId: string,
  expectedVersion: number
): void {
  if (!rowCount || rowCount === 0) {
    throw new OptimisticLockError(entityType, entityId, expectedVersion);
  }
}

