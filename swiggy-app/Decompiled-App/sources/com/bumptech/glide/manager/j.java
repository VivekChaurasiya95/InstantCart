package com.bumptech.glide.manager;

import androidx.lifecycle.Lifecycle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lifecycle f15500a;
    public final /* synthetic */ androidx.work.impl.model.m b;

    public j(androidx.work.impl.model.m mVar, Lifecycle lifecycle) {
        this.b = mVar;
        this.f15500a = lifecycle;
    }

    @Override // com.bumptech.glide.manager.i
    public final void b() {
    }

    @Override // com.bumptech.glide.manager.i
    public final void onDestroy() {
        ((HashMap) this.b.f12634a).remove(this.f15500a);
    }

    @Override // com.bumptech.glide.manager.i
    public final void onStart() {
    }
}
