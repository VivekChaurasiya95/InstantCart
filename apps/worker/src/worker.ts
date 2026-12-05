import { InMemoryOutboxStore, OutboxStore } from "@instantcart/db";

export class OutboxRelay {
  private running = false;

  constructor(private readonly outbox: OutboxStore) {}

  async runOnce(): Promise<number> {
    const events = await this.outbox.fetchUnpublished(50);
    for (const evt of events) {
      // Phase 1+ will publish to BullMQ / Redis Streams
      await this.outbox.markPublished(evt.id);
    }
    return events.length;
  }

  start(intervalMs = 1000): void {
    this.running = true;
    const tick = async () => {
      if (!this.running) return;
      try {
        await this.runOnce();
      } catch (err) {
        console.error("OutboxRelay error:", err);
      }
      if (this.running) {
        setTimeout(tick, intervalMs);
      }
    };
    setTimeout(tick, intervalMs);
  }

  stop(): void {
    this.running = false;
  }
}

if (import.meta.url === `file://${process.argv[1]}`) {
  const relay = new OutboxRelay(new InMemoryOutboxStore());
  relay.start();
  console.info("InstantCart worker started (OutboxRelay)");
}

