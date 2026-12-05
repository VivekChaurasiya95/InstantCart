package rx.internal.util;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
public final class RxThreadFactory extends AtomicLong implements ThreadFactory {
    public static final androidx.camera.core.impl.utils.executor.e b = new androidx.camera.core.impl.utils.executor.e(3);
    private static final long serialVersionUID = -8841098858898482335L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f91051a;

    public RxThreadFactory(String str) {
        this.f91051a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f91051a + incrementAndGet());
        thread.setDaemon(true);
        return thread;
    }
}
