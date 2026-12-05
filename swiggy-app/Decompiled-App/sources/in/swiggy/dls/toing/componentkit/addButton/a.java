package in.swiggy.dls.toing.componentkit.addButton;

import android.animation.Animator;
import android.view.ViewGroup;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.widget_instamart_item.databinding.b0;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import pl.bclogic.pulsator4droid.library.PulsatorLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84344a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ a(int i2, ViewGroup viewGroup) {
        this.f84344a = i2;
        this.b = viewGroup;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f84344a;
        ViewGroup viewGroup = this.b;
        switch (i2) {
            case 0:
                animator.getClass();
                ((AddItemButtonV2ToingVariant) viewGroup).H = null;
                break;
            case 1:
                animator.getClass();
                break;
            default:
                ((PulsatorLayout) viewGroup).f90859m = false;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f84344a;
        ViewGroup viewGroup = this.b;
        switch (i2) {
            case 0:
                animator.getClass();
                ((AddItemButtonV2ToingVariant) viewGroup).H = null;
                break;
            case 1:
                animator.getClass();
                MatchHourFloatyView matchHourFloatyView = (MatchHourFloatyView) viewGroup;
                b0 b0Var = matchHourFloatyView.f85149a;
                b0Var.f79026c.setVisibility(0);
                ((DLSLottieAnimationView) b0Var.f79033j).l(this);
                matchHourFloatyView.f85154g = null;
                break;
            default:
                ((PulsatorLayout) viewGroup).f90859m = false;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f84344a) {
            case 0:
                animator.getClass();
                break;
            case 1:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f84344a) {
            case 0:
                animator.getClass();
                break;
            case 1:
                animator.getClass();
                break;
            default:
                ((PulsatorLayout) this.b).f90859m = true;
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
