package in.swiggy.android.doeventdetail.ui;

import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.payu.threedsui.constants.UIConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.doeventdetail.ui.EventsDetailFragment$changeVisibilityOfTransitionPlaceholderViews$1", f = "EventsDetailFragment.kt", l = {185}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class EventsDetailFragment$changeVisibilityOfTransitionPlaceholderViews$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47046a;
    public final /* synthetic */ EventsDetailFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventsDetailFragment$changeVisibilityOfTransitionPlaceholderViews$1(EventsDetailFragment eventsDetailFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eventsDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new EventsDetailFragment$changeVisibilityOfTransitionPlaceholderViews$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EventsDetailFragment$changeVisibilityOfTransitionPlaceholderViews$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47046a;
        if (i2 == 0) {
            l.b(obj);
            this.f47046a = 1;
            if (n.l(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        EventsDetailFragment eventsDetailFragment = this.b;
        AppCompatImageView appCompatImageView = ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1()).C;
        appCompatImageView.getClass();
        androidx.work.impl.utils.a.f(appCompatImageView, false);
        ShimmerFrameLayout shimmerFrameLayout = ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1()).y;
        shimmerFrameLayout.getClass();
        androidx.work.impl.utils.a.f(shimmerFrameLayout, false);
        ShimmerFrameLayout shimmerFrameLayout2 = ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1()).z;
        shimmerFrameLayout2.getClass();
        androidx.work.impl.utils.a.f(shimmerFrameLayout2, false);
        ShimmerFrameLayout shimmerFrameLayout3 = ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1()).A;
        shimmerFrameLayout3.getClass();
        androidx.work.impl.utils.a.f(shimmerFrameLayout3, false);
        return Unit.f87273a;
    }
}
