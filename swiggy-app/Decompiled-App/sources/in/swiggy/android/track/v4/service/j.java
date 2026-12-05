package in.swiggy.android.track.v4.service;

import android.animation.Animator;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67263a;
    public final /* synthetic */ in.swiggy.android.track.databinding.h b;

    public /* synthetic */ j(in.swiggy.android.track.databinding.h hVar, int i2) {
        this.f67263a = i2;
        this.b = hVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f67263a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f67263a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f67263a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f67263a;
        in.swiggy.android.track.databinding.h hVar = this.b;
        switch (i2) {
            case 0:
                hVar.B.f10142e.setEnabled(false);
                hVar.K.setVisibility(0);
                break;
            default:
                hVar.B.f10142e.setEnabled(false);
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
}
