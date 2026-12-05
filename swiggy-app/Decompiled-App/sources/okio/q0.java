package okio;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 extends s0 {
    @Override // okio.s0
    public final s0 deadlineNanoTime(long j2) {
        return this;
    }

    @Override // okio.s0
    public final void throwIfReached() {
    }

    @Override // okio.s0
    public final s0 timeout(long j2, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this;
    }
}
