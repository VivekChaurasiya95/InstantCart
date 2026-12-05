package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21349a = 0;
    public /* synthetic */ Bundle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ x1 f21350c;

    public b2(x1 x1Var, Bundle bundle) {
        this.b = bundle;
        this.f21350c = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21349a) {
            case 0:
                x1 x1Var = this.f21350c;
                Bundle bundleC0 = this.b;
                f1 f1Var = (f1) x1Var.b;
                if (!bundleC0.isEmpty()) {
                    bundleC0 = x1Var.c0(bundleC0);
                }
                x1Var.t().A.k0(bundleC0);
                u2 u2VarM = f1Var.m();
                u2VarM.v();
                u2VarM.z();
                if (!u2VarM.L() || u2VarM.u().A0() >= 243100) {
                    u2 u2VarM2 = f1Var.m();
                    u2VarM2.v();
                    u2VarM2.z();
                    if (((f1) u2VarM2.b).f21416g.I(null, t.k1)) {
                        u2VarM2.E(new a3(u2VarM2, u2VarM2.O(false), bundleC0, 1));
                    }
                    break;
                }
                break;
            default:
                x1 x1Var2 = this.f21350c;
                Bundle bundle = this.b;
                x1Var2.v();
                x1Var2.z();
                String string = bundle.getString("name");
                String string2 = bundle.getString(FirebaseAnalytics.Param.ORIGIN);
                com.google.android.gms.common.internal.c0.f(string);
                com.google.android.gms.common.internal.c0.f(string2);
                com.google.android.gms.common.internal.c0.i(bundle.get("value"));
                f1 f1Var2 = (f1) x1Var2.b;
                if (!f1Var2.e()) {
                    x1Var2.zzj().o.b("Conditional property not set since app measurement is disabled");
                } else {
                    zzok zzokVar = new zzok(bundle.getLong("triggered_timestamp"), bundle.get("value"), string, string2);
                    try {
                        a4 a4VarU = x1Var2.u();
                        bundle.getString("app_id");
                        zzbh zzbhVarI = a4VarU.I(bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true);
                        a4 a4VarU2 = x1Var2.u();
                        bundle.getString("app_id");
                        zzbh zzbhVarI2 = a4VarU2.I(bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true);
                        a4 a4VarU3 = x1Var2.u();
                        bundle.getString("app_id");
                        f1Var2.m().C(new zzaf(bundle.getString("app_id"), string2, zzokVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), zzbhVarI2, bundle.getLong("trigger_timeout"), zzbhVarI, bundle.getLong("time_to_live"), a4VarU3.I(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true)));
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
        }
    }

    public /* synthetic */ b2() {
    }
}
