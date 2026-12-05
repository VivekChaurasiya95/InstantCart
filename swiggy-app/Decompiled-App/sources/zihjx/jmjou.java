package zihjx;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes8.dex */
public final class jmjou implements Animation.AnimationListener {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public final /* synthetic */ Animation f91213cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final /* synthetic */ View f91214irjuc;

    public jmjou(View view, AlphaAnimation alphaAnimation) {
        this.f91214irjuc = view;
        this.f91213cqqlq = alphaAnimation;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f91214irjuc.startAnimation(this.f91213cqqlq);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
