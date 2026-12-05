package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(a.class, "a");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f87602a;

    public final String toString() {
        return String.valueOf(this.f87602a);
    }
}
