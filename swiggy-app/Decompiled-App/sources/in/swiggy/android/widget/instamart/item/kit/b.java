package in.swiggy.android.widget.instamart.item.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74365a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f74367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridItemOrdering f74368e;

    public b(int i2, int i3, int i4, int i5, GridItemOrdering gridItemOrdering) {
        gridItemOrdering.getClass();
        this.f74365a = i2;
        this.b = i3;
        this.f74366c = i4;
        this.f74367d = i5;
        this.f74368e = gridItemOrdering;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f74365a == bVar.f74365a && this.b == bVar.b && this.f74366c == bVar.f74366c && this.f74367d == bVar.f74367d && this.f74368e == bVar.f74368e;
    }

    public final int hashCode() {
        return this.f74368e.hashCode() + l.b(this.f74367d, l.b(this.f74366c, l.b(this.b, Integer.hashCode(this.f74365a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("GridItemPositionParams(numRows=", ", numColumns=", this.f74365a, this.b, ", itemPos=");
        l.B(this.f74366c, this.f74367d, ", itemVerticalPos=", ", itemOrdering=", sbU);
        sbU.append(this.f74368e);
        sbU.append(")");
        return sbU.toString();
    }

    public /* synthetic */ b(int i2, int i3, int i4, int i5) {
        this(i2, i3, i4, i5, GridItemOrdering.COLUMN_WISE);
    }
}
