package androidx.core.view;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class e2 extends c2 {
    public static final k2 r = k2.h(null, WindowInsets.CONSUMED);

    public e2(k2 k2Var, WindowInsets windowInsets) {
        super(k2Var, windowInsets);
    }

    @Override // androidx.core.view.z1, androidx.core.view.h2
    public final void d(View view) {
    }

    @Override // androidx.core.view.z1, androidx.core.view.h2
    public androidx.core.graphics.c g(int i2) {
        return androidx.core.graphics.c.d(this.f10023c.getInsets(i2.a(i2)));
    }

    @Override // androidx.core.view.z1, androidx.core.view.h2
    public androidx.core.graphics.c h(int i2) {
        return androidx.core.graphics.c.d(this.f10023c.getInsetsIgnoringVisibility(i2.a(i2)));
    }

    @Override // androidx.core.view.z1, androidx.core.view.h2
    public boolean q(int i2) {
        return this.f10023c.isVisible(i2.a(i2));
    }

    public e2(k2 k2Var, e2 e2Var) {
        super(k2Var, e2Var);
    }
}
