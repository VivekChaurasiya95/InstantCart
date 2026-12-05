package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends androidx.compose.ui.p implements androidx.compose.ui.node.w, androidx.compose.ui.layout.l {
    public static final t r = new t();
    public x o;
    public f.b p;
    public Orientation q;

    public final boolean a1(p pVar, int i2) {
        if (i2 == 5 || i2 == 6) {
            if (this.q == Orientation.Horizontal) {
                return false;
            }
        } else if (i2 == 3 || i2 == 4) {
            if (this.q == Orientation.Vertical) {
                return false;
            }
        } else if (i2 != 1 && i2 != 2) {
            defpackage.e.f("Lazy list does not support beyond bounds layout for the specified direction");
            return false;
        }
        if (b1(i2)) {
            if (pVar.b >= this.o.b() - 1) {
                return false;
            }
        } else if (pVar.f4039a <= 0) {
            return false;
        }
        return true;
    }

    public final boolean b1(int i2) {
        if (i2 == 1) {
            return false;
        }
        if (i2 == 2) {
            return true;
        }
        if (i2 == 5) {
            return false;
        }
        if (i2 == 6) {
            return true;
        }
        if (i2 == 3) {
            int i3 = u.f4076a[androidx.compose.ui.node.k.j(this).A.ordinal()];
            if (i3 == 1) {
                return false;
            }
            if (i3 == 2) {
                return true;
            }
            androidx.work.impl.model.p.j();
            return false;
        }
        if (i2 != 4) {
            defpackage.e.f("Lazy list does not support beyond bounds layout for the specified direction");
            return false;
        }
        int i4 = u.f4076a[androidx.compose.ui.node.k.j(this).A.ordinal()];
        if (i4 == 1) {
            return true;
        }
        if (i4 == 2) {
            return false;
        }
        androidx.work.impl.model.p.j();
        return false;
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new s(t1VarR, 0));
    }
}
