package androidx.compose.animation.core;

import androidx.compose.runtime.q2;
import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2", f = "Transition.kt", l = {607}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SeekableTransitionState$animateTo$2 extends SuspendLambda implements Function1<kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2415a;
    public final /* synthetic */ q1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u0 f2416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2417d;

    /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1", f = "Transition.kt", l = {2194, 620, 622, 676, 678}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlinx.coroutines.sync.c f2418a;
        public u0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ u0 f2420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f2421e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ q1 f2422f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(u0 u0Var, q1 q1Var, Object obj, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f2420d = u0Var;
            this.f2421e = obj;
            this.f2422f = q1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            Object obj2 = this.f2421e;
            return new AnonymousClass1(this.f2420d, this.f2422f, obj2, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00cc A[PHI: r16
  0x00cc: PHI (r16v6 long) = (r16v4 long), (r16v5 long), (r16v9 long) binds: [B:26:0x0093, B:40:0x00c8, B:13:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:46:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:51:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:80:0x0186 A[PHI: r24
  0x0186: PHI (r24v5 float) = (r24v1 float), (r24v6 float) binds: [B:78:0x0183, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:83:0x0192  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j2;
            kotlinx.coroutines.sync.c cVar;
            u0 u0Var;
            Object objA;
            androidx.compose.runtime.h1 h1Var;
            q2 q2Var;
            float f2;
            t0 t0Var;
            float f3;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f2419c;
            Object obj2 = this.f2421e;
            u0 u0Var2 = this.f2420d;
            try {
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    Object value = ((w2) u0Var2.f2674c).getValue();
                    if (Intrinsics.e(obj2, value)) {
                        j2 = Long.MIN_VALUE;
                    } else {
                        u0.w(u0Var2);
                        u0Var2.G(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        j2 = Long.MIN_VALUE;
                        q1 q1Var = this.f2422f;
                        q1Var.p(obj2);
                        q1Var.n(0L);
                        u0Var2.n(value);
                        ((w2) u0Var2.f2674c).setValue(obj2);
                    }
                    kotlinx.coroutines.sync.c cVar2 = u0Var2.f2683l;
                    this.f2418a = cVar2;
                    this.b = u0Var2;
                    this.f2419c = 1;
                    if (cVar2.a(this) != coroutineSingletons) {
                        cVar = cVar2;
                        u0Var = u0Var2;
                    }
                    return coroutineSingletons;
                }
                if (i2 == 1) {
                    u0Var = this.b;
                    cVar = this.f2418a;
                    kotlin.l.b(obj);
                    j2 = Long.MIN_VALUE;
                } else {
                    if (i2 == 2) {
                        kotlin.l.b(obj);
                        j2 = Long.MIN_VALUE;
                        this.f2419c = 3;
                        if (u0.z(u0Var2, this) != coroutineSingletons) {
                            h1Var = u0Var2.f2675d;
                            q2Var = u0Var2.f2681j;
                            if (!Intrinsics.e(((w2) h1Var).getValue(), obj2)) {
                                if (q2Var.i() < 1.0f) {
                                    f2 = 0.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                this.f2418a = null;
                                this.b = null;
                                this.f2419c = 4;
                                if (u0.x(u0Var2, this) != coroutineSingletons) {
                                    u0Var2.n(obj2);
                                    this.f2419c = 5;
                                    if (u0.y(u0Var2, this) != coroutineSingletons) {
                                        f3 = f2;
                                    }
                                }
                            }
                            return Unit.f87273a;
                        }
                        return coroutineSingletons;
                    }
                    if (i2 == 3) {
                        kotlin.l.b(obj);
                        j2 = Long.MIN_VALUE;
                        h1Var = u0Var2.f2675d;
                        q2Var = u0Var2.f2681j;
                        if (!Intrinsics.e(((w2) h1Var).getValue(), obj2)) {
                            if (q2Var.i() < 1.0f || ((t0Var = u0Var2.p) != null && Intrinsics.e(null, t0Var.b))) {
                                f2 = 0.0f;
                            } else {
                                b2 b2Var = t0Var != null ? t0Var.b : null;
                                k kVar = u0.t;
                                if (b2Var != null) {
                                    long j3 = t0Var.f2665a;
                                    k kVar2 = t0Var.f2668e;
                                    f2 = 0.0f;
                                    k kVar3 = t0Var.f2669f;
                                    kVar = (k) b2Var.f(j3, kVar2, u0.u, kVar3 == null ? kVar : kVar3);
                                } else {
                                    f2 = 0.0f;
                                    if (t0Var != null && t0Var.f2665a != 0) {
                                        long j4 = t0Var.f2670g;
                                        if (j4 == j2) {
                                            j4 = u0Var2.f2678g;
                                        }
                                        float f4 = j4 / 1.0E9f;
                                        if (f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                            kVar = new k(1.0f / f4);
                                        }
                                    }
                                }
                                if (t0Var == null) {
                                    t0Var = new t0();
                                }
                                k kVar4 = t0Var.f2668e;
                                t0Var.b = null;
                                t0Var.f2666c = false;
                                t0Var.f2667d = q2Var.i();
                                kVar4.e(q2Var.i(), 0);
                                long j5 = u0Var2.f2678g;
                                t0Var.f2670g = j5;
                                t0Var.f2665a = 0L;
                                t0Var.f2669f = kVar;
                                t0Var.f2671h = kotlin.math.c.c((1.0d - ((double) q2Var.i())) * j5);
                                u0Var2.p = t0Var;
                            }
                            this.f2418a = null;
                            this.b = null;
                            this.f2419c = 4;
                            if (u0.x(u0Var2, this) != coroutineSingletons) {
                                u0Var2.n(obj2);
                                this.f2419c = 5;
                                if (u0.y(u0Var2, this) != coroutineSingletons) {
                                    f3 = f2;
                                }
                            }
                            return coroutineSingletons;
                        }
                        return Unit.f87273a;
                    }
                    if (i2 == 4) {
                        kotlin.l.b(obj);
                        f2 = 0.0f;
                        u0Var2.n(obj2);
                        this.f2419c = 5;
                        if (u0.y(u0Var2, this) != coroutineSingletons) {
                            f3 = f2;
                        }
                        return coroutineSingletons;
                    }
                    if (i2 != 5) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                    f3 = 0.0f;
                }
                u0Var2.G(f3);
                return Unit.f87273a;
                Object obj3 = u0Var.f2676e;
                cVar.e(null);
                if (Intrinsics.e(obj2, obj3)) {
                    h1Var = u0Var2.f2675d;
                    q2Var = u0Var2.f2681j;
                    if (!Intrinsics.e(((w2) h1Var).getValue(), obj2)) {
                        if (q2Var.i() < 1.0f) {
                            f2 = 0.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        this.f2418a = null;
                        this.b = null;
                        this.f2419c = 4;
                        if (u0.x(u0Var2, this) != coroutineSingletons) {
                            u0Var2.n(obj2);
                            this.f2419c = 5;
                            if (u0.y(u0Var2, this) != coroutineSingletons) {
                                f3 = f2;
                                u0Var2.G(f3);
                            }
                        }
                    }
                    return Unit.f87273a;
                }
                this.f2418a = null;
                this.b = null;
                this.f2419c = 2;
                if (u0Var2.n == j2) {
                    objA = androidx.compose.runtime.j.m(getContext()).v(u0Var2.q, this);
                    if (objA != coroutineSingletons) {
                        objA = Unit.f87273a;
                    }
                } else {
                    objA = u0Var2.A(this);
                    if (objA != coroutineSingletons) {
                        objA = Unit.f87273a;
                    }
                }
                if (objA != coroutineSingletons) {
                    this.f2419c = 3;
                    if (u0.z(u0Var2, this) != coroutineSingletons) {
                        h1Var = u0Var2.f2675d;
                        q2Var = u0Var2.f2681j;
                        if (!Intrinsics.e(((w2) h1Var).getValue(), obj2)) {
                            if (q2Var.i() < 1.0f) {
                                f2 = 0.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            this.f2418a = null;
                            this.b = null;
                            this.f2419c = 4;
                            if (u0.x(u0Var2, this) != coroutineSingletons) {
                                u0Var2.n(obj2);
                                this.f2419c = 5;
                                if (u0.y(u0Var2, this) != coroutineSingletons) {
                                    f3 = f2;
                                    u0Var2.G(f3);
                                }
                            }
                        }
                        return Unit.f87273a;
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th) {
                cVar.e(null);
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekableTransitionState$animateTo$2(u0 u0Var, q1 q1Var, Object obj, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.b = q1Var;
        this.f2416c = u0Var;
        this.f2417d = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        return new SeekableTransitionState$animateTo$2(this.f2416c, this.b, this.f2417d, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((SeekableTransitionState$animateTo$2) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f2415a;
        q1 q1Var = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f2416c, q1Var, this.f2417d, null);
            this.f2415a = 1;
            if (kotlinx.coroutines.n.k(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        q1Var.i();
        return Unit.f87273a;
    }
}
