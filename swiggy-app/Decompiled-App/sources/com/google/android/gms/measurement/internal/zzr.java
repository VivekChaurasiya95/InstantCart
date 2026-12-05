package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.zzrl;

/* JADX INFO: loaded from: classes4.dex */
public final class zzr extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f21770a;

    public zzr(f1 f1Var) {
        this.f21770a = f1Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        f1 f1Var = this.f21770a;
        if (intent == null) {
            h0 h0Var = f1Var.f21418i;
            f1.d(h0Var);
            h0Var.f21446j.b("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            h0 h0Var2 = f1Var.f21418i;
            f1.d(h0Var2);
            h0Var2.f21446j.b("App receiver called with null action");
            return;
        }
        if (!action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            h0 h0Var3 = f1Var.f21418i;
            f1.d(h0Var3);
            h0Var3.f21446j.b("App receiver called with unknown action");
        } else if (zzrl.zza() && f1Var.f21416g.I(null, t.G0)) {
            h0 h0Var4 = f1Var.f21418i;
            f1.d(h0Var4);
            h0Var4.o.b("App receiver notified triggers are available");
            a1 a1Var = f1Var.f21419j;
            f1.d(a1Var);
            r0 r0Var = new r0(3);
            r0Var.b = f1Var;
            a1Var.E(r0Var);
        }
    }
}
