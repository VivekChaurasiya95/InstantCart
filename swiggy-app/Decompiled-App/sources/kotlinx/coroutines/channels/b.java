package kotlinx.coroutines.channels;

import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.b0;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.r;
import kotlinx.coroutines.internal.s;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public class b implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f87737d = AtomicLongFieldUpdater.newUpdater(b.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f87738e = AtomicLongFieldUpdater.newUpdater(b.class, "receivers$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f87739f = AtomicLongFieldUpdater.newUpdater(b.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f87740g = AtomicLongFieldUpdater.newUpdater(b.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f87741h = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f87742i = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f87743j = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f87744k = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f87745l = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f87746a;
    public final Function1 b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.text.input.internal.f f87747c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public b(int i2, Function1 function1) {
        long j2;
        this.f87746a = i2;
        this.b = function1;
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        i iVar = c.f87748a;
        if (i2 != 0) {
            j2 = i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE;
        } else {
            j2 = 0;
        }
        this.bufferEnd$volatile = j2;
        this.completedExpandBuffersAndPauseFlag$volatile = f87739f.get(this);
        i iVar2 = new i(0L, null, this, 3);
        this.sendSegment$volatile = iVar2;
        this.receiveSegment$volatile = iVar2;
        if (A()) {
            iVar2 = c.f87748a;
            iVar2.getClass();
        }
        this.bufferEndSegment$volatile = iVar2;
        this.f87747c = function1 != null ? new androidx.compose.foundation.text.input.internal.f(this, 4) : null;
        this._closeCause$volatile = c.s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object D(b bVar, ContinuationImpl continuationImpl) {
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$1;
        i iVar;
        if (continuationImpl instanceof BufferedChannel$receiveCatching$1) {
            bufferedChannel$receiveCatching$1 = (BufferedChannel$receiveCatching$1) continuationImpl;
            int i2 = bufferedChannel$receiveCatching$1.f87727c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatching$1.f87727c = i2 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bVar, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bVar, continuationImpl);
        }
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$2 = bufferedChannel$receiveCatching$1;
        Object obj = bufferedChannel$receiveCatching$2.f87726a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = bufferedChannel$receiveCatching$2.f87727c;
        if (i3 != 0) {
            if (i3 == 1) {
                kotlin.l.b(obj);
                return ((h) obj).f87762a;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        i iVar2 = (i) f87742i.get(bVar);
        while (!bVar.x()) {
            long andIncrement = f87738e.getAndIncrement(bVar);
            long j2 = c.b;
            long j3 = andIncrement / j2;
            int i4 = (int) (andIncrement % j2);
            if (iVar2.f88133c != j3) {
                i iVarQ = bVar.q(j3, iVar2);
                if (iVarQ == null) {
                    continue;
                } else {
                    iVar = iVarQ;
                }
            } else {
                iVar = iVar2;
            }
            b bVar2 = bVar;
            Object objI = bVar2.I(iVar, i4, andIncrement, null);
            if (objI == c.f87759m) {
                defpackage.e.f("unexpected");
                return null;
            }
            if (objI != c.o) {
                if (objI != c.n) {
                    iVar.a();
                    return objI;
                }
                bufferedChannel$receiveCatching$2.f87727c = 1;
                Object objE = bVar2.E(iVar, i4, andIncrement, bufferedChannel$receiveCatching$2);
                return objE == coroutineSingletons ? coroutineSingletons : objE;
            }
            if (andIncrement < bVar2.u()) {
                iVar.a();
            }
            bVar = bVar2;
            iVar2 = iVar;
        }
        return new f(bVar.r());
    }

    public static final i a(b bVar, long j2, i iVar) {
        Object objA;
        b bVar2;
        i iVar2 = c.f87748a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.b;
        loop0: while (true) {
            objA = kotlinx.coroutines.internal.b.a(iVar, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!kotlinx.coroutines.internal.f.c(objA)) {
                r rVarB = kotlinx.coroutines.internal.f.b(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f87741h;
                    r rVar = (r) atomicReferenceFieldUpdater.get(bVar);
                    if (rVar.f88133c >= rVarB.f88133c) {
                        break loop0;
                    }
                    if (!rVarB.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(bVar, rVar, rVarB)) {
                            if (!rVar.f()) {
                                break loop0;
                            }
                            rVar.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(bVar) == rVar);
                    if (rVarB.f()) {
                        rVarB.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zC = kotlinx.coroutines.internal.f.c(objA);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f87738e;
        if (zC) {
            bVar.y();
            if (iVar.f88133c * ((long) c.b) < atomicLongFieldUpdater.get(bVar)) {
                iVar.a();
                return null;
            }
        } else {
            i iVar3 = (i) kotlinx.coroutines.internal.f.b(objA);
            long j3 = iVar3.f88133c;
            if (j3 <= j2) {
                return iVar3;
            }
            long j4 = ((long) c.b) * j3;
            while (true) {
                long j5 = f87737d.get(bVar);
                long j6 = 1152921504606846975L & j5;
                if (j6 >= j4) {
                    bVar2 = bVar;
                    break;
                }
                bVar2 = bVar;
                if (f87737d.compareAndSet(bVar2, j5, (((long) ((int) (j5 >> 60))) << 60) + j6)) {
                    break;
                }
                bVar = bVar2;
            }
            if (j3 * ((long) c.b) < atomicLongFieldUpdater.get(bVar2)) {
                iVar3.a();
            }
        }
        return null;
    }

    public static final void b(b bVar, Object obj, kotlinx.coroutines.m mVar) {
        Function1 function1 = bVar.b;
        if (function1 != null) {
            coil3.svg.internal.a.n(function1, obj, mVar.f88160e);
        }
        Throwable thT = bVar.t();
        kotlin.k kVar = Result.b;
        mVar.resumeWith(new Result.Failure(thT));
    }

    public static final int c(b bVar, i iVar, int i2, Object obj, long j2, Object obj2, boolean z) {
        iVar.n(i2, obj);
        if (z) {
            return bVar.J(iVar, i2, obj, j2, obj2, z);
        }
        Object objL = iVar.l(i2);
        if (objL == null) {
            if (bVar.d(j2)) {
                if (iVar.k(i2, null, c.f87750d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (iVar.k(i2, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof e2) {
            iVar.n(i2, null);
            if (bVar.G(objL, obj)) {
                iVar.o(i2, c.f87755i);
                return 0;
            }
            com.google.android.play.core.appupdate.internal.l lVar = c.f87757k;
            if (iVar.f87764f.getAndSet((i2 * 2) + 1, lVar) == lVar) {
                return 5;
            }
            iVar.m(i2, true);
            return 5;
        }
        return bVar.J(iVar, i2, obj, j2, obj2, z);
    }

    public static void v(b bVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f87740g;
        if ((atomicLongFieldUpdater.addAndGet(bVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(bVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final boolean A() {
        long j2 = f87739f.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    public final void B(long j2, i iVar) {
        i iVar2;
        i iVar3;
        while (iVar.f88133c < j2 && (iVar3 = (i) iVar.c()) != null) {
            iVar = iVar3;
        }
        while (true) {
            if (!iVar.d() || (iVar2 = (i) iVar.c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f87743j;
                    r rVar = (r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.f88133c >= iVar.f88133c) {
                        return;
                    }
                    if (!iVar.j()) {
                        break;
                    }
                    if (j4.B(atomicReferenceFieldUpdater, this, rVar, iVar)) {
                        if (rVar.f()) {
                            rVar.e();
                            return;
                        }
                        return;
                    } else if (iVar.f()) {
                        iVar.e();
                    }
                }
            } else {
                iVar = iVar2;
            }
        }
    }

    public final Object C(Object obj, kotlin.coroutines.d dVar) {
        UndeliveredElementException undeliveredElementExceptionO;
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        Function1 function1 = this.b;
        if (function1 == null || (undeliveredElementExceptionO = coil3.svg.internal.a.o(function1, obj, null)) == null) {
            Throwable thT = t();
            kotlin.k kVar = Result.b;
            mVar.resumeWith(new Result.Failure(thT));
        } else {
            kotlin.e.a(undeliveredElementExceptionO, t());
            kotlin.k kVar2 = Result.b;
            mVar.resumeWith(new Result.Failure(undeliveredElementExceptionO));
        }
        Object objS = mVar.s();
        return objS == CoroutineSingletons.COROUTINE_SUSPENDED ? objS : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(i iVar, int i2, long j2, ContinuationImpl continuationImpl) {
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$1;
        h hVar;
        i iVar2;
        if (continuationImpl instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) continuationImpl;
            int i3 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f87729c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f87729c = i3 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
        }
        Object objS = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f87728a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f87729c;
        BufferedChannel$bindCancellationFunResult$1 bufferedChannel$bindCancellationFunResult$1 = null;
        if (i4 == 0) {
            kotlin.l.b(objS);
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.f87729c = 1;
            kotlinx.coroutines.m mVarB = f0.b(kotlin.coroutines.intrinsics.a.c(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1));
            try {
                o oVar = new o(mVarB);
                Object objI = I(iVar, i2, j2, oVar);
                if (objI != c.f87759m) {
                    Object obj = c.o;
                    Function1 function1 = this.b;
                    if (objI == obj) {
                        if (j2 < u()) {
                            iVar.a();
                        }
                        i iVar3 = (i) f87742i.get(this);
                        while (true) {
                            if (x()) {
                                kotlin.k kVar = Result.b;
                                mVarB.resumeWith(new h(new f(r())));
                                break;
                            }
                            long andIncrement = f87738e.getAndIncrement(this);
                            long j3 = c.b;
                            long j4 = andIncrement / j3;
                            int i5 = (int) (andIncrement % j3);
                            if (iVar3.f88133c != j4) {
                                i iVarQ = q(j4, iVar3);
                                if (iVarQ != null) {
                                    iVar2 = iVarQ;
                                }
                            } else {
                                iVar2 = iVar3;
                            }
                            Object objI2 = I(iVar2, i5, andIncrement, oVar);
                            i iVar4 = iVar2;
                            if (objI2 == c.f87759m) {
                                oVar.a(iVar4, i5);
                                break;
                            }
                            if (objI2 == c.o) {
                                if (andIncrement < u()) {
                                    iVar4.a();
                                }
                                iVar3 = iVar4;
                            } else {
                                if (objI2 == c.n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                iVar4.a();
                                hVar = new h(objI2);
                                if (function1 != null) {
                                    bufferedChannel$bindCancellationFunResult$1 = new BufferedChannel$bindCancellationFunResult$1(this);
                                }
                            }
                        }
                    } else {
                        iVar.a();
                        hVar = new h(objI);
                        if (function1 != null) {
                            bufferedChannel$bindCancellationFunResult$1 = new BufferedChannel$bindCancellationFunResult$1(this);
                        }
                    }
                    mVarB.m(hVar, bufferedChannel$bindCancellationFunResult$1);
                    break;
                }
                oVar.a(iVar, i2);
                objS = mVarB.s();
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objS == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Throwable th) {
                mVarB.C();
                throw th;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objS);
        }
        return ((h) objS).f87762a;
    }

    public final void F(e2 e2Var, boolean z) {
        if (e2Var instanceof kotlinx.coroutines.l) {
            kotlin.coroutines.d dVar = (kotlin.coroutines.d) e2Var;
            kotlin.k kVar = Result.b;
            dVar.resumeWith(new Result.Failure(z ? s() : t()));
            return;
        }
        if (e2Var instanceof o) {
            kotlinx.coroutines.m mVar = ((o) e2Var).f87767a;
            kotlin.k kVar2 = Result.b;
            mVar.resumeWith(new h(new f(r())));
            return;
        }
        if (!(e2Var instanceof a)) {
            if (e2Var instanceof kotlinx.coroutines.selects.e) {
                ((kotlinx.coroutines.selects.d) ((kotlinx.coroutines.selects.e) e2Var)).g(this, c.f87758l);
                return;
            } else {
                com.google.gson.internal.c.j(e2Var, "Unexpected waiter: ");
                return;
            }
        }
        a aVar = (a) e2Var;
        kotlinx.coroutines.m mVar2 = aVar.b;
        mVar2.getClass();
        aVar.b = null;
        aVar.f87735a = c.f87758l;
        Throwable thR = aVar.f87736c.r();
        if (thR == null) {
            kotlin.k kVar3 = Result.b;
            mVar2.resumeWith(Boolean.FALSE);
        } else {
            kotlin.k kVar4 = Result.b;
            mVar2.resumeWith(new Result.Failure(thR));
        }
    }

    public final boolean G(Object obj, Object obj2) {
        if (obj instanceof kotlinx.coroutines.selects.e) {
            return ((kotlinx.coroutines.selects.d) ((kotlinx.coroutines.selects.e) obj)).g(this, obj2);
        }
        boolean z = obj instanceof o;
        Function1 function1 = this.b;
        if (z) {
            return c.a(((o) obj).f87767a, new h(obj2), function1 != null ? new BufferedChannel$bindCancellationFunResult$1(this) : null);
        }
        if (!(obj instanceof a)) {
            if (obj instanceof kotlinx.coroutines.l) {
                return c.a((kotlinx.coroutines.l) obj, obj2, function1 != null ? new BufferedChannel$bindCancellationFun$2(this) : null);
            }
            com.google.gson.internal.c.j(obj, "Unexpected receiver type: ");
            return false;
        }
        a aVar = (a) obj;
        kotlinx.coroutines.m mVar = aVar.b;
        mVar.getClass();
        aVar.b = null;
        aVar.f87735a = obj2;
        Boolean bool = Boolean.TRUE;
        Function1 function2 = aVar.f87736c.b;
        return c.a(mVar, bool, function2 != null ? new in.swiggy.android.widget.entity.masthead.compose.i(function2, obj2) : null);
    }

    public final boolean H(Object obj, i iVar, int i2) {
        if (obj instanceof kotlinx.coroutines.l) {
            return c.a((kotlinx.coroutines.l) obj, Unit.f87273a, null);
        }
        if (!(obj instanceof kotlinx.coroutines.selects.e)) {
            com.google.gson.internal.c.j(obj, "Unexpected waiter: ");
            return false;
        }
        TrySelectDetailedResult trySelectDetailedResultH = ((kotlinx.coroutines.selects.d) obj).h(this, Unit.f87273a);
        if (trySelectDetailedResultH == TrySelectDetailedResult.REREGISTER) {
            iVar.n(i2, null);
        }
        return trySelectDetailedResultH == TrySelectDetailedResult.SUCCESSFUL;
    }

    public final Object I(i iVar, int i2, long j2, Object obj) {
        Object objL = iVar.l(i2);
        AtomicReferenceArray atomicReferenceArray = iVar.f87764f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f87737d;
        if (objL == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return c.n;
                }
                if (iVar.k(i2, objL, obj)) {
                    p();
                    return c.f87759m;
                }
            }
        } else if (objL == c.f87750d && iVar.k(i2, objL, c.f87755i)) {
            p();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            iVar.n(i2, null);
            return obj2;
        }
        while (true) {
            Object objL2 = iVar.l(i2);
            if (objL2 == null || objL2 == c.f87751e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (iVar.k(i2, objL2, c.f87754h)) {
                        p();
                        return c.o;
                    }
                } else {
                    if (obj == null) {
                        return c.n;
                    }
                    if (iVar.k(i2, objL2, obj)) {
                        p();
                        return c.f87759m;
                    }
                }
            } else if (objL2 != c.f87750d) {
                com.google.android.play.core.appupdate.internal.l lVar = c.f87756j;
                if (objL2 == lVar) {
                    return c.o;
                }
                if (objL2 == c.f87754h) {
                    return c.o;
                }
                if (objL2 == c.f87758l) {
                    p();
                    return c.o;
                }
                if (objL2 != c.f87753g && iVar.k(i2, objL2, c.f87752f)) {
                    boolean z = objL2 instanceof q;
                    if (z) {
                        objL2 = ((q) objL2).f87768a;
                    }
                    if (H(objL2, iVar, i2)) {
                        iVar.o(i2, c.f87755i);
                        p();
                        Object obj3 = atomicReferenceArray.get(i2 * 2);
                        iVar.n(i2, null);
                        return obj3;
                    }
                    iVar.o(i2, lVar);
                    iVar.i();
                    if (z) {
                        p();
                    }
                    return c.o;
                }
            } else if (iVar.k(i2, objL2, c.f87755i)) {
                p();
                Object obj4 = atomicReferenceArray.get(i2 * 2);
                iVar.n(i2, null);
                return obj4;
            }
        }
    }

    public final int J(i iVar, int i2, Object obj, long j2, Object obj2, boolean z) {
        while (true) {
            Object objL = iVar.l(i2);
            if (objL == null) {
                if (!d(j2) || z) {
                    if (z) {
                        if (iVar.k(i2, null, c.f87756j)) {
                            iVar.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (iVar.k(i2, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (iVar.k(i2, null, c.f87750d)) {
                    break;
                }
            } else {
                if (objL != c.f87751e) {
                    com.google.android.play.core.appupdate.internal.l lVar = c.f87757k;
                    if (objL == lVar) {
                        iVar.n(i2, null);
                        return 5;
                    }
                    if (objL == c.f87754h) {
                        iVar.n(i2, null);
                        return 5;
                    }
                    if (objL == c.f87758l) {
                        iVar.n(i2, null);
                        y();
                        return 4;
                    }
                    iVar.n(i2, null);
                    if (objL instanceof q) {
                        objL = ((q) objL).f87768a;
                    }
                    if (G(objL, obj)) {
                        iVar.o(i2, c.f87755i);
                        return 0;
                    }
                    if (iVar.f87764f.getAndSet((i2 * 2) + 1, lVar) != lVar) {
                        iVar.m(i2, true);
                    }
                    return 5;
                }
                if (iVar.k(i2, objL, c.f87750d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void K(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        b bVar = this;
        if (bVar.A()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f87739f;
            if (atomicLongFieldUpdater.get(bVar) > j2) {
                break;
            } else {
                bVar = this;
            }
        }
        int i2 = c.f87749c;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f87740g;
            if (i3 < i2) {
                long j3 = atomicLongFieldUpdater.get(bVar);
                if (j3 == (4611686018427387903L & atomicLongFieldUpdater2.get(bVar)) && j3 == atomicLongFieldUpdater.get(bVar)) {
                    return;
                } else {
                    i3++;
                }
            } else {
                while (true) {
                    long j4 = atomicLongFieldUpdater2.get(bVar);
                    if (atomicLongFieldUpdater2.compareAndSet(bVar, j4, (j4 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        bVar = this;
                    }
                }
                while (true) {
                    long j5 = atomicLongFieldUpdater.get(bVar);
                    long j6 = atomicLongFieldUpdater2.get(bVar);
                    long j7 = j6 & 4611686018427387903L;
                    boolean z = (j6 & 4611686018427387904L) != 0;
                    if (j5 == j7 && j5 == atomicLongFieldUpdater.get(bVar)) {
                        break;
                    }
                    if (z) {
                        bVar = this;
                    } else {
                        bVar = this;
                        atomicLongFieldUpdater2.compareAndSet(bVar, j6, 4611686018427387904L + j7);
                    }
                }
                while (true) {
                    long j8 = atomicLongFieldUpdater2.get(bVar);
                    if (atomicLongFieldUpdater2.compareAndSet(bVar, j8, j8 & 4611686018427387903L)) {
                        return;
                    } else {
                        bVar = this;
                    }
                }
            }
        }
    }

    public final boolean d(long j2) {
        return j2 < f87739f.get(this) || j2 < f87738e.get(this) + ((long) this.f87746a);
    }

    @Override // kotlinx.coroutines.channels.e
    public final void e(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        k(cancellationException, true);
    }

    public final boolean f(Throwable th) {
        return k(th, false);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x007d A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0069, please report this as an issue */
    @Override // kotlinx.coroutines.channels.p
    public Object g(Object obj) {
        int iC;
        e2 e2Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f87737d;
        long j2 = atomicLongFieldUpdater.get(this);
        boolean z = false;
        long j3 = 1152921504606846975L;
        boolean z2 = w(j2, false) ? false : !d(j2 & 1152921504606846975L);
        g gVar = h.b;
        if (z2) {
            return gVar;
        }
        Object obj2 = c.f87756j;
        i iVar = (i) f87741h.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = andIncrement & j3;
            boolean zW = w(andIncrement, z);
            int i2 = c.b;
            long j5 = i2;
            long j6 = j4 / j5;
            int i3 = (int) (j4 % j5);
            if (iVar.f88133c == j6) {
                iC = c(this, iVar, i3, obj, j4, obj2, zW);
                if (iC != 0) {
                    iVar.a();
                    return Unit.f87273a;
                }
                if (iC != 1) {
                    return Unit.f87273a;
                }
                if (iC != 2) {
                    if (zW) {
                        iVar.i();
                        return new f(t());
                    }
                    e2Var = obj2 instanceof e2 ? (e2) obj2 : null;
                    if (e2Var != null) {
                        e2Var.a(iVar, i3 + i2);
                    }
                    iVar.i();
                    return gVar;
                }
                if (iC != 3) {
                    defpackage.e.f("unexpected");
                    return null;
                }
                if (iC != 4) {
                    if (j4 < f87738e.get(this)) {
                        iVar.a();
                    }
                    return new f(t());
                }
                if (iC == 5) {
                    iVar.a();
                }
                z = false;
            } else {
                i iVarA = a(this, j6, iVar);
                if (iVarA != null) {
                    iVar = iVarA;
                    iC = c(this, iVar, i3, obj, j4, obj2, zW);
                    if (iC != 0) {
                        iVar.a();
                        return Unit.f87273a;
                    }
                    if (iC != 1) {
                        return Unit.f87273a;
                    }
                    if (iC != 2) {
                        if (zW) {
                            iVar.i();
                            return new f(t());
                        }
                        if (obj2 instanceof e2) {
                        }
                        if (e2Var != null) {
                            e2Var.a(iVar, i3 + i2);
                        }
                        iVar.i();
                        return gVar;
                    }
                    if (iC != 3) {
                        defpackage.e.f("unexpected");
                        return null;
                    }
                    if (iC != 4) {
                        if (j4 < f87738e.get(this)) {
                            iVar.a();
                        }
                        return new f(t());
                    }
                    if (iC == 5) {
                        iVar.a();
                    }
                    z = false;
                } else {
                    if (zW) {
                        return new f(t());
                    }
                    z = false;
                }
            }
            j3 = 1152921504606846975L;
        }
    }

    @Override // kotlinx.coroutines.channels.e
    public final in.swiggy.klytics.transformer.c h() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.b;
        u.m(3, bufferedChannel$onReceiveCatching$1);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.b;
        u.m(3, bufferedChannel$onReceiveCatching$2);
        return new in.swiggy.klytics.transformer.c(this, bufferedChannel$onReceiveCatching$1, bufferedChannel$onReceiveCatching$2, this.f87747c);
    }

    @Override // kotlinx.coroutines.channels.e
    public final Object i() {
        i iVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f87738e;
        long j2 = atomicLongFieldUpdater.get(this);
        long j3 = f87737d.get(this);
        if (w(j3, true)) {
            return new f(r());
        }
        long j4 = j3 & 1152921504606846975L;
        g gVar = h.b;
        if (j2 >= j4) {
            return gVar;
        }
        Object obj = c.f87757k;
        i iVar2 = (i) f87742i.get(this);
        while (!this.x()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = c.b;
            long j6 = andIncrement / j5;
            int i2 = (int) (andIncrement % j5);
            if (iVar2.f88133c != j6) {
                i iVarQ = this.q(j6, iVar2);
                if (iVarQ == null) {
                    continue;
                } else {
                    iVar = iVarQ;
                }
            } else {
                iVar = iVar2;
            }
            b bVar = this;
            Object objI = bVar.I(iVar, i2, andIncrement, obj);
            iVar2 = iVar;
            if (objI == c.f87759m) {
                e2 e2Var = obj instanceof e2 ? (e2) obj : null;
                if (e2Var != null) {
                    e2Var.a(iVar2, i2);
                }
                bVar.K(andIncrement);
                iVar2.i();
                return gVar;
            }
            if (objI != c.o) {
                if (objI != c.n) {
                    iVar2.a();
                    return objI;
                }
                defpackage.e.f("unexpected");
                return null;
            }
            if (andIncrement < bVar.u()) {
                iVar2.a();
            }
            this = bVar;
        }
        return new f(this.r());
    }

    @Override // kotlinx.coroutines.channels.e
    public final a iterator() {
        return new a(this);
    }

    @Override // kotlinx.coroutines.channels.e
    public final Object j(kotlin.coroutines.d dVar) {
        return D(this, (ContinuationImpl) dVar);
    }

    public final boolean k(Throwable th, boolean z) {
        b bVar;
        boolean z2;
        long j2;
        long j3;
        Object obj;
        long j4;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f87737d;
        if (!z) {
            bVar = this;
            break;
        }
        while (true) {
            long j5 = atomicLongFieldUpdater.get(this);
            if (((int) (j5 >> 60)) != 0) {
                bVar = this;
                break;
            }
            i iVar = c.f87748a;
            bVar = this;
            if (atomicLongFieldUpdater.compareAndSet(bVar, j5, (j5 & 1152921504606846975L) + FileUtils.ONE_EB)) {
                break;
            }
            this = bVar;
        }
        com.google.android.play.core.appupdate.internal.l lVar = c.s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f87744k;
            if (atomicReferenceFieldUpdater.compareAndSet(bVar, lVar, th)) {
                z2 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(bVar) != lVar) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                j4 = atomicLongFieldUpdater.get(bVar);
            } while (!atomicLongFieldUpdater.compareAndSet(bVar, j4, 3458764513820540928L + (j4 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(bVar);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = (j2 & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = (j2 & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(bVar, j2, j3));
        }
        bVar.y();
        if (z2) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f87745l;
                obj = atomicReferenceFieldUpdater2.get(bVar);
                com.google.android.play.core.appupdate.internal.l lVar2 = obj == null ? c.q : c.r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(bVar, obj, lVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(bVar) == obj);
            }
            if (obj != null) {
                u.m(1, obj);
                ((Function1) obj).invoke(bVar.r());
                return z2;
            }
        }
        return z2;
    }

    @Override // kotlinx.coroutines.channels.e
    public final Object l(kotlin.coroutines.d dVar) throws Throwable {
        i iVar;
        Throwable th;
        i iVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f87742i;
        i iVar3 = (i) atomicReferenceFieldUpdater.get(this);
        while (!this.x()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f87738e;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = c.b;
            long j3 = andIncrement / j2;
            int i2 = (int) (andIncrement % j2);
            if (iVar3.f88133c != j3) {
                i iVarQ = this.q(j3, iVar3);
                if (iVarQ == null) {
                    continue;
                } else {
                    iVar = iVarQ;
                }
            } else {
                iVar = iVar3;
            }
            b bVar = this;
            Object objI = bVar.I(iVar, i2, andIncrement, null);
            com.google.android.play.core.appupdate.internal.l lVar = c.f87759m;
            BufferedChannel$bindCancellationFun$2 bufferedChannel$bindCancellationFun$2 = null;
            if (objI == lVar) {
                defpackage.e.f("unexpected");
                return null;
            }
            com.google.android.play.core.appupdate.internal.l lVar2 = c.o;
            if (objI == lVar2) {
                if (andIncrement < bVar.u()) {
                    iVar.a();
                }
                this = bVar;
                iVar3 = iVar;
            } else {
                if (objI != c.n) {
                    iVar.a();
                    return objI;
                }
                kotlinx.coroutines.m mVarB = f0.b(kotlin.coroutines.intrinsics.a.c(dVar));
                try {
                    Object objI2 = bVar.I(iVar, i2, andIncrement, mVarB);
                    if (objI2 != lVar) {
                        Function1 function1 = bVar.b;
                        if (objI2 == lVar2) {
                            if (andIncrement < bVar.u()) {
                                iVar.a();
                            }
                            i iVar4 = (i) atomicReferenceFieldUpdater.get(bVar);
                            while (true) {
                                if (bVar.x()) {
                                    kotlin.k kVar = Result.b;
                                    mVarB.resumeWith(new Result.Failure(bVar.s()));
                                    break;
                                }
                                kotlinx.coroutines.m mVar = mVarB;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(bVar);
                                    long j4 = c.b;
                                    long j5 = andIncrement2 / j4;
                                    int i3 = (int) (andIncrement2 % j4);
                                    if (iVar4.f88133c != j5) {
                                        try {
                                            i iVarQ2 = bVar.q(j5, iVar4);
                                            if (iVarQ2 == null) {
                                                mVarB = mVar;
                                            } else {
                                                iVar2 = iVarQ2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            mVarB = mVar;
                                            mVarB.C();
                                            throw th;
                                        }
                                    } else {
                                        iVar2 = iVar4;
                                    }
                                    b bVar2 = bVar;
                                    objI2 = bVar2.I(iVar2, i3, andIncrement2, mVar);
                                    bVar = bVar2;
                                    i iVar5 = iVar2;
                                    mVarB = mVar;
                                    if (objI2 == c.f87759m) {
                                        mVarB.a(iVar5, i3);
                                        break;
                                    }
                                    if (objI2 == c.o) {
                                        if (andIncrement2 < bVar.u()) {
                                            iVar5.a();
                                        }
                                        iVar4 = iVar5;
                                    } else {
                                        if (objI2 == c.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        iVar5.a();
                                        if (function1 != null) {
                                            bufferedChannel$bindCancellationFun$2 = new BufferedChannel$bindCancellationFun$2(bVar);
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    mVarB = mVar;
                                    th = th;
                                    mVarB.C();
                                    throw th;
                                }
                            }
                        } else {
                            iVar.a();
                            if (function1 != null) {
                                bufferedChannel$bindCancellationFun$2 = new BufferedChannel$bindCancellationFun$2(bVar);
                            }
                        }
                        mVarB.m(objI2, bufferedChannel$bindCancellationFun$2);
                        break;
                    }
                    mVarB.a(iVar, i2);
                    Object objS = mVarB.s();
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return objS;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable thS = this.s();
        int i4 = s.f88134a;
        throw thS;
    }

    public final i m(long j2) {
        Object objB;
        long j3;
        Object obj = f87743j.get(this);
        i iVar = (i) f87741h.get(this);
        if (iVar.f88133c > ((i) obj).f88133c) {
            obj = iVar;
        }
        i iVar2 = (i) f87742i.get(this);
        if (iVar2.f88133c > ((i) obj).f88133c) {
            obj = iVar2;
        }
        kotlinx.coroutines.internal.c cVar = (kotlinx.coroutines.internal.c) obj;
        loop0: while (true) {
            cVar.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.c.f88102a;
            Object obj2 = atomicReferenceFieldUpdater.get(cVar);
            objB = null;
            com.google.android.play.core.appupdate.internal.l lVar = kotlinx.coroutines.internal.b.f88101a;
            if (obj2 == lVar) {
                break;
            }
            kotlinx.coroutines.internal.c cVar2 = (kotlinx.coroutines.internal.c) obj2;
            if (cVar2 == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(cVar, null, lVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(cVar) == null);
            } else {
                cVar = cVar2;
            }
        }
        i iVar3 = (i) cVar;
        if (z()) {
            i iVar4 = iVar3;
            loop2: while (true) {
                int i2 = c.b - 1;
                while (true) {
                    if (-1 < i2) {
                        j3 = (iVar4.f88133c * ((long) c.b)) + ((long) i2);
                        if (j3 >= f87738e.get(this)) {
                            while (true) {
                                Object objL = iVar4.l(i2);
                                if (objL != null && objL != c.f87751e) {
                                    if (objL != c.f87750d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (iVar4.k(i2, objL, c.f87758l)) {
                                    iVar4.i();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        iVar4 = (i) ((kotlinx.coroutines.internal.c) kotlinx.coroutines.internal.c.b.get(iVar4));
                        if (iVar4 == null) {
                        }
                    }
                    j3 = -1;
                    break;
                }
            }
            if (j3 != -1) {
                o(j3);
            }
        }
        loop5: for (i iVar5 = iVar3; iVar5 != null; iVar5 = (i) ((kotlinx.coroutines.internal.c) kotlinx.coroutines.internal.c.b.get(iVar5))) {
            for (int i3 = c.b - 1; -1 < i3; i3--) {
                if ((iVar5.f88133c * ((long) c.b)) + ((long) i3) < j2) {
                    break loop5;
                }
                while (true) {
                    Object objL2 = iVar5.l(i3);
                    if (objL2 != null && objL2 != c.f87751e) {
                        if (!(objL2 instanceof q)) {
                            if (!(objL2 instanceof e2)) {
                                break;
                            }
                            if (iVar5.k(i3, objL2, c.f87758l)) {
                                objB = kotlinx.coroutines.internal.b.b(objB, objL2);
                                iVar5.m(i3, true);
                                break;
                            }
                        } else {
                            if (iVar5.k(i3, objL2, c.f87758l)) {
                                objB = kotlinx.coroutines.internal.b.b(objB, ((q) objL2).f87768a);
                                iVar5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (iVar5.k(i3, objL2, c.f87758l)) {
                            iVar5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                F((e2) objB, true);
                return iVar3;
            }
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                F((e2) arrayList.get(size), true);
            }
        }
        return iVar3;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0159  */
    /* JADX WARN: Code duplicated, block: B:88:0x015d A[RETURN] */
    @Override // kotlinx.coroutines.channels.p
    public Object n(Object obj, kotlin.coroutines.d dVar) {
        Object objS;
        CoroutineSingletons coroutineSingletons;
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f87741h;
        i iVar = (i) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f87737d;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zW = w(andIncrement, false);
            int i2 = c.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (iVar.f88133c != j4) {
                i iVarA = a(this, j4, iVar);
                if (iVarA != null) {
                    iVar = iVarA;
                } else if (zW) {
                    Object objC = C(obj, dVar);
                    if (objC != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objC;
                }
            }
            int iC = c(this, iVar, i3, obj, j2, null, zW);
            if (iC == 0) {
                iVar.a();
                break;
            }
            if (iC != 1) {
                if (iC == 2) {
                    if (!zW) {
                        break;
                    }
                    iVar.i();
                    Object objC2 = C(obj, dVar);
                    if (objC2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objC2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f87738e;
                if (iC == 3) {
                    kotlinx.coroutines.m mVarB = f0.b(kotlin.coroutines.intrinsics.a.c(dVar));
                    try {
                        int iC2 = c(this, iVar, i3, obj, j2, mVarB, false);
                        if (iC2 == 0) {
                            iVar.a();
                            kotlin.k kVar = Result.b;
                        } else {
                            if (iC2 != 1) {
                                if (iC2 != 2) {
                                    if (iC2 != 4) {
                                        String str = "unexpected";
                                        if (iC2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        iVar.a();
                                        i iVar2 = (i) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j5 = andIncrement2 & 1152921504606846975L;
                                            boolean zW2 = w(andIncrement2, false);
                                            int i4 = c.b;
                                            str = str;
                                            long j6 = i4;
                                            long j7 = j5 / j6;
                                            int i5 = (int) (j5 % j6);
                                            atomicLongFieldUpdater2 = atomicLongFieldUpdater2;
                                            if (iVar2.f88133c != j7) {
                                                i iVarA2 = a(this, j7, iVar2);
                                                if (iVarA2 != null) {
                                                    iVar2 = iVarA2;
                                                } else if (zW2) {
                                                    b(this, obj, mVarB);
                                                    break;
                                                }
                                            }
                                            obj2 = obj;
                                            int iC3 = c(this, iVar2, i5, obj2, j5, mVarB, zW2);
                                            if (iC3 == 0) {
                                                iVar2.a();
                                                kotlin.k kVar2 = Result.b;
                                            } else if (iC3 == 1) {
                                                kotlin.k kVar3 = Result.b;
                                            } else if (iC3 == 2) {
                                                if (!zW2) {
                                                    mVarB.a(iVar2, i5 + i4);
                                                    break;
                                                }
                                                iVar2.i();
                                            } else {
                                                if (iC3 == 3) {
                                                    throw new IllegalStateException(str);
                                                }
                                                if (iC3 != 4) {
                                                    if (iC3 == 5) {
                                                        iVar2.a();
                                                    }
                                                } else if (j5 < atomicLongFieldUpdater2.get(this)) {
                                                    iVar2.a();
                                                }
                                            }
                                        }
                                    } else {
                                        obj2 = obj;
                                        if (j2 < atomicLongFieldUpdater2.get(this)) {
                                            iVar.a();
                                        }
                                    }
                                    b(this, obj2, mVarB);
                                    break;
                                } else {
                                    mVarB.a(iVar, i3 + i2);
                                }
                                objS = mVarB.s();
                                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (objS != coroutineSingletons) {
                                    objS = Unit.f87273a;
                                }
                                if (objS == coroutineSingletons) {
                                    break;
                                }
                                return objS;
                            }
                            kotlin.k kVar4 = Result.b;
                        }
                        mVarB.resumeWith(Unit.f87273a);
                        objS = mVarB.s();
                        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objS != coroutineSingletons) {
                            objS = Unit.f87273a;
                        }
                        if (objS == coroutineSingletons) {
                            break;
                        }
                        return objS;
                    } catch (Throwable th) {
                        mVarB.C();
                        throw th;
                    }
                }
                if (iC == 4) {
                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                        iVar.a();
                    }
                    Object objC3 = C(obj, dVar);
                    if (objC3 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objC3;
                }
                if (iC == 5) {
                    iVar.a();
                }
            } else {
                break;
            }
        }
        return Unit.f87273a;
    }

    public final void o(long j2) {
        UndeliveredElementException undeliveredElementExceptionO;
        i iVar = (i) f87742i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f87738e;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.f87746a) + j3, f87739f.get(this))) {
                return;
            }
            this = this;
            if (atomicLongFieldUpdater.compareAndSet(this, j3, 1 + j3)) {
                long j4 = c.b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (iVar.f88133c != j5) {
                    i iVarQ = this.q(j5, iVar);
                    if (iVarQ != null) {
                        iVar = iVarQ;
                    }
                }
                i iVar2 = iVar;
                Object objI = this.I(iVar2, i2, j3, null);
                if (objI != c.o) {
                    iVar2.a();
                    Function1 function1 = this.b;
                    if (function1 != null && (undeliveredElementExceptionO = coil3.svg.internal.a.o(function1, objI, null)) != null) {
                        throw undeliveredElementExceptionO;
                    }
                } else if (j3 < this.u()) {
                    iVar2.a();
                }
                iVar = iVar2;
            }
        }
    }

    public final void p() {
        Object objA;
        if (A()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f87743j;
        i iVar = (i) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f87739f.getAndIncrement(this);
            long j2 = andIncrement / ((long) c.b);
            if (u() <= andIncrement) {
                if (iVar.f88133c < j2 && iVar.c() != null) {
                    B(j2, iVar);
                }
                v(this);
                return;
            }
            if (iVar.f88133c != j2) {
                BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.b;
                while (true) {
                    objA = kotlinx.coroutines.internal.b.a(iVar, j2, bufferedChannelKt$createSegmentFunction$1);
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
                            if (in.swiggy.android.widget.deal.and.offer.compose.kit.b.k(atomicReferenceFieldUpdater, this, rVar, rVarB)) {
                                if (!rVar.f()) {
                                    break;
                                }
                                rVar.e();
                                break;
                            } else if (rVarB.f()) {
                                rVarB.e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                i iVar2 = null;
                if (kotlinx.coroutines.internal.f.c(objA)) {
                    y();
                    B(j2, iVar);
                    v(this);
                } else {
                    i iVar3 = (i) kotlinx.coroutines.internal.f.b(objA);
                    long j3 = iVar3.f88133c;
                    if (j3 > j2) {
                        long j4 = j3 * ((long) c.b);
                        if (f87739f.compareAndSet(this, 1 + andIncrement, j4)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f87740g;
                            if ((atomicLongFieldUpdater.addAndGet(this, j4 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            v(this);
                        }
                    } else {
                        iVar2 = iVar3;
                    }
                }
                if (iVar2 == null) {
                    continue;
                } else {
                    iVar = iVar2;
                }
            }
            int i2 = (int) (andIncrement % ((long) c.b));
            Object objL = iVar.l(i2);
            boolean z = objL instanceof e2;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f87738e;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !iVar.k(i2, objL, c.f87753g)) {
                while (true) {
                    Object objL2 = iVar.l(i2);
                    if (objL2 instanceof e2) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (iVar.k(i2, objL2, new q((e2) objL2))) {
                                v(this);
                                return;
                            }
                        } else if (iVar.k(i2, objL2, c.f87753g)) {
                            if (!H(objL2, iVar, i2)) {
                                iVar.o(i2, c.f87756j);
                                iVar.i();
                                break;
                            } else {
                                iVar.o(i2, c.f87750d);
                                v(this);
                                return;
                            }
                        }
                    } else {
                        if (objL2 == c.f87756j) {
                            break;
                        }
                        if (objL2 == null) {
                            if (iVar.k(i2, objL2, c.f87751e)) {
                                v(this);
                                return;
                            }
                        } else if (objL2 == c.f87750d || objL2 == c.f87754h || objL2 == c.f87755i || objL2 == c.f87757k || objL2 == c.f87758l) {
                            v(this);
                            return;
                        } else if (objL2 != c.f87752f) {
                            com.google.gson.internal.c.j(objL2, "Unexpected cell state: ");
                            return;
                        }
                    }
                }
                v(this);
            } else if (H(objL, iVar, i2)) {
                iVar.o(i2, c.f87750d);
                v(this);
                return;
            } else {
                iVar.o(i2, c.f87756j);
                iVar.i();
                v(this);
            }
        }
    }

    public final i q(long j2, i iVar) {
        Object objA;
        b bVar;
        i iVar2 = c.f87748a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.b;
        loop0: while (true) {
            objA = kotlinx.coroutines.internal.b.a(iVar, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!kotlinx.coroutines.internal.f.c(objA)) {
                r rVarB = kotlinx.coroutines.internal.f.b(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f87742i;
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
        if (kotlinx.coroutines.internal.f.c(objA)) {
            y();
            if (iVar.f88133c * ((long) c.b) < u()) {
                iVar.a();
                return null;
            }
        } else {
            i iVar3 = (i) kotlinx.coroutines.internal.f.b(objA);
            long j3 = iVar3.f88133c;
            if (!A() && j2 <= f87739f.get(this) / ((long) c.b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f87743j;
                    r rVar2 = (r) atomicReferenceFieldUpdater2.get(this);
                    if (rVar2.f88133c >= j3 || !iVar3.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, rVar2, iVar3)) {
                            if (!rVar2.f()) {
                                break loop3;
                            }
                            rVar2.e();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == rVar2);
                    if (iVar3.f()) {
                        iVar3.e();
                    }
                }
            }
            if (j3 <= j2) {
                return iVar3;
            }
            long j4 = j3 * ((long) c.b);
            while (true) {
                long j5 = f87738e.get(this);
                if (j5 >= j4) {
                    bVar = this;
                    break;
                }
                bVar = this;
                if (f87738e.compareAndSet(bVar, j5, j4)) {
                    break;
                }
                this = bVar;
            }
            if (j3 * ((long) c.b) < bVar.u()) {
                iVar3.a();
            }
        }
        return null;
    }

    public final Throwable r() {
        return (Throwable) f87744k.get(this);
    }

    public final Throwable s() {
        Throwable thR = r();
        return thR == null ? new ClosedReceiveChannelException() : thR;
    }

    public final Throwable t() {
        Throwable thR = r();
        return thR == null ? new ClosedSendChannelException("Channel was closed") : thR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (f87737d.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f87746a + ',');
        sb.append("data=[");
        int i3 = 0;
        List listJ = a0.j(f87742i.get(this), f87741h.get(this), f87743j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            if (((i) obj) != c.f87748a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            retrofit2.b.a();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((i) next).f88133c;
            do {
                Object next2 = it.next();
                long j3 = ((i) next2).f88133c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        i iVar = (i) next;
        long j4 = f87738e.get(this);
        long jU = u();
        loop2: while (true) {
            int i4 = c.b;
            for (int i5 = i3; i5 < i4; i5++) {
                long j5 = (iVar.f88133c * ((long) c.b)) + ((long) i5);
                if (j5 >= jU && j5 >= j4) {
                    break loop2;
                }
                Object objL = iVar.l(i5);
                Object obj2 = iVar.f87764f.get(i5 * 2);
                if (objL instanceof kotlinx.coroutines.l) {
                    string = (jU > j5 || j5 >= j4) ? (j4 > j5 || j5 >= jU) ? "cont" : "send" : "receive";
                } else if (objL instanceof kotlinx.coroutines.selects.e) {
                    string = (jU > j5 || j5 >= j4) ? (j4 > j5 || j5 >= jU) ? "select" : "onSend" : "onReceive";
                } else if (objL instanceof o) {
                    string = "receiveCatching";
                } else if (objL instanceof q) {
                    string = "EB(" + objL + ')';
                } else if (Intrinsics.e(objL, c.f87752f) || Intrinsics.e(objL, c.f87753g)) {
                    string = "resuming_sender";
                } else {
                    if (objL != null && !objL.equals(c.f87751e) && !objL.equals(c.f87755i) && !objL.equals(c.f87754h) && !objL.equals(c.f87757k) && !objL.equals(c.f87756j) && !objL.equals(c.f87758l)) {
                        string = objL.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            iVar = (i) iVar.c();
            if (iVar == null) {
                break;
            }
            i3 = 0;
        }
        if (b0.G(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    public final long u() {
        return f87737d.get(this) & 1152921504606846975L;
    }

    public final boolean w(long j2, boolean z) {
        boolean z2;
        boolean z3;
        b bVar = this;
        int i2 = (int) (j2 >> 60);
        if (i2 != 0) {
            boolean z4 = true;
            if (i2 != 1) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = f87738e;
                if (i2 == 2) {
                    z2 = true;
                    bVar.m(j2 & 1152921504606846975L);
                    if (z) {
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f87742i;
                            i iVarQ = (i) atomicReferenceFieldUpdater.get(bVar);
                            long j3 = atomicLongFieldUpdater.get(bVar);
                            if (bVar.u() <= j3) {
                                break;
                            }
                            long j4 = c.b;
                            long j5 = j3 / j4;
                            if (iVarQ.f88133c != j5 && (iVarQ = bVar.q(j5, iVarQ)) == null) {
                                if (((i) atomicReferenceFieldUpdater.get(bVar)).f88133c < j5) {
                                    break;
                                }
                            } else {
                                iVarQ.a();
                                int i3 = (int) (j3 % j4);
                                while (true) {
                                    Object objL = iVarQ.l(i3);
                                    if (objL != null && objL != c.f87751e) {
                                        if (objL != c.f87750d && (objL == c.f87756j || objL == c.f87758l || objL == c.f87755i || objL == c.f87754h || (objL != c.f87753g && (objL == c.f87752f || j3 != atomicLongFieldUpdater.get(bVar))))) {
                                            break;
                                            break;
                                            break;
                                            break;
                                            break;
                                            break;
                                        }
                                    } else {
                                        if (iVarQ.k(i3, objL, c.f87754h)) {
                                            bVar.p();
                                            break;
                                        }
                                        bVar = this;
                                    }
                                }
                                f87738e.compareAndSet(bVar, j3, 1 + j3);
                                bVar = this;
                            }
                        }
                    }
                } else {
                    if (i2 != 3) {
                        androidx.work.impl.model.p.g(androidx.camera.camera2.internal.l.i(i2, "unexpected close status: "));
                        return false;
                    }
                    i iVarM = bVar.m(j2 & 1152921504606846975L);
                    UndeliveredElementException undeliveredElementExceptionO = null;
                    Object objB = null;
                    loop0: while (true) {
                        AtomicReferenceArray atomicReferenceArray = iVarM.f87764f;
                        int i4 = c.b - (z4 ? 1 : 0);
                        while (true) {
                            if (-1 < i4) {
                                long j6 = (iVarM.f88133c * ((long) c.b)) + ((long) i4);
                                while (true) {
                                    Object objL2 = iVarM.l(i4);
                                    if (objL2 != c.f87755i) {
                                        com.google.android.play.core.appupdate.internal.l lVar = c.f87750d;
                                        Function1 function1 = bVar.b;
                                        if (objL2 == lVar) {
                                            if (j6 >= atomicLongFieldUpdater.get(bVar)) {
                                                if (iVarM.k(i4, objL2, c.f87758l)) {
                                                    if (function1 != null) {
                                                        undeliveredElementExceptionO = coil3.svg.internal.a.o(function1, atomicReferenceArray.get(i4 * 2), undeliveredElementExceptionO);
                                                    }
                                                    iVarM.n(i4, null);
                                                    iVarM.i();
                                                    z3 = z4 ? 1 : 0;
                                                    i4--;
                                                    z4 = z3;
                                                }
                                            }
                                        } else if (objL2 == c.f87751e || objL2 == null) {
                                            z3 = z4 ? 1 : 0;
                                            if (iVarM.k(i4, objL2, c.f87758l)) {
                                                iVarM.i();
                                                i4--;
                                                z4 = z3;
                                            }
                                            z4 = z3;
                                        } else if (!(objL2 instanceof e2) && !(objL2 instanceof q)) {
                                            com.google.android.play.core.appupdate.internal.l lVar2 = c.f87753g;
                                            if (objL2 != lVar2 && objL2 != c.f87752f) {
                                                if (objL2 != lVar2) {
                                                    z3 = z4 ? 1 : 0;
                                                    i4--;
                                                    z4 = z3;
                                                }
                                            }
                                        } else if (j6 >= atomicLongFieldUpdater.get(bVar)) {
                                            e2 e2Var = objL2 instanceof q ? ((q) objL2).f87768a : (e2) objL2;
                                            z3 = z4 ? 1 : 0;
                                            if (iVarM.k(i4, objL2, c.f87758l)) {
                                                if (function1 != null) {
                                                    undeliveredElementExceptionO = coil3.svg.internal.a.o(function1, atomicReferenceArray.get(i4 * 2), undeliveredElementExceptionO);
                                                }
                                                objB = kotlinx.coroutines.internal.b.b(objB, e2Var);
                                                iVarM.n(i4, null);
                                                iVarM.i();
                                                i4--;
                                                z4 = z3;
                                            }
                                            z4 = z3;
                                        }
                                    }
                                    z2 = z4 ? 1 : 0;
                                    break loop0;
                                }
                            }
                            z2 = z4;
                            iVarM = (i) ((kotlinx.coroutines.internal.c) kotlinx.coroutines.internal.c.b.get(iVarM));
                            if (iVarM == null) {
                                break;
                            }
                            z4 = z2 ? 1 : 0;
                        }
                    }
                    if (objB != null) {
                        if (objB instanceof ArrayList) {
                            ArrayList arrayList = (ArrayList) objB;
                            for (int size = arrayList.size() - 1; -1 < size; size--) {
                                bVar.F((e2) arrayList.get(size), false);
                            }
                        } else {
                            bVar.F((e2) objB, false);
                        }
                    }
                    if (undeliveredElementExceptionO != null) {
                        throw undeliveredElementExceptionO;
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final boolean x() {
        return w(f87737d.get(this), true);
    }

    public final boolean y() {
        return w(f87737d.get(this), false);
    }

    public boolean z() {
        return false;
    }
}
