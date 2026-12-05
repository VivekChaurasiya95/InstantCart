package in.swiggy.android.accounts;

import android.animation.Animator;
import android.view.View;
import in.swiggy.android.commonsui.view.i;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29259a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f29260c;

    public /* synthetic */ a(View view, int i2, int i3) {
        this.f29259a = i3;
        this.b = view;
        this.f29260c = i2;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f29259a;
        int i3 = this.f29260c;
        View view = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                view.setVisibility(i3);
                break;
            default:
                view.setVisibility(i3);
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f29259a;
        int i3 = this.f29260c;
        View view = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                view.setVisibility(i3);
                break;
            default:
                view.setVisibility(i3);
                break;
        }
    }
}
