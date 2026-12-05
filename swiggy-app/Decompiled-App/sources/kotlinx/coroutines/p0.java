package kotlinx.coroutines;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes8.dex */
public final class p0 implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f88179a;

    public p0(ScheduledFuture scheduledFuture) {
        this.f88179a = scheduledFuture;
    }

    @Override // kotlinx.coroutines.q0
    public final void dispose() {
        this.f88179a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f88179a + ']';
    }
}
