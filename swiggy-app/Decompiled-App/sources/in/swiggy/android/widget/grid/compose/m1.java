package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f71666a;
    public final l1 b;

    public m1(l1 l1Var, l1 l1Var2) {
        this.f71666a = l1Var;
        this.b = l1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return Intrinsics.e(this.f71666a, m1Var.f71666a) && Intrinsics.e(this.b, m1Var.b);
    }

    public final int hashCode() {
        l1 l1Var = this.f71666a;
        int iHashCode = (l1Var == null ? 0 : l1Var.hashCode()) * 31;
        l1 l1Var2 = this.b;
        return iHashCode + (l1Var2 != null ? l1Var2.hashCode() : 0);
    }

    public final String toString() {
        return "GridSeparatorsUiModel(top=" + this.f71666a + ", bottom=" + this.b + ")";
    }
}
