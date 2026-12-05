package in.swiggy.android.instamartcommons.imReels.sneakpeek;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f55223a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f55224c;

    public e(f fVar, long j2, ViewPager2 viewPager2) {
        this.f55223a = fVar;
        this.b = j2;
        this.f55224c = viewPager2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        f fVar = this.f55223a;
        if (fVar.f55229f != null && this.b > 0 && fVar.f55233j) {
            ViewPager2 viewPager2 = this.f55224c;
            fVar.l();
            ImageView imageView = fVar.f55227d;
            if (imageView == null) {
                return;
            }
            try {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.TRANSLATION_Y, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -com.google.android.play.core.appupdate.b.Q(4.0f, viewPager2.getContext()));
                objectAnimatorOfFloat.setDuration(500L);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setRepeatMode(2);
                objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat.start();
                fVar.f55230g = objectAnimatorOfFloat;
            } catch (Exception e2) {
                w.p("ImReelSneakPeekAnimationEngine", "startIconBounce failed", e2);
                fVar.f55230g = null;
            }
        }
    }
}
