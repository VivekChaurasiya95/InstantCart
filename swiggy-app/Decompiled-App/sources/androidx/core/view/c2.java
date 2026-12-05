package androidx.core.view;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class c2 extends b2 {
    public androidx.core.graphics.c o;
    public androidx.core.graphics.c p;
    public androidx.core.graphics.c q;

    public c2(k2 k2Var, WindowInsets windowInsets) {
        super(k2Var, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // androidx.core.view.h2
    public androidx.core.graphics.c i() {
        if (this.p == null) {
            this.p = androidx.core.graphics.c.d(this.f10023c.getMandatorySystemGestureInsets());
        }
        return this.p;
    }

    @Override // androidx.core.view.h2
    public androidx.core.graphics.c k() {
        if (this.o == null) {
            this.o = androidx.core.graphics.c.d(this.f10023c.getSystemGestureInsets());
        }
        return this.o;
    }

    @Override // androidx.core.view.h2
    public androidx.core.graphics.c m() {
        if (this.q == null) {
            this.q = androidx.core.graphics.c.d(this.f10023c.getTappableElementInsets());
        }
        return this.q;
    }

    @Override // androidx.core.view.z1, androidx.core.view.h2
    public k2 n(int i2, int i3, int i4, int i5) {
        return k2.h(null, this.f10023c.inset(i2, i3, i4, i5));
    }

    @Override // androidx.core.view.a2, androidx.core.view.h2
    public void u(androidx.core.graphics.c cVar) {
    }

    public c2(k2 k2Var, c2 c2Var) {
        super(k2Var, c2Var);
        this.o = null;
        this.p = null;
        this.q = null;
    }
}
