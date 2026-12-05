package com.google.android.exoplayer2.upstream;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f19635a;

    public final void a(int i2) {
        q qVar = this.f19635a;
        synchronized (qVar) {
            int i3 = qVar.f19653i;
            if (i3 == 0 || qVar.f19649e) {
                if (i3 == i2) {
                    return;
                }
                qVar.f19653i = i2;
                if (i2 != 1 && i2 != 0 && i2 != 8) {
                    qVar.f19656l = qVar.a(i2);
                    qVar.f19648d.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    qVar.b(qVar.f19650f > 0 ? (int) (jElapsedRealtime - qVar.f19651g) : 0, qVar.f19652h, qVar.f19656l);
                    qVar.f19651g = jElapsedRealtime;
                    qVar.f19652h = 0L;
                    qVar.f19655k = 0L;
                    qVar.f19654j = 0L;
                    n0 n0Var = qVar.f19647c;
                    n0Var.b.clear();
                    n0Var.f19631d = -1;
                    n0Var.f19632e = 0;
                    n0Var.f19633f = 0;
                }
            }
        }
    }
}
