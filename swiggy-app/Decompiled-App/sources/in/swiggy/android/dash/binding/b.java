package in.swiggy.android.dash.binding;

import android.animation.Animator;
import in.swiggy.android.commonsui.view.i;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40765a;

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f40765a) {
            case 0:
                animator.getClass();
                break;
            case 1:
                animator.getClass();
                animator.removeAllListeners();
                break;
            case 2:
                animator.getClass();
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f40765a) {
            case 0:
                animator.getClass();
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
                animator.getClass();
                break;
        }
    }
}
