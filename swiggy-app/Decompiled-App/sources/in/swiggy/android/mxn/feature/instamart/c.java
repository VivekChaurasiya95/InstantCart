package in.swiggy.android.mxn.feature.instamart;

import android.animation.Animator;
import in.swiggy.android.instamart_tooltip_kit.u;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59090a;
    public final /* synthetic */ TooltipHighlightFragment b;

    public /* synthetic */ c(TooltipHighlightFragment tooltipHighlightFragment, int i2) {
        this.f59090a = i2;
        this.b = tooltipHighlightFragment;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f59090a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f59090a) {
            case 0:
                String str = TooltipHighlightFragment.C0;
                TooltipHighlightFragment tooltipHighlightFragment = this.b;
                if (tooltipHighlightFragment.F1()) {
                    u.f54445e = false;
                }
                if (tooltipHighlightFragment.getDialog() != null) {
                    super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f59090a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f59090a) {
            case 0:
                break;
            default:
                this.b.U = true;
                break;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }
}
