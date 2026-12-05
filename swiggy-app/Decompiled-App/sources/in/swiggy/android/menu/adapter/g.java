package in.swiggy.android.menu.adapter;

import android.animation.Animator;
import android.view.View;
import in.swiggy.android.commonsui.view.i;
import in.swiggy.android.track.v4.viewmodels.widgetvm.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55659a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f55659a = i2;
        this.b = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator, boolean z) {
        switch (this.f55659a) {
            case 2:
                animator.getClass();
                super.onAnimationEnd(animator, z);
                ((d0) this.b).T.f(true);
                break;
            default:
                super.onAnimationEnd(animator, z);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator, boolean z) {
        int i2 = this.f55659a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                animator.getClass();
                super.onAnimationStart(animator, z);
                ((View) obj).setVisibility(0);
                break;
            case 1:
                animator.getClass();
                super.onAnimationStart(animator, z);
                ((View) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator, z);
                break;
        }
    }
}
