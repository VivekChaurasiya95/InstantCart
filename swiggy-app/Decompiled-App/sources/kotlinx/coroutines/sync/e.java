package kotlinx.coroutines.sync;

import androidx.camera.camera2.internal.l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.r;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88264c = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f88265d = AtomicLongFieldUpdater.newUpdater(e.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88266e = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f88267f = AtomicLongFieldUpdater.newUpdater(e.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f88268g = AtomicIntegerFieldUpdater.newUpdater(e.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f88269a;
    public final androidx.compose.foundation.text.input.internal.f b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public e(int i2, int i3) {
        this.f88269a = i2;
        if (i2 <= 0) {
            kotlinx.io.a.q(l.i(i2, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i3 < 0 || i3 > i2) {
            kotlinx.io.a.q(l.i(i2, "The number of acquired permits should be in 0.."));
            throw null;
        }
        h hVar = new h(0L, null, 2);
        this.head$volatile = hVar;
        this.tail$volatile = hVar;
        this._availablePermits$volatile = i2 - i3;
        this.b = new androidx.compose.foundation.text.input.internal.f(this, 6);
    }

    public final Object b(ContinuationImpl continuationImpl) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i2;
        do {
            atomicIntegerFieldUpdater = f88268g;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i2 = this.f88269a;
        } while (andDecrement > i2);
        if (andDecrement > 0) {
            return Unit.f87273a;
        }
        m mVarB = f0.b(kotlin.coroutines.intrinsics.a.c(continuationImpl));
        try {
            if (!c(mVarB)) {
                while (true) {
                    int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                    if (andDecrement2 <= i2) {
                        if (andDecrement2 > 0) {
                            mVarB.m(Unit.f87273a, this.b);
                            break;
                        }
                        if (c(mVarB)) {
                            break;
                        }
                    }
                }
            }
            Object objS = mVarB.s();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objS != coroutineSingletons) {
                objS = Unit.f87273a;
            }
            return objS == coroutineSingletons ? objS : Unit.f87273a;
        } catch (Throwable th) {
            mVarB.C();
            throw th;
        }
    }

    public final boolean c(e2 e2Var) {
        Object objA;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88266e;
        h hVar = (h) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f88267f.getAndIncrement(this);
        SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1.b;
        long j2 = andIncrement / ((long) g.f88274f);
        loop0: while (true) {
            objA = kotlinx.coroutines.internal.b.a(hVar, j2, semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1);
            if (!kotlinx.coroutines.internal.f.c(objA)) {
                r rVarB = kotlinx.coroutines.internal.f.b(objA);
                while (true) {
                    r rVar = (r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.f88133c >= rVarB.f88133c) {
                        break loop0;
                    }
                    if (!rVarB.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarB)) {
                            if (!rVar.f()) {
                                break loop0;
                            }
                            rVar.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == rVar);
                    if (rVarB.f()) {
                        rVarB.e();
                    }
                }
            } else {
                break;
            }
        }
        h hVar2 = (h) kotlinx.coroutines.internal.f.b(objA);
        AtomicReferenceArray atomicReferenceArray = hVar2.f88275e;
        int i2 = (int) (andIncrement % ((long) g.f88274f));
        while (!atomicReferenceArray.compareAndSet(i2, null, e2Var)) {
            if (atomicReferenceArray.get(i2) != null) {
                com.google.android.play.core.appupdate.internal.l lVar = g.b;
                com.google.android.play.core.appupdate.internal.l lVar2 = g.f88271c;
                while (!atomicReferenceArray.compareAndSet(i2, lVar, lVar2)) {
                    if (atomicReferenceArray.get(i2) != lVar) {
                        return false;
                    }
                }
                ((kotlinx.coroutines.l) e2Var).m(Unit.f87273a, this.b);
                return true;
            }
        }
        e2Var.a(hVar2, i2);
        return true;
    }

    public final void f() {
        int i2;
        Object objA;
        boolean zG;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f88268g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i3 = this.f88269a;
            if (andIncrement >= i3) {
                do {
                    i2 = atomicIntegerFieldUpdater.get(this);
                    if (i2 <= i3) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, i3));
                kotlinx.io.a.p(i3, "The number of released permits cannot be greater than ");
                return;
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88264c;
            h hVar = (h) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f88265d.getAndIncrement(this);
            long j2 = andIncrement2 / ((long) g.f88274f);
            SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1.b;
            while (true) {
                objA = kotlinx.coroutines.internal.b.a(hVar, j2, semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1);
                if (!kotlinx.coroutines.internal.f.c(objA)) {
                    r rVarB = kotlinx.coroutines.internal.f.b(objA);
                    while (true) {
                        r rVar = (r) atomicReferenceFieldUpdater.get(this);
                        if (rVar.f88133c >= rVarB.f88133c) {
                            break;
                        }
                        if (!rVarB.j()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarB)) {
                                if (!rVar.f()) {
                                    break;
                                }
                                rVar.e();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == rVar);
                        if (rVarB.f()) {
                            rVarB.e();
                        }
                    }
                } else {
                    break;
                }
            }
            h hVar2 = (h) kotlinx.coroutines.internal.f.b(objA);
            AtomicReferenceArray atomicReferenceArray = hVar2.f88275e;
            hVar2.a();
            zG = false;
            if (hVar2.f88133c <= j2) {
                int i4 = (int) (andIncrement2 % ((long) g.f88274f));
                Object andSet = atomicReferenceArray.getAndSet(i4, g.b);
                if (andSet == null) {
                    int i5 = g.f88270a;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= i5) {
                            com.google.android.play.core.appupdate.internal.l lVar = g.b;
                            com.google.android.play.core.appupdate.internal.l lVar2 = g.f88272d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i4, lVar, lVar2)) {
                                    zG = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i4) == lVar);
                            zG = !zG;
                            break;
                        }
                        if (atomicReferenceArray.get(i4) == g.f88271c) {
                            zG = true;
                            break;
                        }
                        i6++;
                    }
                } else if (andSet != g.f88273e) {
                    if (andSet instanceof kotlinx.coroutines.l) {
                        kotlinx.coroutines.l lVar3 = (kotlinx.coroutines.l) andSet;
                        com.google.android.play.core.appupdate.internal.l lVarC = lVar3.c(Unit.f87273a, this.b);
                        if (lVarC != null) {
                            lVar3.o(lVarC);
                            zG = true;
                            break;
                            break;
                        }
                    } else if (!(andSet instanceof kotlinx.coroutines.selects.e)) {
                        com.google.gson.internal.c.j(andSet, "unexpected: ");
                        return;
                    } else {
                        zG = ((kotlinx.coroutines.selects.d) ((kotlinx.coroutines.selects.e) andSet)).g(this, Unit.f87273a);
                    }
                }
            }
        } while (!zG);
    }
}
