package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GridSkuCollectionsSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "skuDataList", "", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/SkuData;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "vendorInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorInfo;", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorInfo;)V", "getSkuDataList", "()Ljava/util/List;", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "getVendorInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorInfo;", "getItemsCount", "", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridSkuCollectionsSection extends GridWidgetItem {

    @NotNull
    private final List<SkuData> skuDataList;
    private final FavouriteItemStyle style;
    private final VendorInfo vendorInfo;

    public GridSkuCollectionsSection(@NotNull List<SkuData> list, FavouriteItemStyle favouriteItemStyle, VendorInfo vendorInfo) {
        list.getClass();
        this.skuDataList = list;
        this.style = favouriteItemStyle;
        this.vendorInfo = vendorInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridSkuCollectionsSection copy$default(GridSkuCollectionsSection gridSkuCollectionsSection, List list, FavouriteItemStyle favouriteItemStyle, VendorInfo vendorInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = gridSkuCollectionsSection.skuDataList;
        }
        if ((i2 & 2) != 0) {
            favouriteItemStyle = gridSkuCollectionsSection.style;
        }
        if ((i2 & 4) != 0) {
            vendorInfo = gridSkuCollectionsSection.vendorInfo;
        }
        return gridSkuCollectionsSection.copy(list, favouriteItemStyle, vendorInfo);
    }

    @NotNull
    public final List<SkuData> component1() {
        return this.skuDataList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FavouriteItemStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VendorInfo getVendorInfo() {
        return this.vendorInfo;
    }

    @NotNull
    public final GridSkuCollectionsSection copy(@NotNull List<SkuData> skuDataList, FavouriteItemStyle style, VendorInfo vendorInfo) {
        skuDataList.getClass();
        return new GridSkuCollectionsSection(skuDataList, style, vendorInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridSkuCollectionsSection)) {
            return false;
        }
        GridSkuCollectionsSection gridSkuCollectionsSection = (GridSkuCollectionsSection) other;
        return Intrinsics.e(this.skuDataList, gridSkuCollectionsSection.skuDataList) && Intrinsics.e(this.style, gridSkuCollectionsSection.style) && Intrinsics.e(this.vendorInfo, gridSkuCollectionsSection.vendorInfo);
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public int getItemsCount() {
        return this.skuDataList.size();
    }

    @NotNull
    public final List<SkuData> getSkuDataList() {
        return this.skuDataList;
    }

    public final FavouriteItemStyle getStyle() {
        return this.style;
    }

    public final VendorInfo getVendorInfo() {
        return this.vendorInfo;
    }

    public int hashCode() {
        int iHashCode = this.skuDataList.hashCode() * 31;
        FavouriteItemStyle favouriteItemStyle = this.style;
        int iHashCode2 = (iHashCode + (favouriteItemStyle == null ? 0 : favouriteItemStyle.hashCode())) * 31;
        VendorInfo vendorInfo = this.vendorInfo;
        return iHashCode2 + (vendorInfo != null ? vendorInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GridSkuCollectionsSection(skuDataList=" + this.skuDataList + ", style=" + this.style + ", vendorInfo=" + this.vendorInfo + ")";
    }
}
