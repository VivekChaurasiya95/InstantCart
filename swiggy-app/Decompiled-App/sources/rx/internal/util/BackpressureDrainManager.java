package rx.internal.util;

import java.util.concurrent.atomic.AtomicLong;
import rx.j;

/* JADX INFO: loaded from: classes8.dex */
public final class BackpressureDrainManager extends AtomicLong implements rx.f {
    private static final long serialVersionUID = 2826241102729529449L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f91048a;
    public volatile boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Throwable f91049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rx.internal.operators.e f91050d;

    public BackpressureDrainManager(rx.internal.operators.e eVar) {
        this.f91050d = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x009d A[Catch: all -> 0x009b, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x009b, blocks: (B:12:0x0015, B:38:0x0054, B:76:0x009d), top: B:102:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x00a4 A[LOOP:1: B:14:0x0018->B:79:0x00a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x00af  */
    /* JADX WARN: Code duplicated, block: B:93:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a() throws Throwable {
        Object objPoll;
        AtomicLong atomicLong;
        synchronized (this) {
            try {
                if (this.f91048a) {
                    return;
                }
                boolean z = true;
                this.f91048a = true;
                boolean z2 = this.b;
                long j2 = get();
                try {
                    rx.internal.operators.e eVar = this.f91050d;
                    while (true) {
                        int i2 = 0;
                        while (true) {
                            try {
                                if (j2 <= 0 && !z2) {
                                    break;
                                }
                                if (!z2) {
                                    objPoll = eVar.f90999e.poll();
                                    atomicLong = eVar.f91000f;
                                    if (atomicLong != null) {
                                        atomicLong.incrementAndGet();
                                    }
                                    if (objPoll != null) {
                                        break;
                                    }
                                    if (eVar.g(objPoll)) {
                                        return;
                                    }
                                    j2--;
                                    i2++;
                                } else {
                                    try {
                                        if (eVar.f90999e.peek() != null) {
                                            if (j2 == 0) {
                                                break;
                                            }
                                            try {
                                                objPoll = eVar.f90999e.poll();
                                                atomicLong = eVar.f91000f;
                                                if (atomicLong != null && objPoll != null) {
                                                    atomicLong.incrementAndGet();
                                                }
                                                if (objPoll != null) {
                                                    break;
                                                }
                                                if (eVar.g(objPoll)) {
                                                    return;
                                                }
                                                j2--;
                                                i2++;
                                            } catch (Throwable th) {
                                                th = th;
                                                th = th;
                                                z = false;
                                                if (!z) {
                                                    synchronized (this) {
                                                        this.f91048a = false;
                                                    }
                                                }
                                                throw th;
                                            }
                                        } else {
                                            Throwable th2 = this.f91049c;
                                            j jVar = eVar.f91001g;
                                            if (th2 != null) {
                                                jVar.onError(th2);
                                                return;
                                            } else {
                                                jVar.d();
                                                return;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        th = th;
                                        z = false;
                                        if (!z) {
                                            synchronized (this) {
                                                this.f91048a = false;
                                            }
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                if (!z) {
                                    synchronized (this) {
                                        this.f91048a = false;
                                    }
                                }
                                throw th;
                            }
                        }
                        try {
                            synchronized (this) {
                                z2 = this.b;
                                try {
                                    boolean z3 = eVar.f90999e.peek() != null;
                                    if (get() != Long.MAX_VALUE) {
                                        long jAddAndGet = addAndGet(-i2);
                                        if ((jAddAndGet != 0 && z3) || (z2 && !z3)) {
                                            j2 = jAddAndGet;
                                        }
                                        this.f91048a = false;
                                        return;
                                    }
                                    if (!z3 && !z2) {
                                        this.f91048a = false;
                                        return;
                                    }
                                    j2 = Long.MAX_VALUE;
                                } catch (Throwable th5) {
                                    th = th5;
                                    throw th;
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                throw th8;
            }
        }
    }

    @Override // rx.f
    public final void request(long j2) throws Throwable {
        boolean z;
        long j3;
        if (j2 == 0) {
            return;
        }
        while (true) {
            long j4 = get();
            boolean z2 = true;
            z = j4 == 0;
            if (j4 == Long.MAX_VALUE) {
                break;
            }
            if (j2 == Long.MAX_VALUE) {
                j3 = j2;
            } else {
                j3 = j4 <= Long.MAX_VALUE - j2 ? j4 + j2 : Long.MAX_VALUE;
                z2 = z;
            }
            if (compareAndSet(j4, j3)) {
                z = z2;
                break;
            }
        }
        if (z) {
            a();
        }
    }
}
