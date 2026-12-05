package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(b.class, "a");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f87603a;

    public final String toString() {
        return String.valueOf(this.f87603a);
    }
}
