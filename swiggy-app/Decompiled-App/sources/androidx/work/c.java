package androidx.work;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f12363a = new AtomicInteger(0);
    public final /* synthetic */ boolean b;

    public c(boolean z) {
        this.b = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        runnable.getClass();
        StringBuilder sbY = androidx.camera.camera2.internal.l.y(this.b ? "WM.task-" : "androidx.work-");
        sbY.append(this.f12363a.incrementAndGet());
        return new Thread(runnable, sbY.toString());
    }
}
