package in.swiggy.android.widget.grid.dish.first.compose.kit;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f72268a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f72269c;

    public w(ArrayList arrayList, boolean z, int i2) {
        this.f72268a = arrayList;
        this.b = z;
        this.f72269c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f72268a.equals(wVar.f72268a) && this.b == wVar.b && this.f72269c == wVar.f72269c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f72269c) + defpackage.w.c(this.f72268a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GridDishFirstToingBoldV2PriceComparisonUi(items=");
        sb.append(this.f72268a);
        sb.append(", isAnimationEnabled=");
        sb.append(this.b);
        sb.append(", flipMaxCount=");
        return androidx.camera.camera2.internal.l.r(sb, this.f72269c, ")");
    }
}
