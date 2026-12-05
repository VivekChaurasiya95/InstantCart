package rx.internal.operators;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rx.exceptions.MissingBackpressureException;
import rx.internal.util.BackpressureDrainManager;
import rx.j;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f91001g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final rx.a f91005k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentLinkedQueue f90999e = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f91002h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f91004j = a.f90984a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicLong f91000f = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BackpressureDrainManager f91003i = new BackpressureDrainManager(this);

    public e(j jVar, rx.a aVar) {
        this.f91001g = jVar;
        this.f91005k = aVar;
    }

    @Override // rx.j
    public final void c() {
        e(Long.MAX_VALUE);
    }

    @Override // rx.e
    public final void d() throws Throwable {
        if (this.f91002h.get()) {
            return;
        }
        BackpressureDrainManager backpressureDrainManager = this.f91003i;
        backpressureDrainManager.b = true;
        backpressureDrainManager.a();
    }

    public final boolean g(Object obj) {
        this.f91004j.getClass();
        Object obj2 = a.b;
        j jVar = this.f91001g;
        if (obj == obj2) {
            jVar.d();
            return true;
        }
        if (obj == a.f90985c) {
            jVar.onNext(null);
            return false;
        }
        if (obj.getClass() != NotificationLite$OnErrorSentinel.class) {
            jVar.onNext(obj);
            return false;
        }
        defpackage.e.c();
        return false;
    }

    @Override // rx.e
    public final void onError(Throwable th) throws Throwable {
        if (this.f91002h.get()) {
            return;
        }
        BackpressureDrainManager backpressureDrainManager = this.f91003i;
        if (backpressureDrainManager.b) {
            return;
        }
        backpressureDrainManager.f91049c = th;
        backpressureDrainManager.b = true;
        backpressureDrainManager.a();
    }

    @Override // rx.e
    public final void onNext(Object obj) throws Throwable {
        long j2;
        AtomicLong atomicLong = this.f91000f;
        if (atomicLong != null) {
            do {
                j2 = atomicLong.get();
                if (j2 <= 0) {
                    try {
                        this.f91005k.getClass();
                        throw new MissingBackpressureException("Overflowed buffer");
                    } catch (MissingBackpressureException e2) {
                        if (this.f91002h.compareAndSet(false, true)) {
                            b();
                            this.f91001g.onError(e2);
                            return;
                        }
                        return;
                    }
                }
            } while (!atomicLong.compareAndSet(j2, j2 - 1));
        }
        this.f91004j.getClass();
        if (obj == null) {
            obj = a.f90985c;
        }
        this.f90999e.offer(obj);
        this.f91003i.a();
    }
}
