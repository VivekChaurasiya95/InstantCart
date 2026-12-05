package com.google.android.exoplayer2.ui;

import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.x1;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19378a = 0;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19379c;

    public b(x1 x1Var, boolean z) {
        this.b = z;
        this.f19379c = x1Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        switch (this.f19378a) {
            case 0:
                this.b = false;
                int i2 = AspectRatioFrameLayout.f19325d;
                break;
            default:
                x1 x1Var = (x1) this.f19379c;
                boolean zE = ((f1) x1Var.b).e();
                f1 f1Var = (f1) x1Var.b;
                boolean z2 = f1Var.A != null && f1Var.A.booleanValue();
                f1 f1Var2 = (f1) x1Var.b;
                boolean z3 = this.b;
                f1Var2.A = Boolean.valueOf(z3);
                if (z2 == z3) {
                    com.google.android.gms.measurement.internal.h0 h0Var = ((f1) x1Var.b).f21418i;
                    f1.d(h0Var);
                    h0Var.o.c("Default data collection state already set to", Boolean.valueOf(z3));
                }
                if (((f1) x1Var.b).e() != zE) {
                    boolean zE2 = ((f1) x1Var.b).e();
                    f1 f1Var3 = (f1) x1Var.b;
                    if (f1Var3.A != null && f1Var3.A.booleanValue()) {
                        z = true;
                    }
                    if (zE2 != z) {
                        com.google.android.gms.measurement.internal.h0 h0Var2 = ((f1) x1Var.b).f21418i;
                        f1.d(h0Var2);
                        h0Var2.f21448l.a(Boolean.valueOf(z3), "Default data collection is different than actual status", Boolean.valueOf(zE));
                    }
                } else {
                    com.google.android.gms.measurement.internal.h0 h0Var3 = ((f1) x1Var.b).f21418i;
                    f1.d(h0Var3);
                    h0Var3.f21448l.a(Boolean.valueOf(z3), "Default data collection is different than actual status", Boolean.valueOf(zE));
                }
                x1Var.Y();
                break;
        }
    }

    public b(AspectRatioFrameLayout aspectRatioFrameLayout) {
        this.f19379c = aspectRatioFrameLayout;
    }
}
