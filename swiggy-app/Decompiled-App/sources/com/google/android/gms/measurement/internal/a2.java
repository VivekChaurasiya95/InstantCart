package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21332a = 0;
    public /* synthetic */ Bundle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ x1 f21333c;

    public a2(x1 x1Var, Bundle bundle) {
        this.b = bundle;
        this.f21333c = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21332a) {
            case 0:
                x1 x1Var = this.f21333c;
                Bundle bundle = this.b;
                f1 f1Var = (f1) x1Var.b;
                Bundle bundleC0 = bundle.isEmpty() ? bundle : x1Var.c0(bundle);
                x1Var.t().A.k0(bundleC0);
                if (!bundle.isEmpty() || f1Var.f21416g.I(null, t.i1)) {
                    u2 u2VarM = f1Var.m();
                    u2VarM.v();
                    u2VarM.z();
                    u2VarM.E(new a3(u2VarM, u2VarM.O(false), bundleC0, 0));
                }
                break;
            default:
                x1 x1Var2 = this.f21333c;
                Bundle bundle2 = this.b;
                x1Var2.v();
                x1Var2.z();
                String string = bundle2.getString("name");
                com.google.android.gms.common.internal.c0.f(string);
                f1 f1Var2 = (f1) x1Var2.b;
                if (!f1Var2.e()) {
                    x1Var2.zzj().o.b("Conditional property not cleared since app measurement is disabled");
                } else {
                    zzok zzokVar = new zzok(0L, null, string, "");
                    try {
                        a4 a4VarU = x1Var2.u();
                        bundle2.getString("app_id");
                        f1Var2.m().C(new zzaf(bundle2.getString("app_id"), "", zzokVar, bundle2.getLong("creation_timestamp"), bundle2.getBoolean("active"), bundle2.getString("trigger_event_name"), null, bundle2.getLong("trigger_timeout"), null, bundle2.getLong("time_to_live"), a4VarU.I(bundle2.getString("expired_event_name"), bundle2.getBundle("expired_event_params"), "", bundle2.getLong("creation_timestamp"), true)));
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
        }
    }

    public /* synthetic */ a2() {
    }
}
