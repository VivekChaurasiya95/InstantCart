package in.swiggy.android.feature.home.stackedwidget;

import android.animation.Animator;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49088a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ f(int i2, ViewGroup viewGroup) {
        this.f49088a = i2;
        this.b = viewGroup;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f49088a;
        animator.getClass();
        switch (i2) {
            case 0:
                break;
            default:
                ViewGroup viewGroup = this.b;
                viewGroup.setVisibility(8);
                viewGroup.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f49088a;
        ViewGroup viewGroup = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                viewGroup.setVisibility(8);
                break;
            default:
                viewGroup.setVisibility(8);
                viewGroup.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f49088a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f49088a;
        animator.getClass();
    }
}
