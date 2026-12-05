package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.o0;
import com.google.common.collect.h0;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19255a;
    public final boolean b;

    public f(o0 o0Var, int i2) {
        this.f19255a = (o0Var.f18081d & 1) != 0;
        this.b = n.b(i2, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        f fVar = (f) obj;
        return h0.f23044a.c(this.b, fVar.b).c(this.f19255a, fVar.f19255a).e();
    }
}
