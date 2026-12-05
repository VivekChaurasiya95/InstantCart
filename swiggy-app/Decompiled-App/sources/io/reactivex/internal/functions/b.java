package io.reactivex.internal.functions;

import io.reactivex.internal.schedulers.p;
import java.util.ArrayList;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86439a;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f86439a) {
            case 0:
                break;
            default:
                for (ScheduledThreadPoolExecutor scheduledThreadPoolExecutor : new ArrayList(p.f86837d.keySet())) {
                    if (scheduledThreadPoolExecutor.isShutdown()) {
                        p.f86837d.remove(scheduledThreadPoolExecutor);
                    } else {
                        scheduledThreadPoolExecutor.purge();
                    }
                }
                break;
        }
    }

    public String toString() {
        switch (this.f86439a) {
            case 0:
                return "EmptyRunnable";
            default:
                return super.toString();
        }
    }

    private final void a() {
    }
}
