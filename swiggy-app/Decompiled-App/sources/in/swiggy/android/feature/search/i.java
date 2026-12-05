package in.swiggy.android.feature.search;

import android.animation.ValueAnimator;
import androidx.databinding.ObservableFloat;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50387a;
    public final /* synthetic */ j b;

    public /* synthetic */ i(j jVar, int i2) {
        this.f50387a = i2;
        this.b = jVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f50387a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                valueAnimator.getClass();
                ObservableFloat observableFloat = jVar.f50425f;
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                observableFloat.f(((Float) animatedValue).floatValue());
                break;
            case 1:
                valueAnimator.getClass();
                ObservableFloat observableFloat2 = jVar.f50424e;
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                observableFloat2.f(((Float) animatedValue2).floatValue());
                break;
            case 2:
                valueAnimator.getClass();
                ObservableFloat observableFloat3 = jVar.f50428i;
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                animatedValue3.getClass();
                observableFloat3.f(((Float) animatedValue3).floatValue());
                break;
            default:
                valueAnimator.getClass();
                ObservableFloat observableFloat4 = jVar.f50426g;
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                animatedValue4.getClass();
                observableFloat4.f(((Float) animatedValue4).floatValue());
                break;
        }
    }
}
