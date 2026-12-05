package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 extends AnimatorListenerAdapter implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f12087a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f12088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f12089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f12091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f12092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12093h;

    public e0(View view, View view2, float f2, float f3) {
        this.b = view;
        this.f12087a = view2;
        this.f12091f = f2;
        this.f12092g = f3;
        int[] iArr = (int[]) view2.getTag(m.transition_position);
        this.f12088c = iArr;
        if (iArr != null) {
            view2.setTag(m.transition_position, null);
        }
    }

    @Override // androidx.transition.t
    public final void a() {
        if (this.f12088c == null) {
            this.f12088c = new int[2];
        }
        int[] iArr = this.f12088c;
        View view = this.b;
        view.getLocationOnScreen(iArr);
        this.f12087a.setTag(m.transition_position, this.f12088c);
        this.f12089d = view.getTranslationX();
        this.f12090e = view.getTranslationY();
        view.setTranslationX(this.f12091f);
        view.setTranslationY(this.f12092g);
    }

    @Override // androidx.transition.t
    public final void c(v vVar) {
        if (this.f12093h) {
            return;
        }
        this.f12087a.setTag(m.transition_position, null);
    }

    @Override // androidx.transition.t
    public final void d() {
        float f2 = this.f12089d;
        View view = this.b;
        view.setTranslationX(f2);
        view.setTranslationY(this.f12090e);
    }

    @Override // androidx.transition.t
    public final void e(v vVar) {
    }

    @Override // androidx.transition.t
    public final void f(v vVar) {
        c(vVar);
    }

    @Override // androidx.transition.t
    public final void g(v vVar) {
        this.f12093h = true;
        float f2 = this.f12091f;
        View view = this.b;
        view.setTranslationX(f2);
        view.setTranslationY(this.f12092g);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f12093h = true;
        float f2 = this.f12091f;
        View view = this.b;
        view.setTranslationX(f2);
        view.setTranslationY(this.f12092g);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        float f2 = this.f12091f;
        View view = this.b;
        view.setTranslationX(f2);
        view.setTranslationY(this.f12092g);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }
}
