package in.swiggy.android.widget.grid.dish.first.compose.kit;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f72160a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f72161c;

    public f0(ArrayList arrayList, boolean z, int i2) {
        this.f72160a = arrayList;
        this.b = z;
        this.f72161c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f72160a.equals(f0Var.f72160a) && this.b == f0Var.b && this.f72161c == f0Var.f72161c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f72161c) + defpackage.w.c(this.f72160a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GridDishFirstToingV2PriceComparisonUi(items=");
        sb.append(this.f72160a);
        sb.append(", animationEnabled=");
        sb.append(this.b);
        sb.append(", flipMaxCount=");
        return androidx.camera.camera2.internal.l.r(sb, this.f72161c, ")");
    }
}
