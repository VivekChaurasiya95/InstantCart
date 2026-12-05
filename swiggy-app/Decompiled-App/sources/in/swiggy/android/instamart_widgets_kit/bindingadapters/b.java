package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54971a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f54972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f54973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f54974e;

    public /* synthetic */ b(int i2, View view, ViewGroup.LayoutParams layoutParams, RecyclerView recyclerView) {
        this.f54973d = recyclerView;
        this.b = i2;
        this.f54972c = view;
        this.f54974e = layoutParams;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f54971a;
        View view = this.f54972c;
        Object obj = this.f54974e;
        int i3 = this.b;
        Object obj2 = this.f54973d;
        switch (i2) {
            case 0:
                ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) obj;
                valueAnimator.getClass();
                if (f.a((RecyclerView) obj2, i3) && view.isAttachedToWindow()) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    animatedValue.getClass();
                    layoutParams.height = ((Integer) animatedValue).intValue();
                    view.requestLayout();
                } else {
                    valueAnimator.cancel();
                }
                break;
            default:
                GradientDrawable gradientDrawable = (GradientDrawable) obj;
                float[] fArr = in.swiggy.android.mvvm.bindingadapters.d.f57529a;
                valueAnimator.getClass();
                float animatedFraction = valueAnimator.getAnimatedFraction();
                Object objEvaluate = in.swiggy.android.mvvm.bindingadapters.d.b.evaluate(animatedFraction, (Integer) obj2, Integer.valueOf(i3));
                objEvaluate.getClass();
                int iIntValue = ((Integer) objEvaluate).intValue();
                int i4 = Build.VERSION.SDK_INT;
                if (i4 < 29) {
                    view.setBackground(in.swiggy.android.mvvm.bindingadapters.d.b(iIntValue, fArr));
                } else if (i4 >= 29) {
                    int[] iArr = new int[3];
                    for (int i5 = 0; i5 < 2; i5++) {
                        iArr[i5] = Color.argb((int) (255.0f * fArr[i5]), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
                    }
                    iArr[2] = -1;
                    gradientDrawable.setColors(iArr);
                }
                break;
        }
    }

    public /* synthetic */ b(Integer num, int i2, GradientDrawable gradientDrawable, View view) {
        this.f54973d = num;
        this.b = i2;
        this.f54974e = gradientDrawable;
        this.f54972c = view;
    }
}
