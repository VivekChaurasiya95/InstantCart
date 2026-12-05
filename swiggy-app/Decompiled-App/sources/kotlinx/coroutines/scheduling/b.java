package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends Thread {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f88207i = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f88208a;
    public final Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CoroutineScheduler$WorkerState f88209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f88210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f88211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f88212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f88213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f88214h;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public b(c cVar, int i2) {
        this.f88214h = cVar;
        setDaemon(true);
        setContextClassLoader(c.class.getClassLoader());
        this.f88208a = new l();
        this.b = new Ref$ObjectRef();
        this.f88209c = CoroutineScheduler$WorkerState.DORMANT;
        this.nextParkedWorker = c.f88218k;
        int iNanoTime = (int) System.nanoTime();
        this.f88212f = iNanoTime == 0 ? 42 : iNanoTime;
        f(i2);
    }

    public final h a(boolean z) {
        h hVarE;
        h hVarE2;
        long j2;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.f88209c;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        c cVar = this.f88214h;
        h hVar = null;
        l lVar = this.f88208a;
        if (coroutineScheduler$WorkerState != coroutineScheduler$WorkerState2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f88216i;
            do {
                j2 = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                    lVar.getClass();
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(lVar);
                        if (hVar2 == null || !hVar2.b) {
                            int i2 = l.f88237d.get(lVar);
                            int i3 = l.f88236c.get(lVar);
                            while (i2 != i3 && l.f88238e.get(lVar) != 0) {
                                i3--;
                                h hVarC = lVar.c(i3, true);
                                if (hVarC != null) {
                                    hVar = hVarC;
                                    break;
                                }
                            }
                            break;
                        }
                        if (in.swiggy.android.widget.deal.and.offer.compose.kit.b.j(atomicReferenceFieldUpdater, lVar, hVar2)) {
                            hVar = hVar2;
                            break;
                        }
                    }
                    if (hVar != null) {
                        return hVar;
                    }
                    h hVar3 = (h) cVar.f88223f.c();
                    return hVar3 == null ? i(1) : hVar3;
                }
            } while (!c.f88216i.compareAndSet(cVar, j2, j2 - 4398046511104L));
            this.f88209c = CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        }
        if (z) {
            boolean z2 = d(cVar.f88219a * 2) == 0;
            if (z2 && (hVarE2 = e()) != null) {
                return hVarE2;
            }
            lVar.getClass();
            h hVarB = (h) l.b.getAndSet(lVar, null);
            if (hVarB == null) {
                hVarB = lVar.b();
            }
            if (hVarB != null) {
                return hVarB;
            }
            if (!z2 && (hVarE = e()) != null) {
                return hVarE;
            }
        } else {
            h hVarE3 = e();
            if (hVarE3 != null) {
                return hVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i2) {
        int i3 = this.f88212f;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f88212f = i6;
        int i7 = i2 - 1;
        return (i7 & i2) == 0 ? i7 & i6 : (Integer.MAX_VALUE & i6) % i2;
    }

    public final h e() {
        int iD = d(2);
        c cVar = this.f88214h;
        f fVar = cVar.f88223f;
        f fVar2 = cVar.f88222e;
        if (iD == 0) {
            h hVar = (h) fVar2.c();
            return hVar != null ? hVar : (h) fVar.c();
        }
        h hVar2 = (h) fVar.c();
        return hVar2 != null ? hVar2 : (h) fVar2.c();
    }

    public final void f(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f88214h.f88221d);
        sb.append("-worker-");
        sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
        setName(sb.toString());
        this.indexInArray = i2;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(CoroutineScheduler$WorkerState coroutineScheduler$WorkerState) {
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = this.f88209c;
        boolean z = coroutineScheduler$WorkerState2 == CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        if (z) {
            c.f88216i.addAndGet(this.f88214h, 4398046511104L);
        }
        if (coroutineScheduler$WorkerState2 != coroutineScheduler$WorkerState) {
            this.f88209c = coroutineScheduler$WorkerState;
        }
        return z;
    }

    public final h i(int i2) {
        long j2;
        h hVarB;
        long j3;
        long j4;
        h hVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f88216i;
        c cVar = this.f88214h;
        int i3 = (int) (atomicLongFieldUpdater.get(cVar) & 2097151);
        h hVar2 = null;
        if (i3 < 2) {
            return null;
        }
        int iD = d(i3);
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (i4 < i3) {
            iD++;
            if (iD > i3) {
                iD = 1;
            }
            b bVar = (b) cVar.f88224g.b(iD);
            if (bVar != null && bVar != this) {
                l lVar = bVar.f88208a;
                lVar.getClass();
                if (i2 != 3) {
                    boolean z = i2 == 1;
                    int i5 = l.f88237d.get(lVar);
                    int i6 = l.f88236c.get(lVar);
                    while (true) {
                        if (i5 != i6) {
                            j2 = 0;
                            if (!z || l.f88238e.get(lVar) != 0) {
                                int i7 = i5 + 1;
                                h hVarC = lVar.c(i5, z);
                                if (hVarC != null) {
                                    hVarB = hVarC;
                                    break;
                                }
                                i5 = i7;
                            }
                        } else {
                            j2 = 0;
                        }
                        hVarB = hVar2;
                        break;
                    }
                } else {
                    hVarB = lVar.b();
                    j2 = 0;
                }
                Ref$ObjectRef ref$ObjectRef = this.b;
                if (hVarB == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.b;
                        h hVar3 = (h) atomicReferenceFieldUpdater.get(lVar);
                        if (hVar3 == null) {
                            j3 = -1;
                        } else {
                            j3 = -1;
                            if (((hVar3.b ? 1 : 2) & i2) != 0) {
                                j.f88234f.getClass();
                                l lVar2 = lVar;
                                long jNanoTime = System.nanoTime() - hVar3.f88228a;
                                long j5 = j.b;
                                if (jNanoTime < j5) {
                                    j4 = j5 - jNanoTime;
                                    hVar = null;
                                    break;
                                }
                                do {
                                    hVar = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(lVar2, hVar3, null)) {
                                        ref$ObjectRef.f87429a = hVar3;
                                        j4 = -1;
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(lVar2) == hVar3);
                                lVar = lVar2;
                                hVar2 = null;
                            }
                        }
                        j4 = -2;
                        hVar = hVar2;
                        break;
                    }
                } else {
                    ref$ObjectRef.f87429a = hVarB;
                    hVar = hVar2;
                    j4 = -1;
                    j3 = -1;
                }
                if (j4 == j3) {
                    h hVar4 = (h) ref$ObjectRef.f87429a;
                    ref$ObjectRef.f87429a = hVar;
                    return hVar4;
                }
                if (j4 > j2) {
                    jMin = Math.min(jMin, j4);
                }
            }
            i4++;
            hVar2 = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f88211e = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j2;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (c.f88217j.get(this.f88214h) != 1) {
                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.f88209c;
                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.TERMINATED;
                    if (coroutineScheduler$WorkerState == coroutineScheduler$WorkerState2) {
                        break loop0;
                    }
                    h hVarA = a(this.f88213g);
                    if (hVarA != null) {
                        this.f88211e = 0L;
                        c cVar = this.f88214h;
                        this.f88210d = 0L;
                        if (this.f88209c == CoroutineScheduler$WorkerState.PARKING) {
                            this.f88209c = CoroutineScheduler$WorkerState.BLOCKING;
                        }
                        if (!hVarA.b) {
                            try {
                                hVarA.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (h(CoroutineScheduler$WorkerState.BLOCKING) && !cVar.r() && !cVar.q(c.f88216i.get(cVar))) {
                            cVar.r();
                        }
                        try {
                            hVarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        c.f88216i.addAndGet(cVar, -2097152L);
                        if (this.f88209c == coroutineScheduler$WorkerState2) {
                            break;
                        }
                        this.f88209c = CoroutineScheduler$WorkerState.DORMANT;
                        break;
                    }
                    this.f88213g = false;
                    if (this.f88211e == 0) {
                        Object obj = this.nextParkedWorker;
                        com.google.android.play.core.appupdate.internal.l lVar = c.f88218k;
                        if (obj != lVar) {
                            f88207i.set(this, -1);
                            while (this.nextParkedWorker != c.f88218k) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f88207i;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                c cVar2 = this.f88214h;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c.f88217j;
                                if (atomicIntegerFieldUpdater2.get(cVar2) == 1) {
                                    break;
                                }
                                CoroutineScheduler$WorkerState coroutineScheduler$WorkerState3 = this.f88209c;
                                CoroutineScheduler$WorkerState coroutineScheduler$WorkerState4 = CoroutineScheduler$WorkerState.TERMINATED;
                                if (coroutineScheduler$WorkerState3 == coroutineScheduler$WorkerState4) {
                                    break;
                                }
                                h(CoroutineScheduler$WorkerState.PARKING);
                                Thread.interrupted();
                                if (this.f88210d == 0) {
                                    j2 = 2097151;
                                    this.f88210d = System.nanoTime() + this.f88214h.f88220c;
                                } else {
                                    j2 = 2097151;
                                }
                                LockSupport.parkNanos(this.f88214h.f88220c);
                                if (System.nanoTime() - this.f88210d >= 0) {
                                    this.f88210d = 0L;
                                    c cVar3 = this.f88214h;
                                    synchronized (cVar3.f88224g) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(cVar3) == 1)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = c.f88216i;
                                                if (((int) (atomicLongFieldUpdater.get(cVar3) & j2)) > cVar3.f88219a && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                    int i2 = this.indexInArray;
                                                    f(0);
                                                    cVar3.k(this, i2, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(cVar3) & j2);
                                                    if (andDecrement != i2) {
                                                        Object objB = cVar3.f88224g.b(andDecrement);
                                                        objB.getClass();
                                                        b bVar = (b) objB;
                                                        cVar3.f88224g.c(i2, bVar);
                                                        bVar.f(i2);
                                                        cVar3.k(bVar, andDecrement, i2);
                                                    }
                                                    cVar3.f88224g.c(andDecrement, null);
                                                    this.f88209c = coroutineScheduler$WorkerState4;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                            }
                        } else {
                            c cVar4 = this.f88214h;
                            if (this.nextParkedWorker == lVar) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.f88215h;
                                while (true) {
                                    long j3 = atomicLongFieldUpdater2.get(cVar4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = cVar4.f88224g.b((int) (j3 & 2097151));
                                    c cVar5 = cVar4;
                                    if (c.f88215h.compareAndSet(cVar5, j3, ((j3 + 2097152) & (-2097152)) | ((long) i3))) {
                                        break;
                                    } else {
                                        cVar4 = cVar5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z) {
                            h(CoroutineScheduler$WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f88211e);
                            this.f88211e = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(CoroutineScheduler$WorkerState.TERMINATED);
    }
}
