package in.swiggy.dls.im.componentkit.utils;

import android.animation.Animator;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements Animator.AnimatorPauseListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f84332a;
    public final /* synthetic */ in.swiggy.android.dls.c b;

    public b(c cVar, in.swiggy.android.dls.c cVar2) {
        this.f84332a = cVar;
        this.b = cVar2;
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        animator.getClass();
        c cVar = this.f84332a;
        cVar.f84338g = this;
        c.a(cVar, this.b);
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        animator.getClass();
    }
}
