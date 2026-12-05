package in.swiggy.android.apputils.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import in.swiggy.android.imPdp.views.f;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30277a;
    public final /* synthetic */ View b;

    public /* synthetic */ a(View view, int i2) {
        this.f30277a = i2;
        this.b = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f30277a;
        View view = this.b;
        switch (i2) {
            case 0:
                animator.getClass();
                b.a(view);
                break;
            case 1:
                animator.getClass();
                b.a(view);
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
                animator.getClass();
                break;
            case 6:
                animator.getClass();
                break;
            case 7:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f30277a;
        View view = this.b;
        switch (i2) {
            case 0:
                animator.getClass();
                b.a(view);
                break;
            case 1:
                animator.getClass();
                view.setVisibility(8);
                view.getLayoutParams().height = -2;
                view.setAlpha(1.0f);
                b.a(view);
                break;
            case 2:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 3:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 4:
                view.setVisibility(8);
                break;
            case 5:
                break;
            case 6:
                animator.getClass();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0500001f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0500001f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ROTATION, -5.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
                animatorSet.start();
                animatorSet.addListener(new f(1));
                break;
            case 7:
                animator.getClass();
                view.setVisibility(4);
                break;
            case 8:
                break;
            default:
                view.performClick();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f30277a) {
            case 0:
                animator.getClass();
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
                animator.getClass();
                break;
            case 6:
                animator.getClass();
                break;
            case 7:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f30277a;
        View view = this.b;
        switch (i2) {
            case 0:
                animator.getClass();
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
                animator.getClass();
                break;
            case 5:
                view.setVisibility(0);
                break;
            case 6:
                animator.getClass();
                break;
            case 7:
                animator.getClass();
                break;
            case 8:
                view.setVisibility(0);
                view.setAlpha(1.0f);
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

    private final void j(Animator animator) {
    }

    private final void k(Animator animator) {
    }

    private final void l(Animator animator) {
    }
}
