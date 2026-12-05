package com.bumptech.glide.load.engine;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15147a;

    public /* synthetic */ b(int i2) {
        this.f15147a = i2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f15147a) {
            case 0:
                return new Thread(new a(runnable, 0), "glide-active-resources");
            default:
                return new Thread(runnable, "SplitCompatBackgroundThread");
        }
    }
}
