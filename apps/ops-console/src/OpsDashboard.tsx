import React from "react";
import { dlsTheme } from "@instantcart/dls-tokens";

export interface OpsOrderRow {
  readonly id: string;
  readonly status: string;
  readonly merchantCount: number;
  readonly totalAmountMinor: number;
}

export interface OpsRecoveryCaseRow {
  readonly id: string;
  readonly parentOrderId: string;
  readonly triggerType: string;
  readonly recommendedStrategy: string;
  readonly chosenStrategy?: string;
  readonly status: string;
}

export interface OpsDashboardProps {
  orders: readonly OpsOrderRow[];
  recoveryCases: readonly OpsRecoveryCaseRow[];
  onExecuteSplit: (caseId: string) => void;
  onRunReconciliation: () => void;
}

export function OpsDashboard({
  orders,
  recoveryCases,
  onExecuteSplit,
  onRunReconciliation
}: OpsDashboardProps) {
  return (
    <div style={{ fontFamily: "system-ui, sans-serif", background: dlsTheme.colors.bgSecondary, minHeight: "100vh", padding: 24 }}>
      <header style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 20 }}>
        <h1 style={{ margin: 0, color: dlsTheme.colors.textHighest }}>InstantCart · Ops & Recovery Console</h1>
        <button onClick={onRunReconciliation}>Run Daily Reconciliation</button>
      </header>

      <section style={{ marginBottom: 24 }}>
        <h2>Live Orders ({orders.length})</h2>
        <div style={{ display: "grid", gap: 8 }}>
          {orders.map((o) => (
            <div
              key={o.id}
              style={{
                background: dlsTheme.colors.bgPrimary,
                borderRadius: dlsTheme.radii.sm,
                padding: 12,
                display: "flex",
                justifyContent: "space-between"
              }}
            >
              <span>Order #{o.id.slice(0, 8)} ({o.merchantCount} store{o.merchantCount > 1 ? "s" : ""})</span>
              <span>₹{(o.totalAmountMinor / 100).toFixed(2)}</span>
              <strong style={{ color: dlsTheme.colors.primary }}>{o.status}</strong>
            </div>
          ))}
        </div>
      </section>

      <section>
        <h2>Recovery Workbench ({recoveryCases.length})</h2>
        <div style={{ display: "grid", gap: 8 }}>
          {recoveryCases.map((rc) => (
            <div
              key={rc.id}
              style={{
                background: dlsTheme.colors.bgPrimary,
                borderRadius: dlsTheme.radii.sm,
                padding: 12,
                display: "flex",
                justifyContent: "space-between",
                alignItems: "center"
              }}
            >
              <div>
                <strong>{rc.triggerType}</strong> · Recommended: {rc.recommendedStrategy}
                {rc.chosenStrategy ? ` (Chosen: ${rc.chosenStrategy})` : ""}
              </div>
              {rc.status === "OPEN" && (
                <button onClick={() => onExecuteSplit(rc.id)}>Execute Split</button>
              )}
            </div>
          ))}
        </div>
      </section>
    </div>
  );
}

