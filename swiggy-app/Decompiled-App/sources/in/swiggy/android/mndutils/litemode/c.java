package in.swiggy.android.mndutils.litemode;

import android.animation.ValueAnimator;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57164a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(e eVar, int i2) {
        this.f57164a = i2;
        this.b = eVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Float f2;
        int i2 = this.f57164a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                valueAnimator.getClass();
                Object animatedValue = valueAnimator.getAnimatedValue();
                f2 = animatedValue instanceof Float ? (Float) animatedValue : null;
                if (f2 != null) {
                    eVar.T3(f2.floatValue());
                }
                break;
            case 1:
                valueAnimator.getClass();
                ObservableInt observableInt = eVar.f57171i;
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                observableInt.f(((Integer) animatedValue2).intValue());
                break;
            default:
                valueAnimator.getClass();
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                f2 = animatedValue3 instanceof Float ? (Float) animatedValue3 : null;
                if (f2 != null) {
                    eVar.R3(f2.floatValue());
                }
                break;
        }
    }
}
