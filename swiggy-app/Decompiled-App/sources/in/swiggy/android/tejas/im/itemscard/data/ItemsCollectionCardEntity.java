package in.swiggy.android.tejas.im.itemscard.data;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.IConsumeParentWidgetStyling;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\nR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/im/itemscard/data/ItemsCollectionCardEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/im/itemscard/data/a;", "Lin/swiggy/android/tejas/commons/listing/grid/model/IConsumeParentWidgetStyling;", "data", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;", "parentStyling", "<init>", "(Lin/swiggy/android/tejas/im/itemscard/data/a;Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;)V", "component1", "()Lin/swiggy/android/tejas/im/itemscard/data/a;", "component2", "()Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;", "copy", "(Lin/swiggy/android/tejas/im/itemscard/data/a;Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;)Lin/swiggy/android/tejas/im/itemscard/data/ItemsCollectionCardEntity;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/im/itemscard/data/a;", "getData", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;", "getParentStyling", "setParentStyling", "(Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ItemsCollectionCardEntity extends ListingCardEntity<a> implements IConsumeParentWidgetStyling {

    @NotNull
    private final a data;
    private CardListStyle parentStyling;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemsCollectionCardEntity(@NotNull a aVar, CardListStyle cardListStyle) {
        super(null, null, false, null, 15, null);
        aVar.getClass();
        this.data = aVar;
        this.parentStyling = cardListStyle;
    }

    public static /* synthetic */ ItemsCollectionCardEntity copy$default(ItemsCollectionCardEntity itemsCollectionCardEntity, a aVar, CardListStyle cardListStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            aVar = itemsCollectionCardEntity.data;
        }
        if ((i2 & 2) != 0) {
            cardListStyle = itemsCollectionCardEntity.parentStyling;
        }
        return itemsCollectionCardEntity.copy(aVar, cardListStyle);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final a getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CardListStyle getParentStyling() {
        return this.parentStyling;
    }

    @NotNull
    public final ItemsCollectionCardEntity copy(@NotNull a data, CardListStyle parentStyling) {
        data.getClass();
        return new ItemsCollectionCardEntity(data, parentStyling);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemsCollectionCardEntity)) {
            return false;
        }
        ItemsCollectionCardEntity itemsCollectionCardEntity = (ItemsCollectionCardEntity) other;
        return Intrinsics.e(this.data, itemsCollectionCardEntity.data) && Intrinsics.e(this.parentStyling, itemsCollectionCardEntity.parentStyling);
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IConsumeParentWidgetStyling
    public CardListStyle getParentStyling() {
        return this.parentStyling;
    }

    public int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        CardListStyle cardListStyle = this.parentStyling;
        return iHashCode + (cardListStyle == null ? 0 : cardListStyle.hashCode());
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IConsumeParentWidgetStyling
    public void setParentStyling(CardListStyle cardListStyle) {
        this.parentStyling = cardListStyle;
    }

    @NotNull
    public String toString() {
        return "ItemsCollectionCardEntity(data=" + this.data + ", parentStyling=" + this.parentStyling + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public a getData() {
        return this.data;
    }

    public /* synthetic */ ItemsCollectionCardEntity(a aVar, CardListStyle cardListStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i2 & 2) != 0 ? null : cardListStyle);
    }
}
