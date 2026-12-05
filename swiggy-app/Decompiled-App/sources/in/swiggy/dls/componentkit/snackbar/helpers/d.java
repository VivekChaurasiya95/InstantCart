package in.swiggy.dls.componentkit.snackbar.helpers;

import android.animation.Animator;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82068a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar, int i2) {
        this.f82068a = i2;
        this.b = eVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f82068a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f82068a;
        e eVar = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                eVar.b.sendAccessibilityEvent(8);
                break;
            default:
                eVar.b.setVisibility(8);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f82068a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f82068a;
        animator.getClass();
    }
}
