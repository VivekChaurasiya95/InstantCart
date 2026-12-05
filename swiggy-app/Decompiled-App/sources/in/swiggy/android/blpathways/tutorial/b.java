package in.swiggy.android.blpathways.tutorial;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30617a;
    public final /* synthetic */ g b;

    public /* synthetic */ b(int i2, g gVar) {
        this.f30617a = i2;
        this.b = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f30617a;
        g gVar = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                if (gVar.f30634g) {
                    g.e(gVar);
                }
                break;
            case 1:
                if (gVar.f30634g) {
                    g.f(gVar);
                }
                break;
            case 2:
                g.g(gVar);
                break;
            default:
                gVar.k();
                break;
        }
    }
}
