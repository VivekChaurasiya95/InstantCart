package androidx.fragment.app;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e2 {
    public static SpecialEffectsController$Operation$State a(View view) {
        view.getClass();
        return (view.getAlpha() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && view.getVisibility() == 0) ? SpecialEffectsController$Operation$State.INVISIBLE : b(view.getVisibility());
    }

    public static SpecialEffectsController$Operation$State b(int i2) {
        if (i2 == 0) {
            return SpecialEffectsController$Operation$State.VISIBLE;
        }
        if (i2 == 4) {
            return SpecialEffectsController$Operation$State.INVISIBLE;
        }
        if (i2 == 8) {
            return SpecialEffectsController$Operation$State.GONE;
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Unknown visibility "));
        return null;
    }
}
