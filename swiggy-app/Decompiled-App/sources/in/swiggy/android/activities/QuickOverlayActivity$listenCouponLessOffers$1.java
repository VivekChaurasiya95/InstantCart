package in.swiggy.android.activities;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import in.swiggy.android.discovery.usecases.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.QuickOverlayActivity$listenCouponLessOffers$1", f = "QuickOverlayActivity.kt", l = {347}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class QuickOverlayActivity$listenCouponLessOffers$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29801a;
    public final /* synthetic */ QuickOverlayActivity b;

    /* JADX INFO: renamed from: in.swiggy.android.activities.QuickOverlayActivity$listenCouponLessOffers$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.QuickOverlayActivity$listenCouponLessOffers$1$1", f = "QuickOverlayActivity.kt", l = {351}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29802a;
        public final /* synthetic */ QuickOverlayActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QuickOverlayActivity quickOverlayActivity, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = quickOverlayActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f29802a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                int i3 = QuickOverlayActivity.L;
                QuickOverlayActivity quickOverlayActivity = this.b;
                kotlinx.coroutines.flow.q0 q0Var = ((h1) ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).G4().get()).f42838j.f39111e;
                androidx.compose.material.k0 k0Var = new androidx.compose.material.k0(quickOverlayActivity, 7);
                this.f29802a = 1;
                if (q0Var.collect(k0Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            androidx.work.impl.model.p.e();
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickOverlayActivity$listenCouponLessOffers$1(QuickOverlayActivity quickOverlayActivity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = quickOverlayActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new QuickOverlayActivity$listenCouponLessOffers$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickOverlayActivity$listenCouponLessOffers$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29801a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Lifecycle.State state = Lifecycle.State.RESUMED;
            QuickOverlayActivity quickOverlayActivity = this.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(quickOverlayActivity, null);
            this.f29801a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(quickOverlayActivity, state, anonymousClass1, this) == coroutineSingletons) {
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
