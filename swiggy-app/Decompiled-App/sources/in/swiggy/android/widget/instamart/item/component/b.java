package in.swiggy.android.widget.instamart.item.component;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73889a;
    public final /* synthetic */ BaseItemV4Component b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.im.componentkit.items.a1 f73890c;

    public /* synthetic */ b(BaseItemV4Component baseItemV4Component, in.swiggy.dls.im.componentkit.items.a1 a1Var, int i2) {
        this.f73889a = i2;
        this.b = baseItemV4Component;
        this.f73890c = a1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f73889a;
        in.swiggy.dls.im.componentkit.items.a1 a1Var = this.f73890c;
        BaseItemV4Component baseItemV4Component = this.b;
        switch (i2) {
            case 0:
                int i3 = BaseItemV4Component.v;
                float fFloatValue = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                if (baseItemV4Component.f73760k != fFloatValue) {
                    baseItemV4Component.f73760k = fFloatValue;
                    baseItemV4Component.E(a1Var, fFloatValue);
                    break;
                }
                break;
            default:
                int i4 = BaseItemV4Component.v;
                float fFloatValue2 = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                if (baseItemV4Component.f73761l != fFloatValue2) {
                    baseItemV4Component.f73761l = fFloatValue2;
                    baseItemV4Component.F(a1Var, fFloatValue2);
                    break;
                }
                break;
        }
    }
}
