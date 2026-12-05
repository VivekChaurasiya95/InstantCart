package in.swiggy.android.fragments.dynamicWidget;

import android.animation.ValueAnimator;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commonapp.databinding.t1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment$setHeight$1", f = "DynamicWidgetFragment.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DynamicWidgetFragment$setHeight$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DynamicWidgetFragment f51390a;
    public final /* synthetic */ float b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetFragment$setHeight$1(DynamicWidgetFragment dynamicWidgetFragment, float f2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f51390a = dynamicWidgetFragment;
        this.b = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DynamicWidgetFragment$setHeight$1(this.f51390a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetFragment$setHeight$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WindowManager windowManager;
        Display defaultDisplay;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        DynamicWidgetFragment dynamicWidgetFragment = this.f51390a;
        FragmentActivity activity = dynamicWidgetFragment.getActivity();
        if (activity == null || (windowManager = activity.getWindowManager()) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return Unit.f87273a;
        }
        defaultDisplay.getMetrics(displayMetrics);
        int i2 = (int) (displayMetrics.heightPixels * this.b);
        t1 t1Var = dynamicWidgetFragment.A2;
        t1Var.getClass();
        FrameLayout frameLayout = t1Var.w;
        frameLayout.getClass();
        int i3 = frameLayout.getLayoutParams().height;
        ValueAnimator valueAnimator = dynamicWidgetFragment.V1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3, i2);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new in.swiggy.android.discovery.category.d(frameLayout, 1));
        valueAnimatorOfInt.start();
        dynamicWidgetFragment.V1 = valueAnimatorOfInt;
        return Unit.f87273a;
    }
}
