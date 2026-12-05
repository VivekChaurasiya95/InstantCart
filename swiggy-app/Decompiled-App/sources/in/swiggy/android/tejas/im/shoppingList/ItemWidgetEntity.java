package in.swiggy.android.tejas.im.shoppingList;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0002HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/im/shoppingList/ItemWidgetEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "data", "viewType", "Lin/swiggy/android/tejas/im/shoppingList/ItemWidgetViewType;", "<init>", "(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Lin/swiggy/android/tejas/im/shoppingList/ItemWidgetViewType;)V", "getData", "()Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "getViewType", "()Lin/swiggy/android/tejas/im/shoppingList/ItemWidgetViewType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ItemWidgetEntity extends ListingCardEntity<IMProductWithAnalytics> {

    @NotNull
    private final IMProductWithAnalytics data;

    @NotNull
    private final ItemWidgetViewType viewType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemWidgetEntity(@NotNull IMProductWithAnalytics iMProductWithAnalytics, @NotNull ItemWidgetViewType itemWidgetViewType) {
        super(null, null, false, null, 15, null);
        iMProductWithAnalytics.getClass();
        itemWidgetViewType.getClass();
        this.data = iMProductWithAnalytics;
        this.viewType = itemWidgetViewType;
    }

    public static /* synthetic */ ItemWidgetEntity copy$default(ItemWidgetEntity itemWidgetEntity, IMProductWithAnalytics iMProductWithAnalytics, ItemWidgetViewType itemWidgetViewType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            iMProductWithAnalytics = itemWidgetEntity.data;
        }
        if ((i2 & 2) != 0) {
            itemWidgetViewType = itemWidgetEntity.viewType;
        }
        return itemWidgetEntity.copy(iMProductWithAnalytics, itemWidgetViewType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IMProductWithAnalytics getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ItemWidgetViewType getViewType() {
        return this.viewType;
    }

    @NotNull
    public final ItemWidgetEntity copy(@NotNull IMProductWithAnalytics data, @NotNull ItemWidgetViewType viewType) {
        data.getClass();
        viewType.getClass();
        return new ItemWidgetEntity(data, viewType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemWidgetEntity)) {
            return false;
        }
        ItemWidgetEntity itemWidgetEntity = (ItemWidgetEntity) other;
        return Intrinsics.e(this.data, itemWidgetEntity.data) && this.viewType == itemWidgetEntity.viewType;
    }

    @NotNull
    public final ItemWidgetViewType getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        return this.viewType.hashCode() + (this.data.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "ItemWidgetEntity(data=" + this.data + ", viewType=" + this.viewType + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public IMProductWithAnalytics getData() {
        return this.data;
    }

    public /* synthetic */ ItemWidgetEntity(IMProductWithAnalytics iMProductWithAnalytics, ItemWidgetViewType itemWidgetViewType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iMProductWithAnalytics, (i2 & 2) != 0 ? ItemWidgetViewType.INVALID : itemWidgetViewType);
    }
}
