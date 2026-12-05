package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class l2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21519a = 1;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f21523f;

    public l2(x1 x1Var, q1 q1Var, long j2, boolean z, q1 q1Var2) {
        this.f21521d = q1Var;
        this.b = j2;
        this.f21520c = z;
        this.f21522e = q1Var2;
        this.f21523f = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f21519a;
        Object obj = this.f21522e;
        Object obj2 = this.f21521d;
        y yVar = this.f21523f;
        switch (i2) {
            case 0:
                x1 x1Var = (x1) yVar;
                q1 q1Var = (q1) obj2;
                x1Var.G(q1Var);
                x1.I(x1Var, q1Var, this.b, false, this.f21520c);
                x1.J(x1Var, q1Var, (q1) obj);
                break;
            default:
                ((q2) yVar).G((r2) obj2, (r2) obj, this.b, this.f21520c, null);
                break;
        }
    }

    public l2(q2 q2Var, r2 r2Var, r2 r2Var2, long j2, boolean z) {
        this.f21521d = r2Var;
        this.f21522e = r2Var2;
        this.b = j2;
        this.f21520c = z;
        this.f21523f = q2Var;
    }
}
