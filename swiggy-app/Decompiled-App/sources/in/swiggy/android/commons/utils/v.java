package in.swiggy.android.commons.utils;

import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32025a;

    public /* synthetic */ v(int i2) {
        this.f32025a = i2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f32025a) {
            case 0:
                Thread thread = new Thread(runnable, "swiggy-crashlytics-logger");
                thread.setDaemon(true);
                thread.setPriority(1);
                return thread;
            default:
                AtomicInteger atomicInteger = BoundedSchedulers.f85692a;
                Thread thread2 = new Thread(runnable, androidx.camera.camera2.internal.l.i(BoundedSchedulers.f85692a.incrementAndGet(), "SwiggyIO-"));
                thread2.setDaemon(true);
                thread2.setPriority(5);
                return thread2;
        }
    }
}
