package in.swiggy.matchhours.ui.animation.collapse;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.appcompat.widget.c;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.matchhours.ui.animation.d;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.k;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.matchhours.ui.animation.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f85180a;
    public AnimatorSet b;

    public a(b bVar) {
        bVar.getClass();
        this.f85180a = bVar;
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
        CopyOnWriteArrayList copyOnWriteArrayList = in.swiggy.matchhours.ui.animation.b.f85178a;
        in.swiggy.matchhours.ui.animation.b.f85178a.remove(this);
    }

    public final void c(d dVar) {
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.end();
        }
        b bVar = this.f85180a;
        View view = bVar.f85181a;
        View view2 = bVar.b;
        View view3 = bVar.f85181a;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "translationX", Arrays.copyOf(new float[]{view.getWidth() * 0.1f}, 1));
        objectAnimatorOfFloat.getClass();
        objectAnimatorOfFloat.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, "alpha", Arrays.copyOf(new float[]{1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, 2));
        objectAnimatorOfFloat2.getClass();
        objectAnimatorOfFloat2.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, "scaleX", Arrays.copyOf(new float[]{1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, 2));
        objectAnimatorOfFloat3.getClass();
        objectAnimatorOfFloat3.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "alpha", Arrays.copyOf(new float[]{1.0f, 1.0f}, 2));
        objectAnimatorOfFloat4.getClass();
        objectAnimatorOfFloat4.setDuration(400L);
        objectAnimatorOfFloat3.addListener(new c(dVar, 27));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet2.play(objectAnimatorOfFloat3).after(objectAnimatorOfFloat2);
        animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat3);
        this.b = animatorSet2;
        animatorSet2.start();
    }
}
