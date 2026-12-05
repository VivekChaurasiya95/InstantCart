package in.swiggy.android.tejas.feature.menu.header.model;

import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final String creativeId;
    private final CreativeType creativeType;
    private final List<DynamicInfoV2> dynamicInfoV2;
    private final FavouriteItemStyle style;

    public b(String str, FavouriteItemStyle favouriteItemStyle, CreativeType creativeType, List list) {
        str.getClass();
        this.creativeId = str;
        this.style = favouriteItemStyle;
        this.creativeType = creativeType;
        this.dynamicInfoV2 = list;
    }

    public final String a() {
        return this.creativeId;
    }

    public final CreativeType b() {
        return this.creativeType;
    }

    public final List c() {
        return this.dynamicInfoV2;
    }

    public final FavouriteItemStyle d() {
        return this.style;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.creativeId, bVar.creativeId) && Intrinsics.e(this.style, bVar.style) && this.creativeType == bVar.creativeType && Intrinsics.e(this.dynamicInfoV2, bVar.dynamicInfoV2);
    }

    public final int hashCode() {
        int iHashCode = this.creativeId.hashCode() * 31;
        FavouriteItemStyle favouriteItemStyle = this.style;
        int iHashCode2 = (iHashCode + (favouriteItemStyle == null ? 0 : favouriteItemStyle.hashCode())) * 31;
        CreativeType creativeType = this.creativeType;
        int iHashCode3 = (iHashCode2 + (creativeType == null ? 0 : creativeType.hashCode())) * 31;
        List<DynamicInfoV2> list = this.dynamicInfoV2;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ItemCategoryCreative(creativeId=" + this.creativeId + ", style=" + this.style + ", creativeType=" + this.creativeType + ", dynamicInfoV2=" + this.dynamicInfoV2 + ")";
    }
}
