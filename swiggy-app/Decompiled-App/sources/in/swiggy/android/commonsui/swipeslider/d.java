package in.swiggy.android.commonsui.swipeslider;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32387a;
    public final /* synthetic */ SwipeSliderView b;

    public /* synthetic */ d(SwipeSliderView swipeSliderView, int i2) {
        this.f32387a = i2;
        this.b = swipeSliderView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f32387a;
        SwipeSliderView swipeSliderView = this.b;
        switch (i2) {
            case 0:
                int i3 = SwipeSliderView.F;
                valueAnimator.getClass();
                FrameLayout frameLayout = (FrameLayout) swipeSliderView.f32363a.f32433j;
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                frameLayout.setTranslationX(((Float) animatedValue).floatValue());
                swipeSliderView.l();
                break;
            default:
                int i4 = SwipeSliderView.F;
                valueAnimator.getClass();
                FrameLayout frameLayout2 = (FrameLayout) swipeSliderView.f32363a.f32433j;
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                frameLayout2.setTranslationX(((Float) animatedValue2).floatValue());
                swipeSliderView.l();
                break;
        }
    }
}
