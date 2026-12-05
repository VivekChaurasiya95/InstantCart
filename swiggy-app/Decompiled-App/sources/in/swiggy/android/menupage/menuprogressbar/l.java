package in.swiggy.android.menupage.menuprogressbar;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.progressindicator.CircularProgressIndicator;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56404a;
    public final /* synthetic */ CircularProgressIndicator b;

    public /* synthetic */ l(CircularProgressIndicator circularProgressIndicator, int i2) {
        this.f56404a = i2;
        this.b = circularProgressIndicator;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f56404a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f56404a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f56404a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2 = this.f56404a;
        CircularProgressIndicator circularProgressIndicator = this.b;
        switch (i2) {
            case 0:
                ViewGroup.LayoutParams layoutParams = circularProgressIndicator.getLayoutParams();
                marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginEnd(0);
                }
                circularProgressIndicator.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                ViewGroup.LayoutParams layoutParams2 = circularProgressIndicator.getLayoutParams();
                layoutParams2.height = circularProgressIndicator.getMeasuredHeight();
                circularProgressIndicator.setLayoutParams(layoutParams2);
                break;
            case 1:
                ViewGroup.LayoutParams layoutParams3 = circularProgressIndicator.getLayoutParams();
                marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginEnd(0);
                }
                circularProgressIndicator.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                ViewGroup.LayoutParams layoutParams4 = circularProgressIndicator.getLayoutParams();
                layoutParams4.height = circularProgressIndicator.getMeasuredHeight();
                circularProgressIndicator.setLayoutParams(layoutParams4);
                break;
            default:
                ViewGroup.LayoutParams layoutParams5 = circularProgressIndicator.getLayoutParams();
                marginLayoutParams = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginEnd(0);
                }
                circularProgressIndicator.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                ViewGroup.LayoutParams layoutParams6 = circularProgressIndicator.getLayoutParams();
                layoutParams6.height = circularProgressIndicator.getMeasuredHeight();
                circularProgressIndicator.setLayoutParams(layoutParams6);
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

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }
}
