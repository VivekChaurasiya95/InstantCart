package androidx.core.view;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class a2 extends z1 {
    public androidx.core.graphics.c n;

    public a2(k2 k2Var, a2 a2Var) {
        super(k2Var, a2Var);
        this.n = null;
        this.n = a2Var.n;
    }

    @Override // androidx.core.view.h2
    public k2 b() {
        return k2.h(null, this.f10023c.consumeStableInsets());
    }

    @Override // androidx.core.view.h2
    public k2 c() {
        return k2.h(null, this.f10023c.consumeSystemWindowInsets());
    }

    @Override // androidx.core.view.h2
    public final androidx.core.graphics.c j() {
        if (this.n == null) {
            WindowInsets windowInsets = this.f10023c;
            this.n = androidx.core.graphics.c.c(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.n;
    }

    @Override // androidx.core.view.h2
    public boolean o() {
        return this.f10023c.isConsumed();
    }

    @Override // androidx.core.view.h2
    public void u(androidx.core.graphics.c cVar) {
        this.n = cVar;
    }

    public a2(k2 k2Var, WindowInsets windowInsets) {
        super(k2Var, windowInsets);
        this.n = null;
    }
}
