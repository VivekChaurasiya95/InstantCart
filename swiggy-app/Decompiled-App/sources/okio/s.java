package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s0 f88898a;

    public s(s0 s0Var) {
        s0Var.getClass();
        this.f88898a = s0Var;
    }

    @Override // okio.s0
    public final s0 clearDeadline() {
        return this.f88898a.clearDeadline();
    }

    @Override // okio.s0
    public final s0 clearTimeout() {
        return this.f88898a.clearTimeout();
    }

    @Override // okio.s0
    public final long deadlineNanoTime() {
        return this.f88898a.deadlineNanoTime();
    }

    @Override // okio.s0
    public final boolean hasDeadline() {
        return this.f88898a.hasDeadline();
    }

    @Override // okio.s0
    public final void throwIfReached() throws IOException {
        this.f88898a.throwIfReached();
    }

    @Override // okio.s0
    public final s0 timeout(long j2, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f88898a.timeout(j2, timeUnit);
    }

    @Override // okio.s0
    public final long timeoutNanos() {
        return this.f88898a.timeoutNanos();
    }

    @Override // okio.s0
    public final s0 deadlineNanoTime(long j2) {
        return this.f88898a.deadlineNanoTime(j2);
    }
}
