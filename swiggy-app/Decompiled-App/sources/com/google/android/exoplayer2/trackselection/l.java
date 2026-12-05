package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.l1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19265a;
    public final l1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0 f19267d;

    public l(int i2, l1 l1Var, int i3) {
        this.f19265a = i2;
        this.b = l1Var;
        this.f19266c = i3;
        this.f19267d = l1Var.f18630c[i3];
    }

    public abstract int a();

    public abstract boolean b(l lVar);
}
