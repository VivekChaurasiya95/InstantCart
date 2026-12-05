package in.swiggy.android.searchcommons;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63484a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63485c;

    public /* synthetic */ b(View view, int i2, int i3) {
        this.f63484a = i3;
        this.b = view;
        this.f63485c = i2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f63484a;
        int i3 = this.f63485c;
        View view = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    view.setBackground(view.getContext().getDrawable(i3));
                }
                view.setTag(j.progress_animator_tag, null);
                break;
            case 1:
                ValueAnimator valueAnimator = animator instanceof ValueAnimator ? (ValueAnimator) animator : null;
                Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
                animatedValue.getClass();
                if (((Float) animatedValue).floatValue() != 1.0f) {
                    view.setTag(j.progress_animator_tag, null);
                } else {
                    if (i3 != 0) {
                        view.setBackground(view.getContext().getDrawable(i3));
                    }
                    view.setTag(j.progress_animator_tag, null);
                }
                break;
            case 2:
                super.onAnimationEnd(animator);
                view.setVisibility(i3);
                break;
            case 3:
                super.onAnimationEnd(animator);
                view.setVisibility(i3);
                break;
            default:
                super.onAnimationEnd(animator);
                view.setVisibility(i3);
                break;
        }
    }
}
