package in.swiggy.android.tejas.commons.listing.grid.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.im.v1.ItemCollectionCard;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridCategoryCollectionSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "info", "", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridCategoryCollectionItem;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "viewType", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;)V", "getInfo", "()Ljava/util/List;", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getViewType", "()Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "getItemsCount", "", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridCategoryCollectionSection extends GridWidgetItem {

    @NotNull
    private final List<GridCategoryCollectionItem> info;

    @NotNull
    private final ItemStyle style;

    @NotNull
    private final ItemCollectionCard.ViewType viewType;

    public GridCategoryCollectionSection(@NotNull List<GridCategoryCollectionItem> list, @NotNull ItemStyle itemStyle, @NotNull ItemCollectionCard.ViewType viewType) {
        list.getClass();
        itemStyle.getClass();
        viewType.getClass();
        this.info = list;
        this.style = itemStyle;
        this.viewType = viewType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridCategoryCollectionSection copy$default(GridCategoryCollectionSection gridCategoryCollectionSection, List list, ItemStyle itemStyle, ItemCollectionCard.ViewType viewType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = gridCategoryCollectionSection.info;
        }
        if ((i2 & 2) != 0) {
            itemStyle = gridCategoryCollectionSection.style;
        }
        if ((i2 & 4) != 0) {
            viewType = gridCategoryCollectionSection.viewType;
        }
        return gridCategoryCollectionSection.copy(list, itemStyle, viewType);
    }

    @NotNull
    public final List<GridCategoryCollectionItem> component1() {
        return this.info;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ItemStyle getStyle() {
        return this.style;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ItemCollectionCard.ViewType getViewType() {
        return this.viewType;
    }

    @NotNull
    public final GridCategoryCollectionSection copy(@NotNull List<GridCategoryCollectionItem> info, @NotNull ItemStyle style, @NotNull ItemCollectionCard.ViewType viewType) {
        info.getClass();
        style.getClass();
        viewType.getClass();
        return new GridCategoryCollectionSection(info, style, viewType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridCategoryCollectionSection)) {
            return false;
        }
        GridCategoryCollectionSection gridCategoryCollectionSection = (GridCategoryCollectionSection) other;
        return Intrinsics.e(this.info, gridCategoryCollectionSection.info) && Intrinsics.e(this.style, gridCategoryCollectionSection.style) && Intrinsics.e(this.viewType, gridCategoryCollectionSection.viewType);
    }

    @NotNull
    public final List<GridCategoryCollectionItem> getInfo() {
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

    @NotNull
    public final ItemCollectionCard.ViewType getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        return this.viewType.hashCode() + ((this.style.hashCode() + (this.info.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "GridCategoryCollectionSection(info=" + this.info + ", style=" + this.style + ", viewType=" + this.viewType + ")";
    }
}
