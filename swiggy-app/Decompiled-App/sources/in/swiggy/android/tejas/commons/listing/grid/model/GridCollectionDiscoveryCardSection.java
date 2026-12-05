package in.swiggy.android.tejas.commons.listing.grid.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JC\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u001aHÖ\u0001J\t\u0010&\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridCollectionDiscoveryCardSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "info", "", "Lin/swiggy/android/tejas/commons/listing/grid/model/CollectionDiscoveryCard;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "cardCornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "collectionListText", "", "viewMoreCard", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridImageItem;", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/GridImageItem;)V", "getInfo", "()Ljava/util/List;", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getCardCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getCollectionListText", "()Ljava/lang/String;", "getViewMoreCard", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridImageItem;", "getItemsCount", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridCollectionDiscoveryCardSection extends GridWidgetItem {

    @NotNull
    private final CornerRadius cardCornerRadius;

    @NotNull
    private final String collectionListText;

    @NotNull
    private final List<CollectionDiscoveryCard> info;

    @NotNull
    private final ItemStyle style;
    private final GridImageItem viewMoreCard;

    public GridCollectionDiscoveryCardSection(@NotNull List<CollectionDiscoveryCard> list, @NotNull ItemStyle itemStyle, @NotNull CornerRadius cornerRadius, @NotNull String str, GridImageItem gridImageItem) {
        list.getClass();
        itemStyle.getClass();
        cornerRadius.getClass();
        str.getClass();
        this.info = list;
        this.style = itemStyle;
        this.cardCornerRadius = cornerRadius;
        this.collectionListText = str;
        this.viewMoreCard = gridImageItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridCollectionDiscoveryCardSection copy$default(GridCollectionDiscoveryCardSection gridCollectionDiscoveryCardSection, List list, ItemStyle itemStyle, CornerRadius cornerRadius, String str, GridImageItem gridImageItem, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = gridCollectionDiscoveryCardSection.info;
        }
        if ((i2 & 2) != 0) {
            itemStyle = gridCollectionDiscoveryCardSection.style;
        }
        if ((i2 & 4) != 0) {
            cornerRadius = gridCollectionDiscoveryCardSection.cardCornerRadius;
        }
        if ((i2 & 8) != 0) {
            str = gridCollectionDiscoveryCardSection.collectionListText;
        }
        if ((i2 & 16) != 0) {
            gridImageItem = gridCollectionDiscoveryCardSection.viewMoreCard;
        }
        GridImageItem gridImageItem2 = gridImageItem;
        CornerRadius cornerRadius2 = cornerRadius;
        return gridCollectionDiscoveryCardSection.copy(list, itemStyle, cornerRadius2, str, gridImageItem2);
    }

    @NotNull
    public final List<CollectionDiscoveryCard> component1() {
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
    public final String getCollectionListText() {
        return this.collectionListText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GridImageItem getViewMoreCard() {
        return this.viewMoreCard;
    }

    @NotNull
    public final GridCollectionDiscoveryCardSection copy(@NotNull List<CollectionDiscoveryCard> info, @NotNull ItemStyle style, @NotNull CornerRadius cardCornerRadius, @NotNull String collectionListText, GridImageItem viewMoreCard) {
        info.getClass();
        style.getClass();
        cardCornerRadius.getClass();
        collectionListText.getClass();
        return new GridCollectionDiscoveryCardSection(info, style, cardCornerRadius, collectionListText, viewMoreCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridCollectionDiscoveryCardSection)) {
            return false;
        }
        GridCollectionDiscoveryCardSection gridCollectionDiscoveryCardSection = (GridCollectionDiscoveryCardSection) other;
        return Intrinsics.e(this.info, gridCollectionDiscoveryCardSection.info) && Intrinsics.e(this.style, gridCollectionDiscoveryCardSection.style) && Intrinsics.e(this.cardCornerRadius, gridCollectionDiscoveryCardSection.cardCornerRadius) && Intrinsics.e(this.collectionListText, gridCollectionDiscoveryCardSection.collectionListText) && Intrinsics.e(this.viewMoreCard, gridCollectionDiscoveryCardSection.viewMoreCard);
    }

    @NotNull
    public final CornerRadius getCardCornerRadius() {
        return this.cardCornerRadius;
    }

    @NotNull
    public final String getCollectionListText() {
        return this.collectionListText;
    }

    @NotNull
    public final List<CollectionDiscoveryCard> getInfo() {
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

    public final GridImageItem getViewMoreCard() {
        return this.viewMoreCard;
    }

    public int hashCode() {
        int iB = w.b((this.cardCornerRadius.hashCode() + ((this.style.hashCode() + (this.info.hashCode() * 31)) * 31)) * 31, 31, this.collectionListText);
        GridImageItem gridImageItem = this.viewMoreCard;
        return iB + (gridImageItem == null ? 0 : gridImageItem.hashCode());
    }

    @NotNull
    public String toString() {
        return "GridCollectionDiscoveryCardSection(info=" + this.info + ", style=" + this.style + ", cardCornerRadius=" + this.cardCornerRadius + ", collectionListText=" + this.collectionListText + ", viewMoreCard=" + this.viewMoreCard + ")";
    }

    public /* synthetic */ GridCollectionDiscoveryCardSection(List list, ItemStyle itemStyle, CornerRadius cornerRadius, String str, GridImageItem gridImageItem, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, itemStyle, cornerRadius, str, (i2 & 16) != 0 ? null : gridImageItem);
    }
}
