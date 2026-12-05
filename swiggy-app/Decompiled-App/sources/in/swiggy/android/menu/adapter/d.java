package in.swiggy.android.menu.adapter;

import android.animation.Animator;
import in.swiggy.android.commonsui.view.i;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55650a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ d(int i2, Function0 function0) {
        this.f55650a = i2;
        this.b = function0;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator, boolean z) {
        int i2 = this.f55650a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                animator.getClass();
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 1:
                animator.getClass();
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 2:
                animator.getClass();
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                super.onAnimationEnd(animator, z);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator, boolean z) {
        switch (this.f55650a) {
            case 0:
                animator.getClass();
                break;
            default:
                super.onAnimationStart(animator, z);
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i2 = this.f55650a;
        Function0 function0 = this.b;
        switch (i2) {
            case 3:
                animator.getClass();
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 4:
                animator.getClass();
                function0.invoke();
                break;
        }
    }
}
