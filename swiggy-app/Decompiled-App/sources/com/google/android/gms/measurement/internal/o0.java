package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u3 f21543a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21544c;

    public o0(u3 u3Var) {
        this.f21543a = u3Var;
    }

    public final void a() {
        u3 u3Var = this.f21543a;
        u3Var.Y();
        u3Var.zzl().v();
        u3Var.zzl().v();
        if (this.b) {
            u3Var.zzj().o.b("Unregistering connectivity change receiver");
            this.b = false;
            this.f21544c = false;
            try {
                u3Var.f21669l.f21411a.unregisterReceiver(this);
            } catch (IllegalArgumentException e2) {
                u3Var.zzj().f21443g.c("Failed to unregister the network broadcast receiver", e2);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        u3 u3Var = this.f21543a;
        u3Var.Y();
        String action = intent.getAction();
        u3Var.zzj().o.c("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            u3Var.zzj().f21446j.c("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        n0 n0Var = u3Var.b;
        u3.p(n0Var);
        boolean zD = n0Var.D();
        if (this.f21544c != zD) {
            this.f21544c = zD;
            u3Var.zzl().E(new r0(this, zD));
        }
    }
}
