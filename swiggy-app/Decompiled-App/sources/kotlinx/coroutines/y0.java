package kotlinx.coroutines;

import com.newrelic.agent.android.util.Constants;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y0 extends t0 implements k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88290e = AtomicReferenceFieldUpdater.newUpdater(y0.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88291f = AtomicReferenceFieldUpdater.newUpdater(y0.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f88292g = AtomicIntegerFieldUpdater.newUpdater(y0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // kotlinx.coroutines.k0
    public final void P(long j2, m mVar) {
        long j3 = 0;
        if (j2 > 0) {
            j3 = j2 >= 9223372036854L ? Long.MAX_VALUE : Constants.Network.MAX_PAYLOAD_SIZE * j2;
        }
        if (j3 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            u0 u0Var = new u0(this, j3 + jNanoTime, mVar);
            p0(jNanoTime, u0Var);
            mVar.w(new j(u0Var, 1));
        }
    }

    @Override // kotlinx.coroutines.t0
    public final long X() {
        Runnable runnable;
        w0 w0Var;
        com.google.android.play.core.appupdate.internal.l lVar = n.f88164c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88290e;
        if (!b0()) {
            g0();
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj != null) {
                    if (obj instanceof kotlinx.coroutines.internal.l) {
                        kotlinx.coroutines.internal.l lVar2 = (kotlinx.coroutines.internal.l) obj;
                        Object objD = lVar2.d();
                        if (objD != kotlinx.coroutines.internal.l.f88123g) {
                            runnable = (Runnable) objD;
                            break;
                        }
                        kotlinx.coroutines.internal.l lVarC = lVar2.c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (obj != lVar) {
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                                runnable = (Runnable) obj;
                                break loop0;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == obj);
                    }
                }
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            kotlin.collections.r rVar = this.f88278c;
            if (((rVar == null || rVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof kotlinx.coroutines.internal.l) {
                        long j2 = kotlinx.coroutines.internal.l.f88122f.get((kotlinx.coroutines.internal.l) obj2);
                        if (((int) (1073741823 & j2)) != ((int) ((j2 & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj2 == lVar) {
                        return Long.MAX_VALUE;
                    }
                }
                x0 x0Var = (x0) f88291f.get(this);
                if (x0Var != null) {
                    synchronized (x0Var) {
                        w0[] w0VarArr = x0Var.f88142a;
                        w0Var = w0VarArr != null ? w0VarArr[0] : null;
                    }
                    if (w0Var != null) {
                        long jNanoTime = w0Var.f88288a - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    @Override // kotlinx.coroutines.z
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        f0(runnable);
    }

    public void f0(Runnable runnable) {
        g0();
        if (!h0(runnable)) {
            g0.f88088h.f0(runnable);
            return;
        }
        Thread threadK0 = k0();
        if (Thread.currentThread() != threadK0) {
            LockSupport.unpark(threadK0);
        }
    }

    public final void g0() {
        w0 w0VarB;
        x0 x0Var = (x0) f88291f.get(this);
        if (x0Var == null || kotlinx.coroutines.internal.x.b.get(x0Var) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (x0Var) {
                try {
                    w0[] w0VarArr = x0Var.f88142a;
                    w0VarB = null;
                    w0 w0Var = w0VarArr != null ? w0VarArr[0] : null;
                    if (w0Var != null) {
                        if (jNanoTime - w0Var.f88288a >= 0 ? h0(w0Var) : false) {
                            w0VarB = x0Var.b(0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (w0VarB != null);
    }

    public final boolean h0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88290e;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f88292g.get(this) == 1) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof kotlinx.coroutines.internal.l)) {
                if (obj == n.f88164c) {
                    return false;
                }
                kotlinx.coroutines.internal.l lVar = new kotlinx.coroutines.internal.l(8, true);
                lVar.a((Runnable) obj);
                lVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            kotlinx.coroutines.internal.l lVar2 = (kotlinx.coroutines.internal.l) obj;
            int iA = lVar2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                kotlinx.coroutines.internal.l lVarC = lVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public abstract Thread k0();

    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0034  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    public final boolean l0() {
        Object obj;
        long j2;
        kotlin.collections.r rVar = this.f88278c;
        if (rVar != null ? rVar.isEmpty() : true) {
            x0 x0Var = (x0) f88291f.get(this);
            if (x0Var == null) {
                obj = f88290e.get(this);
                if (obj != null) {
                    if (obj instanceof kotlinx.coroutines.internal.l) {
                        j2 = kotlinx.coroutines.internal.l.f88122f.get((kotlinx.coroutines.internal.l) obj);
                        if (((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == n.f88164c) {
                    }
                }
                return true;
            }
            if (kotlinx.coroutines.internal.x.b.get(x0Var) == 0) {
                obj = f88290e.get(this);
                if (obj != null) {
                    if (obj instanceof kotlinx.coroutines.internal.l) {
                        j2 = kotlinx.coroutines.internal.l.f88122f.get((kotlinx.coroutines.internal.l) obj);
                        if (((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == n.f88164c) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void o0(long j2, w0 w0Var) {
        g0.f88088h.p0(j2, w0Var);
    }

    public final void p0(long j2, w0 w0Var) {
        int iA;
        Thread threadK0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88291f;
        w0 w0Var2 = null;
        if (f88292g.get(this) == 1) {
            iA = 1;
        } else {
            x0 x0Var = (x0) atomicReferenceFieldUpdater.get(this);
            if (x0Var == null) {
                x0 x0Var2 = new x0();
                x0Var2.f88289c = j2;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, x0Var2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                obj.getClass();
                x0Var = (x0) obj;
            }
            iA = w0Var.a(j2, x0Var, this);
        }
        if (iA != 0) {
            if (iA == 1) {
                o0(j2, w0Var);
                return;
            } else {
                if (iA == 2) {
                    return;
                }
                defpackage.e.f("unexpected result");
                return;
            }
        }
        x0 x0Var3 = (x0) atomicReferenceFieldUpdater.get(this);
        if (x0Var3 != null) {
            synchronized (x0Var3) {
                w0[] w0VarArr = x0Var3.f88142a;
                w0Var2 = w0VarArr != null ? w0VarArr[0] : null;
            }
        }
        if (w0Var2 != w0Var || Thread.currentThread() == (threadK0 = k0())) {
            return;
        }
        LockSupport.unpark(threadK0);
    }

    @Override // kotlinx.coroutines.t0
    public void shutdown() {
        w0 w0VarB;
        y1.f88293a.set(null);
        f88292g.set(this, 1);
        com.google.android.play.core.appupdate.internal.l lVar = n.f88164c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88290e;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, lVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof kotlinx.coroutines.internal.l) {
                ((kotlinx.coroutines.internal.l) obj).b();
                break;
            } else {
                if (obj == lVar) {
                    break;
                }
                kotlinx.coroutines.internal.l lVar2 = new kotlinx.coroutines.internal.l(8, true);
                lVar2.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, lVar2)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (X() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            x0 x0Var = (x0) f88291f.get(this);
            if (x0Var == null) {
                return;
            }
            synchronized (x0Var) {
                w0VarB = kotlinx.coroutines.internal.x.b.get(x0Var) > 0 ? x0Var.b(0) : null;
            }
            if (w0VarB == null) {
                return;
            } else {
                o0(jNanoTime, w0VarB);
            }
        }
    }
}
