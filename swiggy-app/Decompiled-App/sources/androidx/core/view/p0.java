package androidx.core.view;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {
    public static k2 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        k2 k2VarH = k2.h(null, rootWindowInsets);
        h2 h2Var = k2VarH.f9964a;
        h2Var.t(k2VarH);
        h2Var.d(view.getRootView());
        return k2VarH;
    }

    public static void b(View view, int i2, int i3) {
        view.setScrollIndicators(i2, i3);
    }
}
