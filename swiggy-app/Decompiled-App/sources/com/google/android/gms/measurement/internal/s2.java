package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class s2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21617a;
    public final /* synthetic */ q2 b;

    public /* synthetic */ s2(q2 q2Var, int i2) {
        this.f21617a = i2;
        this.b = q2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f21617a;
        q2 q2Var = this.b;
        switch (i2) {
            case 0:
                q2Var.f21578f = q2Var.f21583k;
                break;
            default:
                q2Var.f21583k = null;
                break;
        }
    }
}
