package in.swiggy.android.discovery.category;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41672a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ d(FrameLayout frameLayout, int i2) {
        this.f41672a = i2;
        this.b = frameLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f41672a;
        FrameLayout frameLayout = this.b;
        switch (i2) {
            case 0:
                frameLayout.setTranslationX(((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue());
                break;
            default:
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                int iIntValue = ((Integer) animatedValue).intValue();
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.height = iIntValue;
                    frameLayout.setLayoutParams(layoutParams2);
                }
                break;
        }
    }
}
