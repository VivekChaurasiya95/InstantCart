package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes3.dex */
public final class t1 implements androidx.camera.core.i1 {
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.i1 f1538c;

    public t1(long j2, androidx.camera.core.i1 i1Var) {
        in.swiggy.android.feature.logout.a.j(j2 >= 0, "Timeout must be non-negative.");
        this.b = j2;
        this.f1538c = i1Var;
    }

    @Override // androidx.camera.core.i1
    public final long a() {
        return this.b;
    }

    @Override // androidx.camera.core.i1
    public final androidx.camera.core.h1 b(w wVar) {
        androidx.camera.core.h1 h1VarB = this.f1538c.b(wVar);
        long j2 = this.b;
        return (j2 <= 0 || wVar.b < j2 - h1VarB.f1334a) ? h1VarB : androidx.camera.core.h1.f1331d;
    }
}
