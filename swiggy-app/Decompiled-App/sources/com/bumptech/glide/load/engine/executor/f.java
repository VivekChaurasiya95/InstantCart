package com.bumptech.glide.load.engine.executor;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15229a;

    @Override // java.util.concurrent.ThreadFactory
    public final synchronized Thread newThread(Runnable runnable) {
        a aVar;
        runnable.getClass();
        aVar = new a(runnable, this, "swiggy-network-thread-" + this.f15229a);
        this.f15229a = this.f15229a + 1;
        return aVar;
    }
}
