package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.e2;
import com.google.android.exoplayer2.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19314a;
    public final u1[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p[] f19315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e2 f19316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f19317e;

    public x(u1[] u1VarArr, p[] pVarArr, e2 e2Var, r rVar) {
        this.b = u1VarArr;
        this.f19315c = (p[]) pVarArr.clone();
        this.f19316d = e2Var;
        this.f19317e = rVar;
        this.f19314a = u1VarArr.length;
    }

    public final boolean a(x xVar, int i2) {
        return xVar != null && com.google.android.exoplayer2.util.x.a(this.b[i2], xVar.b[i2]) && com.google.android.exoplayer2.util.x.a(this.f19315c[i2], xVar.f19315c[i2]);
    }

    public final boolean b(int i2) {
        return this.b[i2] != null;
    }
}
