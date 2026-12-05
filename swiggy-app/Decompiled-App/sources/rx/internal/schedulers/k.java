package rx.internal.schedulers;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements rx.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Future f91047a;
    public final /* synthetic */ ScheduledAction b;

    public k(ScheduledAction scheduledAction, Future future) {
        this.b = scheduledAction;
        this.f91047a = future;
    }

    @Override // rx.k
    public final boolean a() {
        return this.f91047a.isCancelled();
    }

    @Override // rx.k
    public final void b() {
        Thread thread = this.b.get();
        Thread threadCurrentThread = Thread.currentThread();
        Future future = this.f91047a;
        if (thread != threadCurrentThread) {
            future.cancel(true);
        } else {
            future.cancel(false);
        }
    }
}
