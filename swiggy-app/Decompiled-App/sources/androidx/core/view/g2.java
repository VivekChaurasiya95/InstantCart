package androidx.core.view;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class g2 extends f2 {
    public static final k2 s = k2.h(null, WindowInsets.CONSUMED);

    public g2(k2 k2Var, WindowInsets windowInsets) {
        super(k2Var, windowInsets);
    }

    @Override // androidx.core.view.e2, androidx.core.view.z1, androidx.core.view.h2
    public androidx.core.graphics.c g(int i2) {
        return androidx.core.graphics.c.d(this.f10023c.getInsets(j2.a(i2)));
    }

    @Override // androidx.core.view.e2, androidx.core.view.z1, androidx.core.view.h2
    public androidx.core.graphics.c h(int i2) {
        return androidx.core.graphics.c.d(this.f10023c.getInsetsIgnoringVisibility(j2.a(i2)));
    }

    @Override // androidx.core.view.e2, androidx.core.view.z1, androidx.core.view.h2
    public boolean q(int i2) {
        return this.f10023c.isVisible(j2.a(i2));
    }

    public g2(k2 k2Var, g2 g2Var) {
        super(k2Var, g2Var);
    }
}
