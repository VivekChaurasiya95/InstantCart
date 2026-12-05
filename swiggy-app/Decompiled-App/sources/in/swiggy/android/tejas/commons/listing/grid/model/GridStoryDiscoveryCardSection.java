package in.swiggy.android.tejas.commons.listing.grid.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0016HÖ\u0001J\t\u0010 \u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridStoryDiscoveryCardSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "info", "", "", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "cardCornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "collectionId", "", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Ljava/lang/String;)V", "getInfo", "()Ljava/util/List;", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getCardCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getCollectionId", "()Ljava/lang/String;", "getItemsCount", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridStoryDiscoveryCardSection extends GridWidgetItem {

    @NotNull
    private final CornerRadius cardCornerRadius;

    @NotNull
    private final String collectionId;

    @NotNull
    private final List<Object> info;

    @NotNull
    private final ItemStyle style;

    public GridStoryDiscoveryCardSection(@NotNull List<? extends Object> list, @NotNull ItemStyle itemStyle, @NotNull CornerRadius cornerRadius, @NotNull String str) {
        list.getClass();
        itemStyle.getClass();
        cornerRadius.getClass();
        str.getClass();
        this.info = list;
        this.style = itemStyle;
        this.cardCornerRadius = cornerRadius;
        this.collectionId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridStoryDiscoveryCardSection copy$default(GridStoryDiscoveryCardSection gridStoryDiscoveryCardSection, List list, ItemStyle itemStyle, CornerRadius cornerRadius, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = gridStoryDiscoveryCardSection.info;
        }
        if ((i2 & 2) != 0) {
            itemStyle = gridStoryDiscoveryCardSection.style;
        }
        if ((i2 & 4) != 0) {
            cornerRadius = gridStoryDiscoveryCardSection.cardCornerRadius;
        }
        if ((i2 & 8) != 0) {
            str = gridStoryDiscoveryCardSection.collectionId;
        }
        return gridStoryDiscoveryCardSection.copy(list, itemStyle, cornerRadius, str);
    }

    @NotNull
    public final List<Object> component1() {
        return this.info;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ItemStyle getStyle() {
        return this.style;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CornerRadius getCardCornerRadius() {
        return this.cardCornerRadius;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    public final GridStoryDiscoveryCardSection copy(@NotNull List<? extends Object> info, @NotNull ItemStyle style, @NotNull CornerRadius cardCornerRadius, @NotNull String collectionId) {
        info.getClass();
        style.getClass();
        cardCornerRadius.getClass();
        collectionId.getClass();
        return new GridStoryDiscoveryCardSection(info, style, cardCornerRadius, collectionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridStoryDiscoveryCardSection)) {
            return false;
        }
        GridStoryDiscoveryCardSection gridStoryDiscoveryCardSection = (GridStoryDiscoveryCardSection) other;
        return Intrinsics.e(this.info, gridStoryDiscoveryCardSection.info) && Intrinsics.e(this.style, gridStoryDiscoveryCardSection.style) && Intrinsics.e(this.cardCornerRadius, gridStoryDiscoveryCardSection.cardCornerRadius) && Intrinsics.e(this.collectionId, gridStoryDiscoveryCardSection.collectionId);
    }

    @NotNull
    public final CornerRadius getCardCornerRadius() {
        return this.cardCornerRadius;
    }

    @NotNull
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    public final List<Object> getInfo() {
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
        return this.collectionId.hashCode() + ((this.cardCornerRadius.hashCode() + ((this.style.hashCode() + (this.info.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "GridStoryDiscoveryCardSection(info=" + this.info + ", style=" + this.style + ", cardCornerRadius=" + this.cardCornerRadius + ", collectionId=" + this.collectionId + ")";
    }
}
