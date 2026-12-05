package in.swiggy.android.track.views;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67900a;
    public final /* synthetic */ RefreshAnimationView b;

    public /* synthetic */ e(RefreshAnimationView refreshAnimationView, int i2) {
        this.f67900a = i2;
        this.b = refreshAnimationView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f67900a;
        RefreshAnimationView refreshAnimationView = this.b;
        switch (i2) {
            case 0:
                int i3 = RefreshAnimationView.f67874j;
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams = refreshAnimationView.getLayoutParams();
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                layoutParams.width = ((Integer) animatedValue).intValue();
                refreshAnimationView.setLayoutParams(layoutParams);
                break;
            default:
                int i4 = RefreshAnimationView.f67874j;
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams2 = refreshAnimationView.getLayoutParams();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                layoutParams2.width = ((Integer) animatedValue2).intValue();
                refreshAnimationView.setLayoutParams(layoutParams2);
                break;
        }
    }
}
