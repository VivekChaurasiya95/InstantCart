package in.swiggy.android.feature.dineout.loyalty;

import android.animation.Animator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48544a;
    public final /* synthetic */ g b;

    public /* synthetic */ f(g gVar, int i2) {
        this.f48544a = i2;
        this.b = gVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f48544a;
        animator.getClass();
        switch (i2) {
            case 0:
                Function0 function0 = d.u;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                Function0 function1 = d.u;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f48544a;
        animator.getClass();
        switch (i2) {
            case 0:
                this.b.f48548e.t.f(true);
                Function0 function0 = d.u;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                this.b.f48548e.t.f(false);
                Function0 function1 = d.u;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f48544a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f48544a;
        animator.getClass();
        switch (i2) {
            case 0:
                break;
            default:
                this.b.f48548e.t.f(false);
                break;
        }
    }
}
