package com.bumptech.glide.load.engine.executor;

import androidx.emoji.text.h;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f15223a;
    public final String b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicInteger f15226e = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f15224c = d.f15227a;

    public c(b bVar, String str, boolean z) {
        this.f15223a = bVar;
        this.b = str;
        this.f15225d = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        h hVar = new h(3, this, runnable);
        this.f15223a.getClass();
        a aVar = new a(hVar);
        aVar.setName("glide-" + this.b + "-thread-" + this.f15226e.getAndIncrement());
        return aVar;
    }
}
