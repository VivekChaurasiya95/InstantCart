package com.airbnb.lottie.compose;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.q1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2", f = "LottieAnimatable.kt", l = {269}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LottieAnimatableImpl$animate$2 extends SuspendLambda implements Function1<kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14151a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f14154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f14155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f14156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.j f14157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f14158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f14159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f14160k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ LottieCancellationBehavior f14161l;

    /* JADX INFO: renamed from: com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2$1", f = "LottieAnimatable.kt", l = {277}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 9, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14162a;
        public final /* synthetic */ LottieCancellationBehavior b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ g1 f14163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f14164d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f14165e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ f f14166f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LottieCancellationBehavior lottieCancellationBehavior, g1 g1Var, int i2, int i3, f fVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = lottieCancellationBehavior;
            this.f14163c = g1Var;
            this.f14164d = i2;
            this.f14165e = i3;
            this.f14166f = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f14163c, this.f14164d, this.f14165e, this.f14166f, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0025  */
        /* JADX WARN: Code duplicated, block: B:17:0x003c  */
        /* JADX WARN: Code duplicated, block: B:18:0x0046  */
        /* JADX WARN: Code duplicated, block: B:20:0x0059 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x0062  */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r4.f14162a
                r2 = 1
                if (r1 == 0) goto L14
                if (r1 != r2) goto Ld
                kotlin.l.b(r5)
                goto L5a
            Ld:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.e.f(r4)
                r4 = 0
                return r4
            L14:
                kotlin.l.b(r5)
            L17:
                int[] r5 = com.airbnb.lottie.compose.d.f14236a
                com.airbnb.lottie.compose.LottieCancellationBehavior r1 = r4.b
                int r1 = r1.ordinal()
                r5 = r5[r1]
                int r1 = r4.f14164d
                if (r5 != r2) goto L30
                kotlinx.coroutines.g1 r5 = r4.f14163c
                boolean r5 = r5.a()
                if (r5 == 0) goto L2e
                goto L30
            L2e:
                int r1 = r4.f14165e
            L30:
                r4.f14162a = r2
                com.airbnb.lottie.compose.f r5 = r4.f14166f
                r5.getClass()
                r3 = 2147483647(0x7fffffff, float:NaN)
                if (r1 != r3) goto L46
                com.airbnb.lottie.compose.LottieAnimatableImpl$doFrame$2 r3 = new com.airbnb.lottie.compose.LottieAnimatableImpl$doFrame$2
                r3.<init>()
                java.lang.Object r5 = androidx.compose.animation.core.r.k(r3, r4)
                goto L57
            L46:
                com.airbnb.lottie.compose.LottieAnimatableImpl$doFrame$3 r3 = new com.airbnb.lottie.compose.LottieAnimatableImpl$doFrame$3
                r3.<init>()
                kotlin.coroutines.CoroutineContext r5 = r4.getContext()
                androidx.compose.runtime.x0 r5 = androidx.compose.runtime.j.m(r5)
                java.lang.Object r5 = r5.v(r3, r4)
            L57:
                if (r5 != r0) goto L5a
                return r0
            L5a:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 != 0) goto L17
                kotlin.Unit r4 = kotlin.Unit.f87273a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieAnimatableImpl$animate$2(f fVar, int i2, int i3, boolean z, float f2, k kVar, com.airbnb.lottie.j jVar, float f3, boolean z2, boolean z3, LottieCancellationBehavior lottieCancellationBehavior, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.b = fVar;
        this.f14152c = i2;
        this.f14153d = i3;
        this.f14154e = z;
        this.f14155f = f2;
        this.f14156g = kVar;
        this.f14157h = jVar;
        this.f14158i = f3;
        this.f14159j = z2;
        this.f14160k = z3;
        this.f14161l = lottieCancellationBehavior;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        return new LottieAnimatableImpl$animate$2(this.b, this.f14152c, this.f14153d, this.f14154e, this.f14155f, this.f14156g, this.f14157h, this.f14158i, this.f14159j, this.f14160k, this.f14161l, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((LottieAnimatableImpl$animate$2) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineContext coroutineContext;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f14151a;
        f fVar = this.b;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                fVar.l(this.f14152c);
                h1 h1Var = fVar.f14239c;
                int i3 = this.f14153d;
                ((w2) h1Var).setValue(Integer.valueOf(i3));
                ((w2) fVar.f14240d).setValue(Boolean.valueOf(this.f14154e));
                h1 h1Var2 = fVar.f14242f;
                float f2 = this.f14155f;
                ((w2) h1Var2).setValue(Float.valueOf(f2));
                ((w2) fVar.f14241e).setValue(this.f14156g);
                w2 w2Var = (w2) fVar.f14245i;
                com.airbnb.lottie.j jVar = this.f14157h;
                w2Var.setValue(jVar);
                fVar.m(this.f14158i);
                ((w2) fVar.f14243g).setValue(Boolean.valueOf(this.f14159j));
                if (!this.f14160k) {
                    ((w2) fVar.f14248l).setValue(Long.MIN_VALUE);
                }
                if (jVar == null) {
                    f.c(fVar, false);
                    return Unit.f87273a;
                }
                if (Float.isInfinite(f2)) {
                    fVar.m(fVar.g());
                    f.c(fVar, false);
                    fVar.l(i3);
                    return Unit.f87273a;
                }
                f.c(fVar, true);
                int i4 = e.f14237a[this.f14161l.ordinal()];
                if (i4 == 1) {
                    coroutineContext = q1.f88180a;
                } else {
                    if (i4 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    coroutineContext = EmptyCoroutineContext.f87364a;
                }
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f14161l, kotlinx.coroutines.n.r(getContext()), this.f14153d, this.f14152c, this.b, null);
                this.f14151a = 1;
                if (kotlinx.coroutines.n.D(coroutineContext, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            kotlinx.coroutines.n.n(getContext());
            f.c(fVar, false);
            return Unit.f87273a;
        } catch (Throwable th) {
            f.c(fVar, false);
            throw th;
        }
    }
}
