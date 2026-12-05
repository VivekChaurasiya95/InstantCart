package com.bumptech.glide.load.engine.executor;

import android.os.Process;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15222a = 0;

    public /* synthetic */ a(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        switch (this.f15222a) {
            case 0:
                Process.setThreadPriority(9);
                super.run();
                return;
            case 1:
                Process.setThreadPriority(9);
                try {
                    super.run();
                    return;
                } catch (Throwable th) {
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        LogInstrumentation.e("GlideExecutor", "Request threw uncaught throwable", th);
                        return;
                    }
                    return;
                }
            case 2:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
            case 3:
            default:
                super.run();
                return;
            case 4:
                break;
        }
        while (true) {
            try {
                okio.c.Companion.getClass();
                ReentrantLock reentrantLock = okio.c.lock;
                reentrantLock.lock();
                try {
                    okio.c.Companion.getClass();
                    okio.c cVarB = okio.b.b();
                    okio.c.Companion.getClass();
                    if (cVarB == okio.c.idleSentinel) {
                        okio.c.Companion.getClass();
                        okio.c.idleSentinel = null;
                        reentrantLock.unlock();
                        return;
                    } else {
                        reentrantLock.unlock();
                        if (cVarB != null) {
                            cVarB.timedOut();
                        }
                    }
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            } catch (InterruptedException unused2) {
                continue;
            }
        }
    }

    public /* synthetic */ a(String str) {
        super(str);
    }

    public /* synthetic */ a(String str, Runnable runnable) {
        super(runnable, str);
    }

    public /* synthetic */ a(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }

    public a(Runnable runnable, f fVar, String str) {
        super(runnable, str);
    }
}
