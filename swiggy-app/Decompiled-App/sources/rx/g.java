package rx;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements rx.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f90977a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f90978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rx.subscriptions.b f90979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rx.internal.operators.c f90980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f90981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f90982g;

    public g(h hVar, long j2, long j3, rx.subscriptions.b bVar, rx.internal.operators.c cVar, long j4) {
        this.f90982g = hVar;
        this.f90979d = bVar;
        this.f90980e = cVar;
        this.f90981f = j4;
        this.b = j2;
        this.f90978c = j3;
    }

    @Override // rx.functions.a
    public final void call() {
        long j2;
        rx.subscriptions.b bVar = this.f90979d;
        if (bVar.a()) {
            return;
        }
        this.f90980e.call();
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        long j3 = i.f90983a;
        long j4 = nanos + j3;
        long j5 = this.b;
        long j6 = this.f90981f;
        if (j4 < j5 || nanos >= j5 + j6 + j3) {
            j2 = nanos + j6;
            long j7 = this.f90977a + 1;
            this.f90977a = j7;
            this.f90978c = j2 - (j6 * j7);
        } else {
            long j8 = this.f90978c;
            long j9 = this.f90977a + 1;
            this.f90977a = j9;
            j2 = (j9 * j6) + j8;
        }
        this.b = nanos;
        bVar.c(this.f90982g.d(this, j2 - nanos, TimeUnit.NANOSECONDS));
    }
}
