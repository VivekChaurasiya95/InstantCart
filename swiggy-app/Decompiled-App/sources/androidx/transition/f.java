package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends AnimatorListenerAdapter implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f12094a;
    public boolean b = false;

    public f(View view) {
        this.f12094a = view;
    }

    @Override // androidx.transition.t
    public final void a() {
        View view = this.f12094a;
        view.setTag(m.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? f0.f12095a.x(view) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
    }

    @Override // androidx.transition.t
    public final void d() {
        this.f12094a.setTag(m.transition_pause_alpha, null);
    }

    @Override // androidx.transition.t
    public final void e(v vVar) {
    }

    @Override // androidx.transition.t
    public final void f(v vVar) {
    }

    @Override // androidx.transition.t
    public final void g(v vVar) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        f0.f12095a.C(this.f12094a, 1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        boolean z2 = this.b;
        View view = this.f12094a;
        if (z2) {
            view.setLayerType(0, null);
        }
        if (z) {
            return;
        }
        g0 g0Var = f0.f12095a;
        g0Var.C(view, 1.0f);
        g0Var.getClass();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f12094a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // androidx.transition.t
    public final void b(v vVar) {
    }
}
