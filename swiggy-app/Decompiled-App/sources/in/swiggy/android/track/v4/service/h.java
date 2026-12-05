package in.swiggy.android.track.v4.service;

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class h implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67259a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f67260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f67261d;

    public /* synthetic */ h(Object obj, Object obj2, int i2, int i3) {
        this.f67259a = i3;
        this.f67260c = obj;
        this.f67261d = obj2;
        this.b = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f67259a;
        int i3 = this.b;
        Object obj = this.f67261d;
        Object obj2 = this.f67260c;
        switch (i2) {
            case 0:
                l lVar = (l) obj2;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj;
                valueAnimator.getClass();
                if (!lVar.p()) {
                    valueAnimator.cancel();
                } else {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
                    if (num != null) {
                        bottomSheetBehavior.I(num.intValue());
                        lVar.u(i3);
                    }
                }
                break;
            default:
                int i4 = OfferFlippingView.f83729l;
                float fFloatValue = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                ((LinearLayout) obj2).setTranslationY(fFloatValue);
                ((LinearLayout) obj).setTranslationY(i3 + fFloatValue);
                break;
        }
    }
}
