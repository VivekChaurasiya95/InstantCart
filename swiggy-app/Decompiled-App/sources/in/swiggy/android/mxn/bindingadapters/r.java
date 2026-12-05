package in.swiggy.android.mxn.bindingadapters;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f58349a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ScaleAnimation f58350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f58351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f58352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f58353f;

    public r(boolean z, View view, ScaleAnimation scaleAnimation, View view2, View view3, boolean z2) {
        this.f58349a = z;
        this.b = view;
        this.f58350c = scaleAnimation;
        this.f58351d = view2;
        this.f58352e = view3;
        this.f58353f = z2;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        animation.getClass();
        boolean z = this.f58349a;
        View view = this.f58351d;
        ScaleAnimation scaleAnimation = this.f58350c;
        if (z) {
            this.b.startAnimation(scaleAnimation);
        } else {
            view.startAnimation(scaleAnimation);
        }
        this.f58352e.startAnimation(scaleAnimation);
        if (this.f58353f) {
            view.performHapticFeedback(1);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        animation.getClass();
    }
}
