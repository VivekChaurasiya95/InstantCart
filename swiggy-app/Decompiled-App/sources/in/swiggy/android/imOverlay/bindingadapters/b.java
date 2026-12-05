package in.swiggy.android.imOverlay.bindingadapters;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.imOverlay.e;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52525a;
    public final /* synthetic */ ViewGroup.LayoutParams b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f52526c;

    public /* synthetic */ b(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        this.f52525a = i2;
        this.b = layoutParams;
        this.f52526c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f52525a;
        View view = this.f52526c;
        animator.getClass();
        switch (i2) {
            case 0:
                view.setTag(e.tag_mini_mxn_crouton_height_animator, null);
                break;
            default:
                view.setTag(e.tag_mini_mxn_crouton_height_animator, null);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f52525a;
        View view = this.f52526c;
        ViewGroup.LayoutParams layoutParams = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                layoutParams.height = -2;
                view.setLayoutParams(layoutParams);
                view.setTag(e.tag_mini_mxn_crouton_height_animator, null);
                break;
            default:
                layoutParams.height = -2;
                view.setLayoutParams(layoutParams);
                view.setAlpha(1.0f);
                view.setVisibility(8);
                view.setTag(e.tag_mini_mxn_crouton_height_animator, null);
                break;
        }
    }
}
