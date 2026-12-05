package io.reactivex.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public final class RxThreadFactory extends AtomicLong implements ThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86791a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86792c;

    public RxThreadFactory(String str, int i2, boolean z) {
        this.f86791a = str;
        this.b = i2;
        this.f86792c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f86791a + '-' + incrementAndGet();
        Thread aVar = this.f86792c ? new com.bumptech.glide.load.engine.executor.a(str, runnable) : new Thread(runnable, str);
        aVar.setPriority(this.b);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return androidx.camera.camera2.internal.l.v(new StringBuilder("RxThreadFactory["), this.f86791a, "]");
    }

    public RxThreadFactory(String str) {
        this(str, 5, false);
    }
}
