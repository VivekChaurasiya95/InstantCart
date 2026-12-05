package in.swiggy.android.swiggylocation;

import android.animation.ValueAnimator;
import com.google.android.gms.maps.model.e;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64729a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f64730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f64731d;

    public /* synthetic */ c(e eVar, float f2, float f3, int i2) {
        this.f64729a = i2;
        this.b = eVar;
        this.f64730c = f2;
        this.f64731d = f3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f64729a;
        float f2 = this.f64731d;
        float f3 = this.f64730c;
        e eVar = this.b;
        switch (i2) {
            case 0:
                valueAnimator.getClass();
                eVar.f(((f2 - f3) * valueAnimator.getAnimatedFraction()) + f3);
                break;
            default:
                valueAnimator.getClass();
                eVar.f(((f2 - f3) * valueAnimator.getAnimatedFraction()) + f3);
                break;
        }
    }
}
