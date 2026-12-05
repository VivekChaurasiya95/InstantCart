package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class f2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21423a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x1 f21424c;

    public /* synthetic */ f2(x1 x1Var, long j2, int i2) {
        this.f21423a = i2;
        this.b = j2;
        this.f21424c = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f21423a;
        long j2 = this.b;
        x1 x1Var = this.f21424c;
        switch (i2) {
            case 0:
                x1Var.t().f21573m.g(j2);
                x1Var.zzj().n.c("Session timeout duration set", Long.valueOf(j2));
                break;
            default:
                x1Var.D(j2, true);
                ((f1) x1Var.b).m().F(new AtomicReference());
                break;
        }
    }
}
