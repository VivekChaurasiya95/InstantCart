package in.swiggy.android.mvvm.home.services;

import android.animation.Animator;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.android.commonsui.view.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57654a;
    public final /* synthetic */ j b;

    public /* synthetic */ g(j jVar, int i2) {
        this.f57654a = i2;
        this.b = jVar;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f57654a;
        j jVar = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                animator.removeAllListeners();
                jVar.h();
                jVar.y = (byte) 0;
                break;
            case 1:
                jVar.y = (byte) 0;
                animator.removeAllListeners();
                break;
            default:
                jVar.y = (byte) 0;
                animator.removeAllListeners();
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f57654a;
        j jVar = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                jVar.h();
                jVar.y = (byte) 0;
                break;
            case 1:
                jVar.y = (byte) 0;
                break;
            default:
                jVar.y = (byte) 0;
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f57654a;
        j jVar = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                jVar.y = (byte) 2;
                break;
            case 1:
                jVar.y = (byte) 1;
                jVar.f().B.setVisibility(0);
                break;
            default:
                jVar.y = (byte) 1;
                break;
        }
    }
}
