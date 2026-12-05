package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.airborne.ota.Constants;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21395a;
    public /* synthetic */ x1 b;

    public e1(x1 x1Var) {
        this.f21395a = 2;
        this.b = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21395a) {
            case 0:
                this.b.V();
                break;
            case 1:
                x1 x1Var = this.b;
                x1Var.v();
                if (x1Var.t().v.b()) {
                    x1Var.zzj().n.b("Deferred Deep Link already retrieved. Not fetching again.");
                } else {
                    long jF = x1Var.t().w.f();
                    x1Var.t().w.g(1 + jF);
                    if (jF >= 5) {
                        x1Var.zzj().f21446j.b("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        x1Var.t().v.a(true);
                    } else {
                        if (x1Var.t == null) {
                            x1Var.t = new e2(x1Var, (f1) x1Var.b, 2);
                        }
                        x1Var.t.b(0L);
                    }
                }
                break;
            case 2:
                u0 u0Var = this.b.r;
                f1 f1Var = u0Var.b;
                a1 a1Var = f1Var.f21419j;
                x1 x1Var2 = f1Var.p;
                q0 q0Var = f1Var.f21417h;
                f1.d(a1Var);
                a1Var.v();
                if (u0Var.c()) {
                    if (u0Var.d()) {
                        f1.b(q0Var);
                        q0Var.y.v(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        f1.c(x1Var2);
                        x1Var2.b0(ComposeSessionReplayConstants.CSS.AUTO, "_cmpx", bundle);
                    } else {
                        f1.b(q0Var);
                        androidx.compose.foundation.lazy.layout.r1 r1Var = q0Var.y;
                        String strU = r1Var.u();
                        if (TextUtils.isEmpty(strU)) {
                            h0 h0Var = f1Var.f21418i;
                            f1.d(h0Var);
                            h0Var.f21444h.b("Cache still valid but referrer not found");
                        } else {
                            long jF2 = ((q0Var.z.f() / 3600000) - 1) * 3600000;
                            Uri uri = Uri.parse(strU);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                            }
                            ((Bundle) pair.second).putLong("_cc", jF2);
                            Object obj = pair.first;
                            String str2 = obj == null ? Constants.APP_DIR : (String) obj;
                            f1.c(x1Var2);
                            x1Var2.b0(str2, com.google.firebase.messaging.Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, (Bundle) pair.second);
                        }
                        r1Var.v(null);
                    }
                    f1.b(q0Var);
                    q0Var.z.g(0L);
                    break;
                }
                break;
            default:
                this.b.V();
                break;
        }
    }

    public /* synthetic */ e1(int i2) {
        this.f21395a = i2;
    }
}
