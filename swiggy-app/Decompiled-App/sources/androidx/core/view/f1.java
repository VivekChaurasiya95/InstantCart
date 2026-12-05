package androidx.core.view;

import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f9906a;

    public f1(View view) {
        this.f9906a = new WeakReference(view);
    }

    public final void a(float f2) {
        View view = (View) this.f9906a.get();
        if (view != null) {
            view.animate().alpha(f2);
        }
    }

    public final void b() {
        View view = (View) this.f9906a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j2) {
        View view = (View) this.f9906a.get();
        if (view != null) {
            view.animate().setDuration(j2);
        }
    }

    public final void d(Interpolator interpolator) {
        View view = (View) this.f9906a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
    }

    public final void e(g1 g1Var) {
        View view = (View) this.f9906a.get();
        if (view != null) {
            if (g1Var != null) {
                view.animate().setListener(new e1(0, g1Var, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void f() {
        View view = (View) this.f9906a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public final void g(float f2) {
        View view = (View) this.f9906a.get();
        if (view != null) {
            view.animate().translationY(f2);
        }
    }
}
