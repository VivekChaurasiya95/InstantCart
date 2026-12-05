package com.bumptech.glide.manager;

import androidx.compose.runtime.t0;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f15513a;
    public final /* synthetic */ androidx.work.impl.constraints.trackers.g b;

    public p(androidx.work.impl.constraints.trackers.g gVar, boolean z) {
        this.b = gVar;
        this.f15513a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.util.n.a();
        t0 t0Var = (t0) this.b.b;
        boolean z = t0Var.f6798a;
        boolean z2 = this.f15513a;
        t0Var.f6798a = z2;
        if (z != z2) {
            ((o) t0Var.b).a(z2);
        }
    }
}
