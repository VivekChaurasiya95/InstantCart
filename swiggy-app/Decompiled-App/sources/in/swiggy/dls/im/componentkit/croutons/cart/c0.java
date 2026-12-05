package in.swiggy.dls.im.componentkit.croutons.cart;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83485a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InstamartCartCroutonV2 f83486c;

    public /* synthetic */ c0(View view, InstamartCartCroutonV2 instamartCartCroutonV2, int i2) {
        this.f83485a = i2;
        this.b = view;
        this.f83486c = instamartCartCroutonV2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f83485a;
        InstamartCartCroutonV2 instamartCartCroutonV2 = this.f83486c;
        View view = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                if (view.equals(instamartCartCroutonV2.getBinding().f83622f)) {
                    instamartCartCroutonV2.t = null;
                } else if (view.equals(instamartCartCroutonV2.getBinding().f83627k)) {
                    instamartCartCroutonV2.u = null;
                }
                break;
            default:
                if (view.equals(instamartCartCroutonV2.getBinding().f83622f)) {
                    instamartCartCroutonV2.t = null;
                } else if (view.equals(instamartCartCroutonV2.getBinding().f83627k)) {
                    instamartCartCroutonV2.u = null;
                }
                break;
        }
    }
}
