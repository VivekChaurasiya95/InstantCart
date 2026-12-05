package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import android.animation.Animator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29902a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ f(int i2, Function0 function0) {
        this.f29902a = i2;
        this.b = function0;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f29902a) {
            case 0:
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                break;
            case 6:
                animator.getClass();
                break;
            case 7:
                animator.getClass();
                break;
            case 8:
                animator.getClass();
                break;
            default:
                animator.getClass();
                this.b.invoke();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f29902a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                function0.invoke();
                break;
            case 1:
                animator.getClass();
                function0.invoke();
                break;
            case 2:
                function0.invoke();
                break;
            case 3:
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 4:
                function0.invoke();
                break;
            case 5:
                function0.invoke();
                break;
            case 6:
                animator.getClass();
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 7:
                animator.getClass();
                function0.invoke();
                break;
            case 8:
                animator.getClass();
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                animator.getClass();
                function0.invoke();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f29902a) {
            case 0:
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                break;
            case 6:
                animator.getClass();
                break;
            case 7:
                animator.getClass();
                break;
            case 8:
                animator.getClass();
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f29902a) {
            case 0:
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                break;
            case 6:
                animator.getClass();
                break;
            case 7:
                animator.getClass();
                break;
            case 8:
                animator.getClass();
                break;
            default:
                animator.getClass();
                break;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }

    private final void j(Animator animator) {
    }

    private final void k(Animator animator) {
    }

    private final void l(Animator animator) {
    }

    private final void m(Animator animator) {
    }

    private final void n(Animator animator) {
    }

    private final void o(Animator animator) {
    }
}
