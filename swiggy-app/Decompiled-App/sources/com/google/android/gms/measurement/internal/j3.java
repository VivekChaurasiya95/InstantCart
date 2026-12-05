package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class j3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21492a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.web.intentChooser.b f21493c;

    public j3(in.swiggy.android.web.intentChooser.b bVar, long j2, long j3) {
        this.f21493c = bVar;
        this.f21492a = j2;
        this.b = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1 a1VarZzl = ((i3) this.f21493c.f68557c).zzl();
        r0 r0Var = new r0(1);
        r0Var.b = this;
        a1VarZzl.E(r0Var);
    }
}
