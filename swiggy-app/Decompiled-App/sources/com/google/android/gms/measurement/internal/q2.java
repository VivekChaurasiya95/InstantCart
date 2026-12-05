package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.airborne.ota.Constants;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class q2 extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile r2 f21576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile r2 f21577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r2 f21578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f21579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Activity f21580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f21581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile r2 f21582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r2 f21583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f21584l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f21585m;

    public q2(f1 f1Var) {
        super(f1Var);
        this.f21585m = new Object();
        this.f21579g = new ConcurrentHashMap();
    }

    @Override // com.google.android.gms.measurement.internal.y
    public final boolean B() {
        return false;
    }

    public final r2 C(boolean z) {
        z();
        v();
        r2 r2Var = this.f21578f;
        return (z && r2Var == null) ? this.f21583k : r2Var;
    }

    public final String D(Class cls) {
        f1 f1Var = (f1) this.b;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        String str = strArrSplit.length > 0 ? strArrSplit[strArrSplit.length - 1] : "";
        return str.length() > f1Var.f21416g.x(null, false) ? str.substring(0, f1Var.f21416g.x(null, false)) : str;
    }

    public final void E(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!((f1) this.b).f21416g.L() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f21579g.put(activity, new r2(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void F(Activity activity, r2 r2Var, boolean z) {
        r2 r2Var2;
        r2 r2Var3 = this.f21576d == null ? this.f21577e : this.f21576d;
        if (r2Var.b == null) {
            r2Var2 = new r2(r2Var.f21603a, activity != null ? D(activity.getClass()) : null, r2Var.f21604c, r2Var.f21606e, r2Var.f21607f);
        } else {
            r2Var2 = r2Var;
        }
        this.f21577e = this.f21576d;
        this.f21576d = r2Var2;
        ((f1) this.b).n.getClass();
        zzl().E(new l2(this, r2Var2, r2Var3, SystemClock.elapsedRealtime(), z));
    }

    public final void G(r2 r2Var, r2 r2Var2, long j2, boolean z, Bundle bundle) {
        long j3;
        boolean z2 = r2Var.f21606e;
        f1 f1Var = (f1) this.b;
        v();
        boolean z3 = (r2Var2 != null && r2Var2.f21604c == r2Var.f21604c && Objects.equals(r2Var2.b, r2Var.b) && Objects.equals(r2Var2.f21603a, r2Var.f21603a)) ? false : true;
        boolean z4 = z && this.f21578f != null;
        if (z3) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            a4.W(r2Var, bundle2, true);
            if (r2Var2 != null) {
                String str = r2Var2.f21603a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = r2Var2.b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", r2Var2.f21604c);
            }
            if (z4) {
                androidx.compose.animation.core.d2 d2Var = y().f21475g;
                j3 = 0;
                long j4 = j2 - d2Var.b;
                d2Var.b = j2;
                if (j4 > 0) {
                    u().M(bundle2, j4);
                }
            } else {
                j3 = 0;
            }
            if (!f1Var.f21416g.L()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = z2 ? Constants.APP_DIR : ComposeSessionReplayConstants.CSS.AUTO;
            f1Var.n.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z2) {
                long j5 = r2Var.f21607f;
                if (j5 != j3) {
                    jCurrentTimeMillis = j5;
                }
            }
            w().N(str3, "_vs", bundle2, jCurrentTimeMillis);
        }
        if (z4) {
            H(this.f21578f, true, j2);
        }
        this.f21578f = r2Var;
        if (z2) {
            this.f21583k = r2Var;
        }
        u2 u2VarM = f1Var.m();
        u2VarM.v();
        u2VarM.z();
        u2VarM.E(new androidx.camera.core.impl.utils.futures.j(u2VarM, r2Var, false, 15));
    }

    public final void H(r2 r2Var, boolean z, long j2) {
        f1 f1Var = (f1) this.b;
        b bVarH = f1Var.h();
        f1Var.n.getClass();
        bVarH.z(SystemClock.elapsedRealtime());
        if (!y().f21475g.n(j2, r2Var != null && r2Var.f21605d, z) || r2Var == null) {
            return;
        }
        r2Var.f21605d = false;
    }

    public final r2 I(Activity activity) {
        com.google.android.gms.common.internal.c0.i(activity);
        r2 r2Var = (r2) this.f21579g.get(activity);
        if (r2Var == null) {
            r2 r2Var2 = new r2(null, D(activity.getClass()), u().G0());
            this.f21579g.put(activity, r2Var2);
            r2Var = r2Var2;
        }
        return this.f21582j != null ? this.f21582j : r2Var;
    }
}
