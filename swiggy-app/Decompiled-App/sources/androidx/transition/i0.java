package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 extends AnimatorListenerAdapter implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f12104a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f12105c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12108f = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12106d = true;

    public i0(View view, int i2) {
        this.f12104a = view;
        this.b = i2;
        this.f12105c = (ViewGroup) view.getParent();
        h(true);
    }

    @Override // androidx.transition.t
    public final void a() {
        h(false);
        if (this.f12108f) {
            return;
        }
        f0.b(this.f12104a, this.b);
    }

    @Override // androidx.transition.t
    public final void d() {
        h(true);
        if (this.f12108f) {
            return;
        }
        f0.b(this.f12104a, 0);
    }

    @Override // androidx.transition.t
    public final void e(v vVar) {
    }

    @Override // androidx.transition.t
    public final void f(v vVar) {
        vVar.x(this);
    }

    @Override // androidx.transition.t
    public final void g(v vVar) {
    }

    public final void h(boolean z) {
        ViewGroup viewGroup;
        if (!this.f12106d || this.f12107e == z || (viewGroup = this.f12105c) == null) {
            return;
        }
        this.f12107e = z;
        com.google.android.play.core.splitinstall.o.Q(viewGroup, z);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f12108f = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        if (!this.f12108f) {
            f0.b(this.f12104a, this.b);
            ViewGroup viewGroup = this.f12105c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        h(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            f0.b(this.f12104a, 0);
            ViewGroup viewGroup = this.f12105c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f12108f) {
            f0.b(this.f12104a, this.b);
            ViewGroup viewGroup = this.f12105c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        h(false);
    }
}
