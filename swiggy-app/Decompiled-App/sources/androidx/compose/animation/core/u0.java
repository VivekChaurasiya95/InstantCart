package androidx.compose.animation.core;

import androidx.compose.runtime.q2;
import androidx.compose.runtime.w2;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends v1 {
    public static final k t = new k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    public static final k u = new k(1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q1 f2677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.activity.e f2679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.compose.runtime.snapshots.v f2680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q2 f2681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public kotlinx.coroutines.m f2682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f2683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p0 f2684m;
    public long n;
    public final androidx.collection.l0 o;
    public t0 p;
    public final s0 q;
    public float r;
    public final s0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.animation.core.s0] */
    /* JADX WARN: Type inference failed for: r4v8, types: [androidx.compose.animation.core.s0] */
    public u0(Object obj) {
        super(0);
        final int i2 = 0;
        this.f2674c = androidx.compose.runtime.t.p(obj);
        this.f2675d = androidx.compose.runtime.t.p(obj);
        this.f2676e = obj;
        this.f2679h = new androidx.activity.e(this, 2);
        this.f2681j = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f2683l = kotlinx.coroutines.sync.d.a();
        this.f2684m = new p0();
        this.n = Long.MIN_VALUE;
        this.o = new androidx.collection.l0();
        this.q = new Function1(this) { // from class: androidx.compose.animation.core.s0
            public final /* synthetic */ u0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = i2;
                u0 u0Var = this.b;
                Long l2 = (Long) obj2;
                switch (i3) {
                    case 0:
                        u0Var.n = l2.longValue();
                        break;
                    default:
                        long jLongValue = l2.longValue();
                        long j2 = jLongValue - u0Var.n;
                        u0Var.n = jLongValue;
                        long jC = kotlin.math.c.c(j2 / ((double) u0Var.r));
                        androidx.collection.l0 l0Var = u0Var.o;
                        if (l0Var.i()) {
                            Object[] objArr = l0Var.f2162a;
                            int i4 = l0Var.b;
                            int i5 = 0;
                            for (int i6 = 0; i6 < i4; i6++) {
                                t0 t0Var = (t0) objArr[i6];
                                u0.D(t0Var, jC);
                                t0Var.f2666c = true;
                            }
                            q1 q1Var = u0Var.f2677f;
                            if (q1Var != null) {
                                q1Var.o();
                            }
                            int i7 = l0Var.b;
                            Object[] objArr2 = l0Var.f2162a;
                            IntRange intRangeK = kotlin.ranges.r.k(0, i7);
                            int i8 = intRangeK.f87487a;
                            int i9 = intRangeK.b;
                            if (i8 <= i9) {
                                while (true) {
                                    objArr2[i8 - i5] = objArr2[i8];
                                    if (((t0) objArr2[i8]).f2666c) {
                                        i5++;
                                    }
                                    if (i8 != i9) {
                                        i8++;
                                    }
                                }
                            }
                            kotlin.collections.u.l(i7 - i5, i7, null, objArr2);
                            l0Var.b -= i5;
                        }
                        t0 t0Var2 = u0Var.p;
                        if (t0Var2 != null) {
                            t0Var2.f2670g = u0Var.f2678g;
                            u0.D(t0Var2, jC);
                            u0Var.G(t0Var2.f2667d);
                            if (t0Var2.f2667d == 1.0f) {
                                u0Var.p = null;
                            }
                            u0Var.F();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i3 = 1;
        this.s = new Function1(this) { // from class: androidx.compose.animation.core.s0
            public final /* synthetic */ u0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i4 = i3;
                u0 u0Var = this.b;
                Long l2 = (Long) obj2;
                switch (i4) {
                    case 0:
                        u0Var.n = l2.longValue();
                        break;
                    default:
                        long jLongValue = l2.longValue();
                        long j2 = jLongValue - u0Var.n;
                        u0Var.n = jLongValue;
                        long jC = kotlin.math.c.c(j2 / ((double) u0Var.r));
                        androidx.collection.l0 l0Var = u0Var.o;
                        if (l0Var.i()) {
                            Object[] objArr = l0Var.f2162a;
                            int i5 = l0Var.b;
                            int i6 = 0;
                            for (int i7 = 0; i7 < i5; i7++) {
                                t0 t0Var = (t0) objArr[i7];
                                u0.D(t0Var, jC);
                                t0Var.f2666c = true;
                            }
                            q1 q1Var = u0Var.f2677f;
                            if (q1Var != null) {
                                q1Var.o();
                            }
                            int i8 = l0Var.b;
                            Object[] objArr2 = l0Var.f2162a;
                            IntRange intRangeK = kotlin.ranges.r.k(0, i8);
                            int i9 = intRangeK.f87487a;
                            int i10 = intRangeK.b;
                            if (i9 <= i10) {
                                while (true) {
                                    objArr2[i9 - i6] = objArr2[i9];
                                    if (((t0) objArr2[i9]).f2666c) {
                                        i6++;
                                    }
                                    if (i9 != i10) {
                                        i9++;
                                    }
                                }
                            }
                            kotlin.collections.u.l(i8 - i6, i8, null, objArr2);
                            l0Var.b -= i6;
                        }
                        t0 t0Var2 = u0Var.p;
                        if (t0Var2 != null) {
                            t0Var2.f2670g = u0Var.f2678g;
                            u0.D(t0Var2, jC);
                            u0Var.G(t0Var2.f2667d);
                            if (t0Var2.f2667d == 1.0f) {
                                u0Var.p = null;
                            }
                            u0Var.F();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        };
    }

    public static Object B(u0 u0Var, Object obj, kotlin.coroutines.d dVar) {
        q1 q1Var = u0Var.f2677f;
        if (q1Var == null) {
            return Unit.f87273a;
        }
        Object objA = p0.a(u0Var.f2684m, new SeekableTransitionState$animateTo$2(u0Var, q1Var, obj, null), dVar);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }

    public static void D(t0 t0Var, long j2) {
        long j3 = t0Var.f2665a + j2;
        t0Var.f2665a = j3;
        long j4 = t0Var.f2671h;
        if (j3 >= j4) {
            t0Var.f2667d = 1.0f;
            return;
        }
        b2 b2Var = t0Var.b;
        k kVar = t0Var.f2668e;
        if (b2Var == null) {
            float f2 = j3 / j4;
            t0Var.f2667d = (f2 * 1.0f) + ((1.0f - f2) * kVar.a(0));
            return;
        }
        k kVar2 = t0Var.f2669f;
        if (kVar2 == null) {
            kVar2 = t;
        }
        t0Var.f2667d = kotlin.ranges.r.c(((k) b2Var.g(j3, kVar, u, kVar2)).a(0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
    }

    public static final void w(u0 u0Var) {
        q2 q2Var = u0Var.f2681j;
        q1 q1Var = u0Var.f2677f;
        if (q1Var == null) {
            return;
        }
        t0 t0Var = u0Var.p;
        if (t0Var == null) {
            if (u0Var.f2678g <= 0 || q2Var.i() == 1.0f || Intrinsics.e(((w2) u0Var.f2675d).getValue(), ((w2) u0Var.f2674c).getValue())) {
                t0Var = null;
            } else {
                t0Var = new t0();
                t0Var.f2667d = q2Var.i();
                long j2 = u0Var.f2678g;
                t0Var.f2670g = j2;
                t0Var.f2671h = kotlin.math.c.c((1.0d - ((double) q2Var.i())) * j2);
                t0Var.f2668e.e(q2Var.i(), 0);
            }
        }
        if (t0Var != null) {
            t0Var.f2670g = u0Var.f2678g;
            u0Var.o.a(t0Var);
            q1Var.m(t0Var);
        }
        u0Var.p = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object x(u0 u0Var, ContinuationImpl continuationImpl) {
        SeekableTransitionState$runAnimations$1 seekableTransitionState$runAnimations$1;
        androidx.collection.l0 l0Var = u0Var.o;
        if (continuationImpl instanceof SeekableTransitionState$runAnimations$1) {
            seekableTransitionState$runAnimations$1 = (SeekableTransitionState$runAnimations$1) continuationImpl;
            int i2 = seekableTransitionState$runAnimations$1.f2424c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                seekableTransitionState$runAnimations$1.f2424c = i2 - Integer.MIN_VALUE;
            } else {
                seekableTransitionState$runAnimations$1 = new SeekableTransitionState$runAnimations$1(u0Var, continuationImpl);
            }
        } else {
            seekableTransitionState$runAnimations$1 = new SeekableTransitionState$runAnimations$1(u0Var, continuationImpl);
        }
        Object obj = seekableTransitionState$runAnimations$1.f2423a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = seekableTransitionState$runAnimations$1.f2424c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (l0Var.h() && u0Var.p == null) {
                return Unit.f87273a;
            }
            if (r.i(seekableTransitionState$runAnimations$1.getContext()) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                u0Var.C();
                u0Var.n = Long.MIN_VALUE;
                return Unit.f87273a;
            }
            if (u0Var.n == Long.MIN_VALUE) {
                s0 s0Var = u0Var.q;
                seekableTransitionState$runAnimations$1.f2424c = 1;
                if (androidx.compose.runtime.j.m(seekableTransitionState$runAnimations$1.getContext()).v(s0Var, seekableTransitionState$runAnimations$1) != obj2) {
                }
            }
            return obj2;
        }
        if (i3 != 1 && i3 != 2) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        do {
            if (!l0Var.i() && u0Var.p == null) {
                u0Var.n = Long.MIN_VALUE;
                return Unit.f87273a;
            }
            seekableTransitionState$runAnimations$1.f2424c = 2;
        } while (u0Var.A(seekableTransitionState$runAnimations$1) != obj2);
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object y(u0 u0Var, ContinuationImpl continuationImpl) {
        SeekableTransitionState$waitForComposition$1 seekableTransitionState$waitForComposition$1;
        Object value;
        Object obj;
        kotlinx.coroutines.sync.c cVar = u0Var.f2683l;
        if (continuationImpl instanceof SeekableTransitionState$waitForComposition$1) {
            seekableTransitionState$waitForComposition$1 = (SeekableTransitionState$waitForComposition$1) continuationImpl;
            int i2 = seekableTransitionState$waitForComposition$1.f2442d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                seekableTransitionState$waitForComposition$1.f2442d = i2 - Integer.MIN_VALUE;
            } else {
                seekableTransitionState$waitForComposition$1 = new SeekableTransitionState$waitForComposition$1(u0Var, continuationImpl);
            }
        } else {
            seekableTransitionState$waitForComposition$1 = new SeekableTransitionState$waitForComposition$1(u0Var, continuationImpl);
        }
        Object obj2 = seekableTransitionState$waitForComposition$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = seekableTransitionState$waitForComposition$1.f2442d;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            value = ((w2) u0Var.f2674c).getValue();
            seekableTransitionState$waitForComposition$1.f2440a = value;
            seekableTransitionState$waitForComposition$1.f2442d = 1;
            if (cVar.a(seekableTransitionState$waitForComposition$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            Object obj3 = seekableTransitionState$waitForComposition$1.f2440a;
            kotlin.l.b(obj2);
            value = obj3;
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = seekableTransitionState$waitForComposition$1.f2440a;
            kotlin.l.b(obj2);
        }
        if (Intrinsics.e(obj2, obj)) {
            return Unit.f87273a;
        }
        u0Var.n = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
        seekableTransitionState$waitForComposition$1.f2440a = value;
        seekableTransitionState$waitForComposition$1.f2442d = 2;
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(seekableTransitionState$waitForComposition$1));
        mVar.t();
        u0Var.f2682k = mVar;
        cVar.e(null);
        Object objS = mVar.s();
        if (objS != coroutineSingletons) {
            obj = value;
            obj2 = objS;
            if (Intrinsics.e(obj2, obj)) {
                return Unit.f87273a;
            }
            u0Var.n = Long.MIN_VALUE;
            throw new CancellationException("targetState while waiting for composition");
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0086, please report this as an issue */
    public static final Object z(u0 u0Var, ContinuationImpl continuationImpl) {
        SeekableTransitionState$waitForCompositionAfterTargetStateChange$1 seekableTransitionState$waitForCompositionAfterTargetStateChange$1;
        Object value;
        Object obj;
        kotlinx.coroutines.sync.c cVar = u0Var.f2683l;
        if (continuationImpl instanceof SeekableTransitionState$waitForCompositionAfterTargetStateChange$1) {
            seekableTransitionState$waitForCompositionAfterTargetStateChange$1 = (SeekableTransitionState$waitForCompositionAfterTargetStateChange$1) continuationImpl;
            int i2 = seekableTransitionState$waitForCompositionAfterTargetStateChange$1.f2445d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                seekableTransitionState$waitForCompositionAfterTargetStateChange$1.f2445d = i2 - Integer.MIN_VALUE;
            } else {
                seekableTransitionState$waitForCompositionAfterTargetStateChange$1 = new SeekableTransitionState$waitForCompositionAfterTargetStateChange$1(u0Var, continuationImpl);
            }
        } else {
            seekableTransitionState$waitForCompositionAfterTargetStateChange$1 = new SeekableTransitionState$waitForCompositionAfterTargetStateChange$1(u0Var, continuationImpl);
        }
        Object obj2 = seekableTransitionState$waitForCompositionAfterTargetStateChange$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = seekableTransitionState$waitForCompositionAfterTargetStateChange$1.f2445d;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            value = ((w2) u0Var.f2674c).getValue();
            seekableTransitionState$waitForCompositionAfterTargetStateChange$1.f2443a = value;
            seekableTransitionState$waitForCompositionAfterTargetStateChange$1.f2445d = 1;
            if (cVar.a(seekableTransitionState$waitForCompositionAfterTargetStateChange$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            Object obj3 = seekableTransitionState$waitForCompositionAfterTargetStateChange$1.f2443a;
            kotlin.l.b(obj2);
            value = obj3;
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = seekableTransitionState$waitForCompositionAfterTargetStateChange$1.f2443a;
            kotlin.l.b(obj2);
        }
        if (!Intrinsics.e(obj2, obj)) {
            u0Var.n = Long.MIN_VALUE;
            throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
        }
        return Unit.f87273a;
        if (!Intrinsics.e(value, u0Var.f2676e)) {
            seekableTransitionState$waitForCompositionAfterTargetStateChange$1.f2443a = value;
            seekableTransitionState$waitForCompositionAfterTargetStateChange$1.f2445d = 2;
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(seekableTransitionState$waitForCompositionAfterTargetStateChange$1));
            mVar.t();
            u0Var.f2682k = mVar;
            cVar.e(null);
            Object objS = mVar.s();
            if (objS != coroutineSingletons) {
                obj = value;
                obj2 = objS;
                if (!Intrinsics.e(obj2, obj)) {
                    u0Var.n = Long.MIN_VALUE;
                    throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
                }
            }
            return coroutineSingletons;
        }
        cVar.e(null);
        return Unit.f87273a;
    }

    public final Object A(ContinuationImpl continuationImpl) {
        float fI = r.i(continuationImpl.getContext());
        if (fI <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            C();
            return Unit.f87273a;
        }
        this.r = fI;
        Object objV = androidx.compose.runtime.j.m(continuationImpl.getContext()).v(this.s, continuationImpl);
        return objV == CoroutineSingletons.COROUTINE_SUSPENDED ? objV : Unit.f87273a;
    }

    public final void C() {
        q1 q1Var = this.f2677f;
        if (q1Var != null) {
            q1Var.c();
        }
        this.o.d();
        if (this.p != null) {
            this.p = null;
            G(1.0f);
            F();
        }
    }

    public final Object E(float f2, Object obj, SuspendLambda suspendLambda) {
        if (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO > f2 || f2 > 1.0f) {
            q0.a("Expecting fraction between 0 and 1. Got " + f2);
        }
        q1 q1Var = this.f2677f;
        if (q1Var == null) {
            return Unit.f87273a;
        }
        Object objA = p0.a(this.f2684m, new SeekableTransitionState$seekTo$3(obj, ((w2) this.f2674c).getValue(), this, q1Var, f2, null), suspendLambda);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }

    public final void F() {
        q1 q1Var = this.f2677f;
        if (q1Var == null) {
            return;
        }
        q1Var.l(kotlin.math.c.c(((double) this.f2681j.i()) * ((Number) q1Var.f2640l.getValue()).longValue()));
    }

    public final void G(float f2) {
        this.f2681j.j(f2);
    }

    public final void H(androidx.compose.runtime.snapshots.v vVar) {
        androidx.activity.f0 f0Var;
        if (Intrinsics.e(this.f2680i, vVar)) {
            return;
        }
        androidx.compose.runtime.snapshots.v vVar2 = this.f2680i;
        if (vVar2 != null) {
            vVar2.b(this);
        }
        androidx.compose.runtime.snapshots.v vVar3 = this.f2680i;
        if (vVar3 != null && (f0Var = vVar3.f6784h) != null) {
            f0Var.d();
        }
        this.f2680i = vVar;
        if (vVar != null) {
            vVar.e();
        }
        androidx.compose.runtime.snapshots.v vVar4 = this.f2680i;
        if (vVar4 != null) {
            vVar4.d(this.f2679h, this, u1.f2685a);
        }
    }

    public final Object I(Object obj, kotlin.coroutines.d dVar) {
        q1 q1Var = this.f2677f;
        if (q1Var == null) {
            return Unit.f87273a;
        }
        if (Intrinsics.e(((w2) this.f2675d).getValue(), obj) && Intrinsics.e(((w2) this.f2674c).getValue(), obj)) {
            return Unit.f87273a;
        }
        Object objA = p0.a(this.f2684m, new SeekableTransitionState$snapTo$2(this, q1Var, obj, null), dVar);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }

    @Override // androidx.compose.animation.core.v1
    public final Object h() {
        return ((w2) this.f2675d).getValue();
    }

    @Override // androidx.compose.animation.core.v1
    public final Object j() {
        return ((w2) this.f2674c).getValue();
    }

    @Override // androidx.compose.animation.core.v1
    public final void n(Object obj) {
        ((w2) this.f2675d).setValue(obj);
    }

    @Override // androidx.compose.animation.core.v1
    public final void r(q1 q1Var) {
        q1 q1Var2 = this.f2677f;
        if (q1Var2 != null && q1Var != q1Var2) {
            q0.b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.f2677f + ", new instance: " + q1Var);
        }
        this.f2677f = q1Var;
    }

    @Override // androidx.compose.animation.core.v1
    public final void s() {
        this.f2677f = null;
        androidx.compose.runtime.snapshots.v vVar = this.f2680i;
        if (vVar != null) {
            vVar.b(this);
        }
    }
}
