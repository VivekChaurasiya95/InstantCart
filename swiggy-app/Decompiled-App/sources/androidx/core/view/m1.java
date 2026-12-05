package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 extends r1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PathInterpolator f9969e = new PathInterpolator(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.1f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.interpolator.view.animation.a f9970f = new androidx.interpolator.view.animation.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DecelerateInterpolator f9971g = new DecelerateInterpolator(1.5f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AccelerateInterpolator f9972h = new AccelerateInterpolator(1.5f);

    public m1(int i2, Interpolator interpolator, long j2) {
        super(i2, interpolator, j2);
    }

    public static void f(View view, s1 s1Var) {
        j1 j1VarK = k(view);
        if (j1VarK != null) {
            j1VarK.e(s1Var);
            if (j1VarK.f9954a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), s1Var);
            }
        }
    }

    public static void g(View view, s1 s1Var, k2 k2Var, boolean z) {
        j1 j1VarK = k(view);
        if (j1VarK != null) {
            j1VarK.b = k2Var;
            if (!z) {
                j1VarK.f(s1Var);
                z = j1VarK.f9954a == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), s1Var, k2Var, z);
            }
        }
    }

    public static void h(View view, k2 k2Var, List list) {
        j1 j1VarK = k(view);
        if (j1VarK != null) {
            k2Var = j1VarK.g(k2Var, list);
            if (j1VarK.f9954a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), k2Var, list);
            }
        }
    }

    public static void i(View view, s1 s1Var, androidx.compose.foundation.text.input.internal.n nVar) {
        j1 j1VarK = k(view);
        if (j1VarK != null) {
            j1VarK.i(s1Var, nVar);
            if (j1VarK.f9954a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                i(viewGroup.getChildAt(i2), s1Var, nVar);
            }
        }
    }

    public static WindowInsets j(View view, WindowInsets windowInsets) {
        return view.getTag(androidx.core.e.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static j1 k(View view) {
        Object tag = view.getTag(androidx.core.e.tag_window_insets_animation_callback);
        if (tag instanceof l1) {
            return ((l1) tag).f9966a;
        }
        return null;
    }

    public static void l(View view, j1 j1Var) {
        View.OnApplyWindowInsetsListener l1Var = j1Var != null ? new l1(view, j1Var) : null;
        view.setTag(androidx.core.e.tag_window_insets_animation_callback, l1Var);
        if (view.getTag(androidx.core.e.tag_compat_insets_dispatch) == null && view.getTag(androidx.core.e.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(l1Var);
        }
    }
}
