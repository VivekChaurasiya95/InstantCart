package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzpd;

/* JADX INFO: loaded from: classes4.dex */
public final class j2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1 f21487a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f21488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f21489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1 f21490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x1 f21491f;

    public j2(x1 x1Var, q1 q1Var, long j2, long j3, boolean z, q1 q1Var2) {
        this.f21487a = q1Var;
        this.b = j2;
        this.f21488c = j3;
        this.f21489d = z;
        this.f21490e = q1Var2;
        this.f21491f = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x1 x1Var = this.f21491f;
        q1 q1Var = this.f21487a;
        x1Var.G(q1Var);
        if (!zzpd.zza() || !((f1) x1Var.b).f21416g.I(null, t.a1)) {
            x1Var.D(this.b, false);
        }
        x1.I(x1Var, q1Var, this.f21488c, true, this.f21489d);
        x1.J(x1Var, q1Var, this.f21490e);
    }
}
