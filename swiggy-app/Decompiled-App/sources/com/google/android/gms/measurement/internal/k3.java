package com.google.android.gms.measurement.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public final class k3 extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f21511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21512f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k3(Object obj, p1 p1Var, int i2) {
        super(p1Var);
        this.f21511e = i2;
        this.f21512f = obj;
    }

    @Override // com.google.android.gms.measurement.internal.m
    public final void c() throws Throwable {
        int i2 = this.f21511e;
        Object obj = this.f21512f;
        switch (i2) {
            case 0:
                androidx.compose.animation.core.d2 d2Var = (androidx.compose.animation.core.d2) obj;
                i3 i3Var = (i3) d2Var.f2507d;
                i3Var.v();
                f1 f1Var = (f1) i3Var.b;
                f1Var.n.getClass();
                d2Var.n(SystemClock.elapsedRealtime(), false, false);
                b bVarH = f1Var.h();
                f1Var.n.getClass();
                bVarH.z(SystemClock.elapsedRealtime());
                break;
            default:
                m3 m3Var = (m3) obj;
                m3Var.C();
                m3Var.zzj().o.b("Starting upload from DelayedRunnable");
                m3Var.f21537c.Z();
                break;
        }
    }
}
