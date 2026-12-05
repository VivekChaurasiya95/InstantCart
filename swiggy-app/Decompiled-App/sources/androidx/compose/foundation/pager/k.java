package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.t0;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4396a;

    public k(float f2) {
        this.f4396a = f2;
    }

    @Override // androidx.compose.foundation.pager.l
    public final int a(t0 t0Var, int i2) {
        return t0Var.b.S(this.f4396a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        return androidx.compose.ui.unit.g.c(this.f4396a, ((k) obj).f4396a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f4396a);
    }
}
