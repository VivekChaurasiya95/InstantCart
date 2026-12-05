package in.swiggy.dls.im.componentkit.croutons.cart;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83483a;
    public final /* synthetic */ InstamartCartCroutonV2 b;

    public /* synthetic */ b0(InstamartCartCroutonV2 instamartCartCroutonV2, int i2) {
        this.f83483a = i2;
        this.b = instamartCartCroutonV2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f83483a;
        InstamartCartCroutonV2 instamartCartCroutonV2 = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                instamartCartCroutonV2.v = null;
                break;
            default:
                instamartCartCroutonV2.v = null;
                break;
        }
    }
}
