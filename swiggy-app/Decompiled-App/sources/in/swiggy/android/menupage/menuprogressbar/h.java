package in.swiggy.android.menupage.menuprogressbar;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.track.views.ClippedRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56379a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f56380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f56381d;

    public /* synthetic */ h(float f2, Object obj, Object obj2, int i2) {
        this.f56379a = i2;
        this.b = obj;
        this.f56380c = obj2;
        this.f56381d = f2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f56379a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2 = this.f56379a;
        float f2 = this.f56381d;
        Object obj = this.b;
        Object obj2 = this.f56380c;
        switch (i2) {
            case 0:
                ((ObjectAnimator) obj).removeAllListeners();
                ViewGroup.LayoutParams layoutParams = ((MaterialCardView) obj2).getLayoutParams();
                marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = (int) f2;
                }
                break;
            case 1:
                ((ObjectAnimator) obj).removeAllListeners();
                ViewGroup.LayoutParams layoutParams2 = ((MaterialCardView) obj2).getLayoutParams();
                marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = (int) f2;
                }
                break;
            case 2:
                ((ObjectAnimator) obj).removeAllListeners();
                ViewGroup.LayoutParams layoutParams3 = ((MaterialCardView) obj2).getLayoutParams();
                marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = (int) f2;
                }
                break;
            case 3:
                ((ObjectAnimator) obj).removeAllListeners();
                ViewGroup.LayoutParams layoutParams4 = ((MaterialCardView) obj2).getLayoutParams();
                marginLayoutParams = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = (int) f2;
                }
                break;
            default:
                in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) obj2;
                ClippedRelativeLayout clippedRelativeLayout = hVar.K;
                in.swiggy.android.track.v4.service.l lVar = (in.swiggy.android.track.v4.service.l) obj;
                if (lVar.p()) {
                    hVar.B.f10142e.setEnabled(true);
                    View view = hVar.R.f10142e;
                    view.getClass();
                    if (view.getVisibility() != 0) {
                        clippedRelativeLayout.setVisibility(0);
                        clippedRelativeLayout.setRadius(f2);
                        lVar.l(true);
                    } else {
                        clippedRelativeLayout.setVisibility(8);
                    }
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f56379a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f56379a;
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

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }

    private final void j(Animator animator) {
    }

    private final void k(Animator animator) {
    }

    private final void l(Animator animator) {
    }

    private final void m(Animator animator) {
    }

    private final void n(Animator animator) {
    }

    private final void o(Animator animator) {
    }
}
