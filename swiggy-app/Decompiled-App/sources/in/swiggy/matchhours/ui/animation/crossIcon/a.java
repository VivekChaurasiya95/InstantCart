package in.swiggy.matchhours.ui.animation.crossIcon;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.matchhours.ui.animation.b;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.k;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.matchhours.ui.animation.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f85182a;
    public AnimatorSet b;

    public a(View view) {
        this.f85182a = view;
    }

    @Override // in.swiggy.matchhours.ui.animation.a
    public final void a() {
        try {
            k kVar = Result.b;
            AnimatorSet animatorSet = this.b;
            if (animatorSet != null) {
                b0.v(animatorSet);
            }
            this.b = null;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    @Override // in.swiggy.matchhours.ui.animation.a
    public final void b() {
        CopyOnWriteArrayList copyOnWriteArrayList = b.f85178a;
        b.f85178a.remove(this);
    }

    public final AnimatorSet c() {
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f85182a, "alpha", Arrays.copyOf(new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 2));
        objectAnimatorOfFloat.getClass();
        objectAnimatorOfFloat.setDuration(400L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(objectAnimatorOfFloat);
        this.b = animatorSet2;
        return animatorSet2;
    }
}
