package in.swiggy.android.apputils.bindingadapters;

import android.animation.Animator;
import android.view.View;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30289a = 1;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30290c;

    public a(boolean z, View view) {
        this.b = z;
        this.f30290c = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f30289a) {
            case 0:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f30289a;
        boolean z = this.b;
        Object obj = this.f30290c;
        switch (i2) {
            case 0:
                animator.getClass();
                if (!z) {
                    ((View) obj).setVisibility(4);
                }
                break;
            default:
                TooltipHighlightFragment tooltipHighlightFragment = (TooltipHighlightFragment) obj;
                tooltipHighlightFragment.U = false;
                if (z && tooltipHighlightFragment.V) {
                    tooltipHighlightFragment.V = false;
                    tooltipHighlightFragment.dismissAllowingStateLoss();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f30289a) {
            case 0:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f30289a) {
            case 0:
                animator.getClass();
                if (this.b) {
                    ((View) this.f30290c).setVisibility(0);
                }
                break;
        }
    }

    public a(TooltipHighlightFragment tooltipHighlightFragment, boolean z) {
        this.f30290c = tooltipHighlightFragment;
        this.b = z;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }
}
