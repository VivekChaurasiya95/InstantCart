package zihjx;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes8.dex */
public final class rmqfk implements Animation.AnimationListener {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public final /* synthetic */ Animation f91215cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final /* synthetic */ View f91216irjuc;

    public rmqfk(View view, AlphaAnimation alphaAnimation) {
        this.f91216irjuc = view;
        this.f91215cqqlq = alphaAnimation;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f91216irjuc.startAnimation(this.f91215cqqlq);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
