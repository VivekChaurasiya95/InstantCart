package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21650a;
    public f1 b;

    public u0(u3 u3Var) {
        this.f21650a = 0;
        this.b = u3Var.f21669l;
    }

    public void a(String str, Bundle bundle) {
        String string;
        f1 f1Var = this.b;
        q0 q0Var = f1Var.f21417h;
        a1 a1Var = f1Var.f21419j;
        f1.d(a1Var);
        a1Var.v();
        if (f1Var.e()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (str.isEmpty()) {
                str = ComposeSessionReplayConstants.CSS.AUTO;
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        f1.b(q0Var);
        q0Var.y.v(string);
        f1.b(q0Var);
        com.google.android.exoplayer2.util.s sVar = q0Var.z;
        f1Var.n.getClass();
        sVar.g(System.currentTimeMillis());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean b() {
        boolean z = false;
        switch (this.f21650a) {
            case 0:
                f1 f1Var = this.b;
                try {
                    androidx.compose.ui.autofill.t tVarA = com.google.android.gms.common.wrappers.c.a(f1Var.f21411a);
                    if (tVarA == null) {
                        h0 h0Var = f1Var.f21418i;
                        f1.d(h0Var);
                        h0Var.o.b("Failed to get PackageManager for Install Referrer Play Store compatibility check");
                        f1Var = f1Var;
                    } else {
                        int i2 = tVarA.c(128, "com.android.vending").versionCode;
                        f1Var = i2;
                        if (i2 >= 80837300) {
                            z = true;
                            f1Var = i2;
                        }
                    }
                    break;
                } catch (Exception e2) {
                    h0 h0Var2 = f1Var.f21418i;
                    f1.d(h0Var2);
                    h0Var2.o.c("Failed to retrieve Play Store version for Install Referrer", e2);
                }
                return z;
            default:
                f1 f1Var2 = this.b;
                if (!TextUtils.isEmpty(f1Var2.b)) {
                    return false;
                }
                h0 h0Var3 = f1Var2.f21418i;
                f1.d(h0Var3);
                return h0Var3.D(3);
        }
    }

    public boolean c() {
        q0 q0Var = this.b.f21417h;
        f1.b(q0Var);
        return q0Var.z.f() > 0;
    }

    public boolean d() {
        f1 f1Var = this.b;
        if (!c()) {
            return false;
        }
        f1Var.n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        q0 q0Var = f1Var.f21417h;
        f1.b(q0Var);
        return jCurrentTimeMillis - q0Var.z.f() > f1Var.f21416g.D(null, t.V);
    }

    public /* synthetic */ u0(f1 f1Var, int i2) {
        this.f21650a = i2;
        this.b = f1Var;
    }
}
