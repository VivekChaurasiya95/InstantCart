package in.swiggy.android.tejas.commons.listing.grid.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridBannerSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "info", "", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridBannerItem;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;)V", "getInfo", "()Ljava/util/List;", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getItemsCount", "", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridBannerSection extends GridWidgetItem {

    @NotNull
    private final List<GridBannerItem> info;

    @NotNull
    private final ItemStyle style;

    public GridBannerSection(@NotNull List<GridBannerItem> list, @NotNull ItemStyle itemStyle) {
        list.getClass();
        itemStyle.getClass();
        this.info = list;
        this.style = itemStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridBannerSection copy$default(GridBannerSection gridBannerSection, List list, ItemStyle itemStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = gridBannerSection.info;
        }
        if ((i2 & 2) != 0) {
            itemStyle = gridBannerSection.style;
        }
        return gridBannerSection.copy(list, itemStyle);
    }

    @NotNull
    public final List<GridBannerItem> component1() {
        return this.info;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ItemStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final GridBannerSection copy(@NotNull List<GridBannerItem> info, @NotNull ItemStyle style) {
        info.getClass();
        style.getClass();
        return new GridBannerSection(info, style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridBannerSection)) {
            return false;
        }
        GridBannerSection gridBannerSection = (GridBannerSection) other;
        return Intrinsics.e(this.info, gridBannerSection.info) && Intrinsics.e(this.style, gridBannerSection.style);
    }

    @NotNull
    public final List<GridBannerItem> getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public int getItemsCount() {
        return this.info.size();
    }

    @NotNull
    public final ItemStyle getStyle() {
        return this.style;
    }

    public int hashCode() {
        return this.style.hashCode() + (this.info.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "GridBannerSection(info=" + this.info + ", style=" + this.style + ")";
    }
}
