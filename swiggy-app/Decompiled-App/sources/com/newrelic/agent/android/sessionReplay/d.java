package com.newrelic.agent.android.sessionReplay;

import androidx.camera.camera2.internal.l;
import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.commons.io.input.ReadAheadInputStream;
import org.apache.commons.io.input.Tailer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24927a;

    public /* synthetic */ d(int i2) {
        this.f24927a = i2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f24927a) {
            case 0:
                return SessionReplay.lambda$startSlidingWindowTimer$3(runnable);
            case 1:
                AtomicInteger atomicInteger = BoundedSchedulers.f85692a;
                Thread thread = new Thread(runnable, l.i(BoundedSchedulers.f85692a.incrementAndGet(), "SwiggySingle-"));
                thread.setDaemon(true);
                thread.setPriority(5);
                return thread;
            case 2:
                AtomicInteger atomicInteger2 = BoundedSchedulers.f85692a;
                Thread thread2 = new Thread(runnable, l.i(BoundedSchedulers.f85692a.incrementAndGet(), "SwiggyMedia-"));
                thread2.setDaemon(true);
                thread2.setPriority(5);
                return thread2;
            case 3:
                AtomicInteger atomicInteger3 = BoundedSchedulers.f85692a;
                Thread thread3 = new Thread(runnable, l.i(BoundedSchedulers.f85692a.incrementAndGet(), "SwiggyCPU-"));
                thread3.setDaemon(true);
                thread3.setPriority(6);
                return thread3;
            case 4:
                return ReadAheadInputStream.newDaemonThread(runnable);
            default:
                return Tailer.Builder.newDaemonThread(runnable);
        }
    }
}
