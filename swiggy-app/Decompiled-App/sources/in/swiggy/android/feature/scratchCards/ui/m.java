package in.swiggy.android.feature.scratchCards.ui;

import android.animation.Animator;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends in.swiggy.android.commonsui.view.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50120a;
    public final /* synthetic */ p b;

    public /* synthetic */ m(p pVar, int i2) {
        this.f50120a = i2;
        this.b = pVar;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f50120a;
        p pVar = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                pVar.u.f(true);
                break;
            default:
                pVar.t.f(true);
                pVar.B.f(true);
                pVar.s.f(false);
                pVar.y.f(true);
                pVar.z.f(true);
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f50120a;
        animator.getClass();
        switch (i2) {
            case 0:
                break;
            default:
                p pVar = this.b;
                pVar.s.f(true);
                pVar.y.f(false);
                pVar.z.f(false);
                break;
        }
    }
}
