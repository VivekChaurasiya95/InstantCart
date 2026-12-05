package in.swiggy.android.dish.views;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.appsflyer.internal.k;
import in.swiggy.dls.im.componentkit.stackedWidget.StackedWidgetImageSquareTab;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43860a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f43861c;

    public /* synthetic */ a(View view, int i2, int i3) {
        this.f43860a = i3;
        this.f43861c = view;
        this.b = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f43860a;
        int i3 = this.b;
        View view = this.f43861c;
        switch (i2) {
            case 0:
                CustomClockView customClockView = (CustomClockView) view;
                int i4 = CustomClockView.f43855f;
                float fFloatValue = ((Float) k.f(valueAnimator)).floatValue();
                customClockView.f43859e = fFloatValue;
                if (fFloatValue * customClockView.f43858d * 2.0f > i3) {
                    customClockView.invalidate();
                    if (customClockView.getVisibility() != 0) {
                        customClockView.setVisibility(0);
                    }
                }
                break;
            case 1:
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                int iIntValue = ((Integer) animatedValue).intValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = iIntValue;
                    view.setLayoutParams(layoutParams);
                    view.setAlpha(iIntValue / i3);
                    break;
                }
                break;
            default:
                int i5 = StackedWidgetImageSquareTab.f84247h;
                valueAnimator.getClass();
                Drawable background = ((StackedWidgetImageSquareTab) view).getBackground();
                GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                if (gradientDrawable != null) {
                    Object animatedValue2 = valueAnimator.getAnimatedValue();
                    animatedValue2.getClass();
                    gradientDrawable.setStroke(i3, ((Integer) animatedValue2).intValue());
                }
                break;
        }
    }
}
