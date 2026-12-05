package androidx.compose.foundation.text;

/* JADX INFO: loaded from: classes.dex */
public final class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.x0 f4920a;
    public androidx.compose.ui.layout.c0 b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.layout.c0 f4921c;

    public m2(androidx.compose.ui.text.x0 x0Var, androidx.compose.ui.layout.c0 c0Var) {
        this.f4920a = x0Var;
        this.f4921c = c0Var;
    }

    public final long a(long j2) {
        androidx.compose.ui.geometry.c cVarG;
        androidx.compose.ui.layout.c0 c0Var = this.b;
        androidx.compose.ui.geometry.c cVar = androidx.compose.ui.geometry.c.f6992e;
        if (c0Var != null) {
            if (c0Var.f()) {
                androidx.compose.ui.layout.c0 c0Var2 = this.f4921c;
                cVarG = c0Var2 != null ? c0Var2.G(c0Var, true) : null;
            } else {
                cVarG = cVar;
            }
            if (cVarG != null) {
                cVar = cVarG;
            }
        }
        return in.swiggy.android.widget.multisizemxn.item.n.e(j2, cVar);
    }

    public final int b(long j2, boolean z) {
        if (z) {
            j2 = a(j2);
        }
        return this.f4920a.b.g(d(j2));
    }

    public final boolean c(long j2) {
        long jD = d(a(j2));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jD));
        androidx.compose.ui.text.x0 x0Var = this.f4920a;
        int iE = x0Var.b.e(fIntBitsToFloat);
        int i2 = (int) (jD >> 32);
        return Float.intBitsToFloat(i2) >= x0Var.e(iE) && Float.intBitsToFloat(i2) <= x0Var.f(iE);
    }

    public final long d(long j2) {
        androidx.compose.ui.layout.c0 c0Var;
        androidx.compose.ui.layout.c0 c0Var2 = this.b;
        if (c0Var2 != null) {
            if (!c0Var2.f()) {
                c0Var2 = null;
            }
            if (c0Var2 != null && (c0Var = this.f4921c) != null) {
                androidx.compose.ui.layout.c0 c0Var3 = c0Var.f() ? c0Var : null;
                if (c0Var3 != null) {
                    return c0Var2.d(c0Var3, j2);
                }
            }
        }
        return j2;
    }

    public final long e(long j2) {
        androidx.compose.ui.layout.c0 c0Var;
        androidx.compose.ui.layout.c0 c0Var2 = this.b;
        if (c0Var2 != null) {
            if (!c0Var2.f()) {
                c0Var2 = null;
            }
            if (c0Var2 != null && (c0Var = this.f4921c) != null) {
                androidx.compose.ui.layout.c0 c0Var3 = c0Var.f() ? c0Var : null;
                if (c0Var3 != null) {
                    return c0Var3.d(c0Var2, j2);
                }
            }
        }
        return j2;
    }
}
