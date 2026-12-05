package in.swiggy.matchhours.ui.animation.expand;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import in.swiggy.matchhours.ui.animation.i;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85184a;
    public final /* synthetic */ i b;

    public /* synthetic */ a(i iVar, int i2) {
        this.f85184a = i2;
        this.b = iVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f85184a;
        i iVar = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                super.onAnimationEnd(animator);
                iVar.onComplete();
                break;
            default:
                iVar.onComplete();
                break;
        }
    }
}
