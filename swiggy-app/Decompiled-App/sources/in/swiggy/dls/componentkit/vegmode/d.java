package in.swiggy.dls.componentkit.vegmode;

import android.animation.Animator;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82267a;
    public final /* synthetic */ GradientDrawable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ VegModeView f82268c;

    public /* synthetic */ d(GradientDrawable gradientDrawable, VegModeView vegModeView, int i2) {
        this.f82267a = i2;
        this.b = gradientDrawable;
        this.f82268c = vegModeView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f82267a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f82267a;
        VegModeView vegModeView = this.f82268c;
        GradientDrawable gradientDrawable = this.b;
        switch (i2) {
            case 0:
                gradientDrawable.setAlpha(0);
                vegModeView.invalidate();
                break;
            default:
                gradientDrawable.setAlpha(0);
                vegModeView.invalidate();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f82267a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f82267a;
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
