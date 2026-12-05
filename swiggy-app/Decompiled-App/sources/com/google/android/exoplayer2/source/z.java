package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.c2;

/* JADX INFO: loaded from: classes3.dex */
public final class z extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f18965e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f18966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f18967d;

    public z(c2 c2Var, Object obj, Object obj2) {
        super(c2Var);
        this.f18966c = obj;
        this.f18967d = obj2;
    }

    @Override // com.google.android.exoplayer2.source.s, com.google.android.exoplayer2.c2
    public final int b(Object obj) {
        Object obj2;
        if (f18965e == obj && (obj2 = this.f18967d) != null) {
            obj = obj2;
        }
        return this.b.b(obj);
    }

    @Override // com.google.android.exoplayer2.source.s, com.google.android.exoplayer2.c2
    public final a2 f(int i2, a2 a2Var, boolean z) {
        this.b.f(i2, a2Var, z);
        if (com.google.android.exoplayer2.util.x.a(a2Var.b, this.f18967d) && z) {
            a2Var.b = f18965e;
        }
        return a2Var;
    }

    @Override // com.google.android.exoplayer2.source.s, com.google.android.exoplayer2.c2
    public final Object l(int i2) {
        Object objL = this.b.l(i2);
        return com.google.android.exoplayer2.util.x.a(objL, this.f18967d) ? f18965e : objL;
    }

    @Override // com.google.android.exoplayer2.source.s, com.google.android.exoplayer2.c2
    public final b2 m(int i2, b2 b2Var, long j2) {
        this.b.m(i2, b2Var, j2);
        if (com.google.android.exoplayer2.util.x.a(b2Var.f17093a, this.f18966c)) {
            b2Var.f17093a = b2.r;
        }
        return b2Var;
    }
}
