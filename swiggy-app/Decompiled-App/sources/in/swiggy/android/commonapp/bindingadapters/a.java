package in.swiggy.android.commonapp.bindingadapters;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.appsflyer.internal.k;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31309a;
    public final /* synthetic */ ViewGroup.MarginLayoutParams b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f31310c;

    public /* synthetic */ a(ViewGroup.MarginLayoutParams marginLayoutParams, View view, int i2) {
        this.f31309a = i2;
        this.b = marginLayoutParams;
        this.f31310c = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f31309a;
        View view = this.f31310c;
        ViewGroup.MarginLayoutParams marginLayoutParams = this.b;
        switch (i2) {
            case 0:
                marginLayoutParams.bottomMargin = ((Integer) k.f(valueAnimator)).intValue();
                view.setLayoutParams(marginLayoutParams);
                break;
            default:
                valueAnimator.getClass();
                Object animatedValue = valueAnimator.getAnimatedValue();
                Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = num != null ? num.intValue() : 0;
                }
                view.setLayoutParams(marginLayoutParams);
                break;
        }
    }
}
