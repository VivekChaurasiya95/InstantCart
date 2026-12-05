package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.x0;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 extends AnimatorListenerAdapter implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f12113a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f12114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12115d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f12116e;

    public j0(l0 l0Var, ViewGroup viewGroup, View view, View view2) {
        this.f12116e = l0Var;
        this.f12113a = viewGroup;
        this.b = view;
        this.f12114c = view2;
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
        if (this.f12115d) {
            h();
        }
    }

    public final void h() {
        this.f12114c.setTag(m.save_overlay_view, null);
        this.f12113a.getOverlay().remove(this.b);
        this.f12115d = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        h();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.f12113a.getOverlay().remove(this.b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.b;
        if (view.getParent() == null) {
            x0.b(this.f12113a, view);
        } else {
            this.f12116e.cancel();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            View view = this.f12114c;
            int i2 = m.save_overlay_view;
            View view2 = this.b;
            view.setTag(i2, view2);
            x0.b(this.f12113a, view2);
            this.f12115d = true;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        h();
    }

    @Override // androidx.transition.t
    public final void a() {
    }

    @Override // androidx.transition.t
    public final void d() {
    }
}
