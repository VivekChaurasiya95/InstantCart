package in.swiggy.android.tejas.feature.home.model.stackedwidget;

import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class h {
    private final Dimension height;
    private final Dimension width;

    public h(Dimension dimension, Dimension dimension2) {
        this.width = dimension;
        this.height = dimension2;
    }

    public final Dimension a() {
        return this.height;
    }

    public final Dimension b() {
        return this.width;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.width, hVar.width) && Intrinsics.e(this.height, hVar.height);
    }

    public final int hashCode() {
        Dimension dimension = this.width;
        int iHashCode = (dimension == null ? 0 : dimension.hashCode()) * 31;
        Dimension dimension2 = this.height;
        return iHashCode + (dimension2 != null ? dimension2.hashCode() : 0);
    }

    public final String toString() {
        return "TabItemImageSize(width=" + this.width + ", height=" + this.height + ")";
    }
}
