package in.swiggy.android.feature.collection;

import android.animation.ValueAnimator;
import android.view.animation.Animation;
import androidx.databinding.ObservableFloat;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollectionFragment f48186a;

    public t(CollectionFragment collectionFragment) {
        this.f48186a = collectionFragment;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        final k0 k0Var = (k0) this.f48186a.u1();
        k0Var.getClass();
        final ObservableFloat observableFloat = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.feature.collection.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                ObservableFloat observableFloat2 = observableFloat;
                observableFloat2.f(fFloatValue);
                k0 k0Var2 = k0Var;
                k0Var2.l6.f(observableFloat2.b);
                if (observableFloat2.b >= 0.9f) {
                    k0Var2.n6.f(false);
                }
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
