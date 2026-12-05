package kotlinx.coroutines.scheduling;

import defpackage.w;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.p;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Executor, Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f88215h = AtomicLongFieldUpdater.newUpdater(c.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f88216i = AtomicLongFieldUpdater.newUpdater(c.class, "controlState$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f88217j = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f88218k = new com.google.android.play.core.appupdate.internal.l("NOT_IN_STACK", 2);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f88219a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f88220c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f88221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f88222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f88223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f88224g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public c(long j2, String str, int i2, int i3) {
        this.f88219a = i2;
        this.b = i3;
        this.f88220c = j2;
        this.f88221d = str;
        if (i2 < 1) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i3 < i2) {
            kotlinx.io.a.q(w.g(i3, i2, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i3 > 2097150) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i3, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j2 <= 0) {
            kotlinx.io.a.q(w.h(j2, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.f88222e = new f();
        this.f88223f = new f();
        this.f88224g = new p((i2 + 1) * 2);
        this.controlState$volatile = ((long) i2) << 42;
    }

    public static /* synthetic */ void e(c cVar, Runnable runnable, int i2) {
        cVar.d(runnable, false, (i2 & 4) == 0);
    }

    public final int a() {
        synchronized (this.f88224g) {
            try {
                if (f88217j.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f88216i;
                long j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 & 2097151);
                int i3 = i2 - ((int) ((j2 & 4398044413952L) >> 21));
                if (i3 < 0) {
                    i3 = 0;
                }
                if (i3 >= this.f88219a) {
                    return 0;
                }
                if (i2 >= this.b) {
                    return 0;
                }
                int i4 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i4 <= 0 || this.f88224g.b(i4) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                b bVar = new b(this, i4);
                this.f88224g.c(i4, bVar);
                if (i4 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i5 = i3 + 1;
                bVar.start();
                return i5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i2;
        h hVarA;
        if (f88217j.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
            if (bVar == null || bVar.f88214h != this) {
                bVar = null;
            }
            synchronized (this.f88224g) {
                i2 = (int) (f88216i.get(this) & 2097151);
            }
            if (1 <= i2) {
                int i3 = 1;
                while (true) {
                    Object objB = this.f88224g.b(i3);
                    objB.getClass();
                    b bVar2 = (b) objB;
                    if (bVar2 != bVar) {
                        while (bVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(bVar2);
                            bVar2.join(10000L);
                        }
                        l lVar = bVar2.f88208a;
                        f fVar = this.f88223f;
                        lVar.getClass();
                        h hVar = (h) l.b.getAndSet(lVar, null);
                        if (hVar != null) {
                            fVar.a(hVar);
                        }
                        while (true) {
                            h hVarB = lVar.b();
                            if (hVarB == null) {
                                break;
                            } else {
                                fVar.a(hVarB);
                            }
                        }
                    }
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            f fVar2 = this.f88223f;
            fVar2.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.j.f88119a;
            while (true) {
                kotlinx.coroutines.internal.l lVar2 = (kotlinx.coroutines.internal.l) atomicReferenceFieldUpdater.get(fVar2);
                if (lVar2.b()) {
                    break;
                } else {
                    in.swiggy.android.widget.deal.and.offer.compose.kit.b.f(atomicReferenceFieldUpdater, fVar2, lVar2, lVar2.c());
                }
            }
            f fVar3 = this.f88222e;
            fVar3.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = kotlinx.coroutines.internal.j.f88119a;
            while (true) {
                kotlinx.coroutines.internal.l lVar3 = (kotlinx.coroutines.internal.l) atomicReferenceFieldUpdater2.get(fVar3);
                if (lVar3.b()) {
                    break;
                } else {
                    in.swiggy.android.widget.deal.and.offer.compose.kit.b.f(atomicReferenceFieldUpdater2, fVar3, lVar3, lVar3.c());
                }
            }
            while (true) {
                if (bVar != null) {
                    hVarA = bVar.a(true);
                    if (hVarA == null) {
                        hVarA = (h) this.f88222e.c();
                        if (hVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    hVarA = (h) this.f88222e.c();
                    if (hVarA == null && (hVarA = (h) this.f88223f.c()) == null) {
                        break;
                    }
                }
                try {
                    hVarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (bVar != null) {
                bVar.h(CoroutineScheduler$WorkerState.TERMINATED);
            }
            f88215h.set(this, 0L);
            f88216i.set(this, 0L);
        }
    }

    public final void d(Runnable runnable, boolean z, boolean z2) {
        h iVar;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState;
        j.f88234f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof h) {
            iVar = (h) runnable;
            iVar.f88228a = jNanoTime;
            iVar.b = z;
        } else {
            iVar = new i(runnable, jNanoTime, z);
        }
        boolean z3 = iVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f88216i;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
        if (bVar == null || bVar.f88214h != this) {
            bVar = null;
        }
        if (bVar != null && (coroutineScheduler$WorkerState = bVar.f88209c) != CoroutineScheduler$WorkerState.TERMINATED && (iVar.b || coroutineScheduler$WorkerState != CoroutineScheduler$WorkerState.BLOCKING)) {
            bVar.f88213g = true;
            l lVar = bVar.f88208a;
            if (z2) {
                iVar = lVar.a(iVar);
            } else {
                lVar.getClass();
                h hVar = (h) l.b.getAndSet(lVar, iVar);
                iVar = hVar == null ? null : lVar.a(hVar);
            }
        }
        if (iVar != null) {
            if (!(iVar.b ? this.f88223f.a(iVar) : this.f88222e.a(iVar))) {
                throw new RejectedExecutionException(androidx.camera.camera2.internal.l.v(new StringBuilder(), this.f88221d, " was terminated"));
            }
        }
        if (z3) {
            if (r() || q(jAddAndGet)) {
                return;
            }
            r();
            return;
        }
        if (r() || q(atomicLongFieldUpdater.get(this))) {
            return;
        }
        r();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        e(this, runnable, 6);
    }

    public final void k(b bVar, int i2, int i3) {
        while (true) {
            long j2 = f88215h.get(this);
            int i4 = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (i4 == i2) {
                if (i3 == 0) {
                    Object objC = bVar.c();
                    while (true) {
                        if (objC == f88218k) {
                            i4 = -1;
                            break;
                        }
                        if (objC == null) {
                            i4 = 0;
                            break;
                        }
                        b bVar2 = (b) objC;
                        int iB = bVar2.b();
                        if (iB != 0) {
                            i4 = iB;
                            break;
                        }
                        objC = bVar2.c();
                    }
                } else {
                    i4 = i3;
                }
            }
            if (i4 >= 0) {
                c cVar = this;
                if (f88215h.compareAndSet(cVar, j2, ((long) i4) | j3)) {
                    return;
                } else {
                    this = cVar;
                }
            }
        }
    }

    public final boolean q(long j2) {
        int i2 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.f88219a;
        if (i2 < i3) {
            int iA = a();
            if (iA == 1 && i3 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        c cVar;
        com.google.android.play.core.appupdate.internal.l lVar;
        int iB;
        while (true) {
            long j2 = f88215h.get(this);
            b bVar = (b) this.f88224g.b((int) (2097151 & j2));
            if (bVar == null) {
                bVar = null;
                cVar = this;
            } else {
                long j3 = (2097152 + j2) & (-2097152);
                Object objC = bVar.c();
                while (true) {
                    lVar = f88218k;
                    if (objC == lVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    b bVar2 = (b) objC;
                    iB = bVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = bVar2.c();
                    j2 = j2;
                }
                if (iB >= 0) {
                    c cVar2 = this;
                    boolean zCompareAndSet = f88215h.compareAndSet(cVar2, j2, ((long) iB) | j3);
                    cVar = cVar2;
                    if (zCompareAndSet) {
                        bVar.g(lVar);
                    }
                    this = cVar;
                } else {
                    continue;
                }
            }
            if (bVar == null) {
                return false;
            }
            if (b.f88207i.compareAndSet(bVar, -1, 0)) {
                LockSupport.unpark(bVar);
                return true;
            }
            this = cVar;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        p pVar = this.f88224g;
        int iA = pVar.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < iA; i7++) {
            b bVar = (b) pVar.b(i7);
            if (bVar != null) {
                l lVar = bVar.f88208a;
                lVar.getClass();
                int i8 = l.b.get(lVar) != null ? (l.f88236c.get(lVar) - l.f88237d.get(lVar)) + 1 : l.f88236c.get(lVar) - l.f88237d.get(lVar);
                int i9 = a.f88206a[bVar.f88209c.ordinal()];
                if (i9 == 1) {
                    i4++;
                } else if (i9 == 2) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i8);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i9 == 3) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i8);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i9 == 4) {
                    i5++;
                    if (i8 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i8);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i9 != 5) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    i6++;
                }
            }
        }
        long j2 = f88216i.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f88221d);
        sb4.append('@');
        sb4.append(f0.a(this));
        sb4.append("[Pool Size {core = ");
        int i10 = this.f88219a;
        sb4.append(i10);
        sb4.append(", max = ");
        androidx.camera.camera2.internal.l.B(this.b, i2, "}, Worker States {CPU = ", ", blocking = ", sb4);
        androidx.camera.camera2.internal.l.B(i3, i4, ", parked = ", ", dormant = ", sb4);
        androidx.camera.camera2.internal.l.B(i5, i6, ", terminated = ", "}, running workers queues = ", sb4);
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f88222e.b());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f88223f.b());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j2));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j2) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i10 - ((int) ((j2 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
