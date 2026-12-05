package in.swiggy.android.tejas.commons.instamart.grid.models;

import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final Long count;
    private final Dimension height;
    private final String placeholderAssetId;
    private final Dimension width;

    public b(String str, Long l2, Dimension dimension, Dimension dimension2) {
        this.placeholderAssetId = str;
        this.count = l2;
        this.width = dimension;
        this.height = dimension2;
    }

    public final Long a() {
        return this.count;
    }

    public final Dimension b() {
        return this.height;
    }

    public final String c() {
        return this.placeholderAssetId;
    }

    public final Dimension d() {
        return this.width;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.placeholderAssetId, bVar.placeholderAssetId) && Intrinsics.e(this.count, bVar.count) && Intrinsics.e(this.width, bVar.width) && Intrinsics.e(this.height, bVar.height);
    }

    public final int hashCode() {
        String str = this.placeholderAssetId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l2 = this.count;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Dimension dimension = this.width;
        int iHashCode3 = (iHashCode2 + (dimension == null ? 0 : dimension.hashCode())) * 31;
        Dimension dimension2 = this.height;
        return iHashCode3 + (dimension2 != null ? dimension2.hashCode() : 0);
    }

    public final String toString() {
        return "ItemPlaceholderStyle(placeholderAssetId=" + this.placeholderAssetId + ", count=" + this.count + ", width=" + this.width + ", height=" + this.height + ")";
    }

    public b() {
        this(null, null, null, null);
    }
}
