package in.swiggy.android.mvvm.home.services;

import android.animation.Animator;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends in.swiggy.android.commonsui.view.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f57657a;
    public final /* synthetic */ boolean b;

    public i(j jVar, boolean z) {
        this.f57657a = jVar;
        this.b = z;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        boolean z = this.b;
        j jVar = this.f57657a;
        if (!z) {
            jVar.i();
        }
        jVar.z = (byte) 0;
        animator.removeAllListeners();
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        boolean z = this.b;
        j jVar = this.f57657a;
        if (!z) {
            jVar.i();
        }
        jVar.z = (byte) 0;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
        boolean z = this.b;
        byte b = !z ? (byte) 2 : (byte) 1;
        j jVar = this.f57657a;
        jVar.z = b;
        if (z) {
            jVar.r();
        }
    }
}
