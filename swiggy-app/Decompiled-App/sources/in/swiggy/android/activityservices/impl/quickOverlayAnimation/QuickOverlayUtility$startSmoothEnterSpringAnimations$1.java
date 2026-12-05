package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import androidx.cardview.widget.CardView;
import in.swiggy.android.databinding.b2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activityservices.impl.quickOverlayAnimation.QuickOverlayUtility$startSmoothEnterSpringAnimations$1", f = "QuickOverlayUtility.kt", l = {61}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class QuickOverlayUtility$startSmoothEnterSpringAnimations$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29896a;
    public final /* synthetic */ b2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickOverlayUtility$startSmoothEnterSpringAnimations$1(b2 b2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = b2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new QuickOverlayUtility$startSmoothEnterSpringAnimations$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickOverlayUtility$startSmoothEnterSpringAnimations$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29896a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f29896a = 1;
            if (kotlinx.coroutines.n.l(225L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        b2 b2Var = this.b;
        CardView cardView = b2Var.w;
        cardView.animate().scaleX(1.02f).scaleY(1.02f).setInterpolator(new m()).setDuration(150L).withEndAction(new com.moengage.campaigns.core.internal.ulink.d(26, cardView, b2Var)).start();
        return Unit.f87273a;
    }
}
