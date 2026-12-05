package org.mobilenativefoundation.store.cache5;

import in.swiggy.android.nux.databinding.a0;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f90402a;
    public final a0 b;

    public n(int i2) {
        this.f90402a = i2;
        this.b = new a0(i2);
    }

    public final m a(int i2) {
        return (m) ((kotlinx.atomicfu.c[]) this.b.b)[i2].f87604a;
    }

    public final void b(int i2, m mVar) {
        ((kotlinx.atomicfu.c[]) this.b.b)[i2].f87604a = mVar;
    }
}
