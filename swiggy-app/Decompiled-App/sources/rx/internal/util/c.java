package rx.internal.util;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {
    public static void a() {
        try {
            rx.plugins.c.f91072d.a().getClass();
        } catch (Throwable th) {
            System.err.println("RxJavaErrorHandler threw an Exception. It shouldn't. => " + th.getMessage());
            th.printStackTrace();
        }
    }

    public static final int b(AtomicInteger atomicInteger, int i2) {
        int i3;
        int i4;
        atomicInteger.getClass();
        do {
            i3 = atomicInteger.get();
            if ((i3 & i2) != 0) {
                return 0;
            }
            i4 = i3 | i2;
        } while (!atomicInteger.compareAndSet(i3, i4));
        return i4;
    }
}
