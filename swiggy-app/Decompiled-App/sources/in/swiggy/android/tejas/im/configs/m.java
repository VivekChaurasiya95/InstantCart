package in.swiggy.android.tejas.im.configs;

import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class m {

    @NotNull
    private final String imageId;
    private final ItemStyle imageStyle = null;

    public m(String str) {
        this.imageId = str;
    }

    public final String a() {
        return this.imageId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.imageId, mVar.imageId) && Intrinsics.e(this.imageStyle, mVar.imageStyle);
    }

    public final int hashCode() {
        int iHashCode = this.imageId.hashCode() * 31;
        ItemStyle itemStyle = this.imageStyle;
        return iHashCode + (itemStyle == null ? 0 : itemStyle.hashCode());
    }

    public final String toString() {
        return "ReelHeaderInfo(imageId=" + this.imageId + ", imageStyle=" + this.imageStyle + ")";
    }
}
