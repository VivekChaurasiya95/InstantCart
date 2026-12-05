package in.swiggy.dls.im.componentkit.croutons.cart;

import android.animation.Animator;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InstamartCartCroutonV2 f83599a;

    public z(InstamartCartCroutonV2 instamartCartCroutonV2) {
        this.f83599a = instamartCartCroutonV2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        int i2 = InstamartCartCroutonV2.M;
        this.f83599a.C(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        int i2 = InstamartCartCroutonV2.M;
        this.f83599a.C(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
    }
}
