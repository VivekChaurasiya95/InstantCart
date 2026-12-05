package in.swiggy.dls.im.componentkit.croutons.cart;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes8.dex */
public final class x extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InstamartCartCroutonV2 f83597a;

    public x(InstamartCartCroutonV2 instamartCartCroutonV2) {
        this.f83597a = instamartCartCroutonV2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        int i2 = InstamartCartCroutonV2.M;
        this.f83597a.w(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        int i2 = InstamartCartCroutonV2.M;
        this.f83597a.w(false);
    }
}
