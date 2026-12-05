package in.swiggy.android.composer.feature.landing.plan.benefittracker;

import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import in.swiggy.android.tejas.feature.restaurant.model.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.landing.plan.benefittracker.BenefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1", f = "BenefitTrackerItemHorizontal.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BenefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f37922a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f37923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f37924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f37925e;

    /* JADX INFO: renamed from: in.swiggy.android.composer.feature.landing.plan.benefittracker.BenefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.landing.plan.benefittracker.BenefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1$1", f = "BenefitTrackerItemHorizontal.kt", l = {56}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37926a;
        public final /* synthetic */ androidx.compose.animation.core.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h1 f37927c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(androidx.compose.animation.core.b bVar, h1 h1Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = bVar;
            this.f37927c = h1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f37927c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f37926a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                Float f2 = new Float(((Number) this.f37927c.getValue()).floatValue());
                w1 w1VarI = androidx.compose.animation.core.c.i(2000, 0, null, 6);
                this.f37926a = 1;
                if (androidx.compose.animation.core.b.c(this.b, f2, w1VarI, null, null, this, 12) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.composer.feature.landing.plan.benefittracker.BenefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.landing.plan.benefittracker.BenefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1$2", f = "BenefitTrackerItemHorizontal.kt", l = {66}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37928a;
        public final /* synthetic */ androidx.compose.animation.core.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h1 f37929c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(androidx.compose.animation.core.b bVar, h1 h1Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = bVar;
            this.f37929c = h1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.b, this.f37929c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f37928a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                Float f2 = new Float(((Number) this.f37929c.getValue()).floatValue());
                w1 w1VarI = androidx.compose.animation.core.c.i(2000, 0, null, 6);
                this.f37928a = 1;
                if (androidx.compose.animation.core.b.c(this.b, f2, w1VarI, null, null, this, 12) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BenefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1(l lVar, d0 d0Var, h1 h1Var, androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f37922a = lVar;
        this.b = d0Var;
        this.f37923c = h1Var;
        this.f37924d = bVar;
        this.f37925e = bVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BenefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1(this.f37922a, this.b, this.f37923c, this.f37924d, this.f37925e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BenefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        l lVar = this.f37922a;
        Float fValueOf = Float.valueOf(lVar.c() / lVar.d());
        h1 h1Var = this.f37923c;
        h1Var.setValue(fValueOf);
        if (lVar.c() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f37924d, h1Var, null);
            d0 d0Var = this.b;
            n.w(d0Var, null, null, anonymousClass1, 3);
            n.w(d0Var, null, null, new AnonymousClass2(this.f37925e, h1Var, null), 3);
        }
        return Unit.f87273a;
    }
}
