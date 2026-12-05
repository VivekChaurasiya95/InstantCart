package androidx.core.view;

import android.view.View;
import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends r1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsAnimation f9989e;

    public q1(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f9989e = windowInsetsAnimation;
    }

    public static androidx.core.graphics.c f(WindowInsetsAnimation.Bounds bounds) {
        return androidx.core.graphics.c.d(bounds.getUpperBound());
    }

    public static androidx.core.graphics.c g(WindowInsetsAnimation.Bounds bounds) {
        return androidx.core.graphics.c.d(bounds.getLowerBound());
    }

    public static void h(View view, j1 j1Var) {
        view.setWindowInsetsAnimationCallback(j1Var != null ? new p1(j1Var) : null);
    }

    @Override // androidx.core.view.r1
    public final float a() {
        return this.f9989e.getAlpha();
    }

    @Override // androidx.core.view.r1
    public final long b() {
        return this.f9989e.getDurationMillis();
    }

    @Override // androidx.core.view.r1
    public final float c() {
        return this.f9989e.getInterpolatedFraction();
    }

    @Override // androidx.core.view.r1
    public final int d() {
        return this.f9989e.getTypeMask();
    }

    @Override // androidx.core.view.r1
    public final void e(float f2) {
        this.f9989e.setFraction(f2);
    }
}
