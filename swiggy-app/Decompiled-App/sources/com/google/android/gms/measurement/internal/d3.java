package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* JADX INFO: loaded from: classes4.dex */
public final class d3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21386a;
    public final /* synthetic */ c3 b;

    public /* synthetic */ d3(c3 c3Var, int i2) {
        this.f21386a = i2;
        this.b = c3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f21386a;
        c3 c3Var = this.b;
        switch (i2) {
            case 0:
                u2 u2Var = c3Var.f21365c;
                ComponentName componentName = new ComponentName(((f1) u2Var.b).f21411a, "com.google.android.gms.measurement.AppMeasurementService");
                u2Var.v();
                if (u2Var.f21653e != null) {
                    u2Var.f21653e = null;
                    u2Var.zzj().o.c("Disconnected from device MeasurementService", componentName);
                    u2Var.v();
                    u2Var.H();
                }
                break;
            default:
                u2 u2Var2 = c3Var.f21365c;
                u2Var2.f21653e = null;
                u2Var2.M();
                break;
        }
    }
}
