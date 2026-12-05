package in.swiggy.android.splashrevamped.helper;

import in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped;
import in.swiggy.android.splashrevamped.view.CorneredIconView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.s;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.splashrevamped.helper.SplashTransitionHelper$transitionToMiddleState$1$2$onTransitionCompleted$2", f = "SplashTransitionHelper.kt", l = {338}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SplashTransitionHelper$transitionToMiddleState$1$2$onTransitionCompleted$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64628a;
    public final /* synthetic */ CorneredIconView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SplashLocationFragmentRevamped f64629c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashTransitionHelper$transitionToMiddleState$1$2$onTransitionCompleted$2(CorneredIconView corneredIconView, SplashLocationFragmentRevamped splashLocationFragmentRevamped, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = corneredIconView;
        this.f64629c = splashLocationFragmentRevamped;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SplashTransitionHelper$transitionToMiddleState$1$2$onTransitionCompleted$2(this.b, this.f64629c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SplashTransitionHelper$transitionToMiddleState$1$2$onTransitionCompleted$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64628a;
        if (i2 == 0) {
            l.b(obj);
            s iconPositionStabilissedDeferred = this.b.getIconPositionStabilissedDeferred();
            this.f64628a = 1;
            if (((t) iconPositionStabilissedDeferred).w(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        ((in.swiggy.android.splashrevamped.viewmodel.a) this.f64629c.u1()).a4();
        return Unit.f87273a;
    }
}
