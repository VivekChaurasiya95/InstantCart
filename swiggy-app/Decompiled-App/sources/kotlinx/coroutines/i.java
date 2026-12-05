package kotlinx.coroutines;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f88097a;

    public i(ScheduledFuture scheduledFuture) {
        this.f88097a = scheduledFuture;
    }

    @Override // kotlinx.coroutines.k
    public final void b(Throwable th) {
        this.f88097a.cancel(false);
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.f88097a + ']';
    }
}
