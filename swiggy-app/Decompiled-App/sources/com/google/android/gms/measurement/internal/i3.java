package com.google.android.gms.measurement.internal;

import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.zzdh;

/* JADX INFO: loaded from: classes4.dex */
public final class i3 extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public zzdh f21472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f21474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.animation.core.d2 f21475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.web.intentChooser.b f21476h;

    public i3(f1 f1Var) {
        super(f1Var);
        this.f21473e = true;
        this.f21474f = new g(this, 6);
        androidx.compose.animation.core.d2 d2Var = new androidx.compose.animation.core.d2();
        d2Var.f2507d = this;
        f1 f1Var2 = (f1) this.b;
        d2Var.f2506c = new k3(d2Var, f1Var2, 0);
        f1Var2.n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        d2Var.f2505a = jElapsedRealtime;
        d2Var.b = jElapsedRealtime;
        this.f21475g = d2Var;
        this.f21476h = new in.swiggy.android.web.intentChooser.b(this);
    }

    @Override // com.google.android.gms.measurement.internal.y
    public final boolean B() {
        return false;
    }

    public final void C() {
        v();
        if (this.f21472d == null) {
            this.f21472d = new zzdh(Looper.getMainLooper());
        }
    }
}
