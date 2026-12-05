package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f73205a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73206c;

    public m(ArrayList arrayList, boolean z, int i2) {
        this.f73205a = arrayList;
        this.b = z;
        this.f73206c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f73205a.equals(mVar.f73205a) && this.b == mVar.b && this.f73206c == mVar.f73206c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f73206c) + defpackage.w.c(this.f73205a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalMenuItemPriceComparisonUiModel(items=");
        sb.append(this.f73205a);
        sb.append(", animationEnabled=");
        sb.append(this.b);
        sb.append(", flipMaxCount=");
        return androidx.camera.camera2.internal.l.r(sb, this.f73206c, ")");
    }
}
