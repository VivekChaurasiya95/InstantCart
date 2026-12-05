package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.util.j;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f15189d;

    @Override // com.bumptech.glide.util.j
    public final int b(Object obj) {
        c0 c0Var = (c0) obj;
        if (c0Var == null) {
            return 1;
        }
        return c0Var.a();
    }

    @Override // com.bumptech.glide.util.j
    public final void c(Object obj, Object obj2) {
        c0 c0Var = (c0) obj2;
        q qVar = this.f15189d;
        if (qVar == null || c0Var == null) {
            return;
        }
        qVar.f15283e.k(c0Var, true);
    }
}
