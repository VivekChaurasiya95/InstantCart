package in.swiggy.android.tejas.im.grid.transformers;

import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/im/grid/transformers/InstamartItemsViewTypeTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;)Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartItemsViewTypeTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public ItemWidgetType transform(@NotNull ItemCollectionCard.ViewType t) {
        t.getClass();
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_INVALID;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_YGTI.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_YGTI;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_OPEN_ITEM_COLLECTION.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_OPEN_ITEM_COLLECTION;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_YGTI_V2.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_YGTI_V2;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_YGTI_CROSS_SELL.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_YGTI_CROSS_SELL;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_THREE_COLUMN_CARD.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_THREE_COLUMN_CARD;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_TOP_N_ITEMS.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_TOP_N_ITEMS;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_OPEN_ITEM_COLLECTION_V3.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_OPEN_ITEM_COLLECTION_V3;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_OIC_V3_FULL_WIDTH.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_OIC_V3_FULL_WIDTH;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_GIFTING_ITEM_SMALL.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_GIFTING_ITEM_SMALL;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_OPEN_ITEM_COLLECTION_FESTIVE;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_OPEN_ITEM_COLLECTION_FESTIVE_V2;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_OIC_V4.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_OIC_V4;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_OIC_V4_LITE.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_OIC_V4_LITE;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_STEAL_DEAL_ITEM.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_STEAL_DEAL_ITEM;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_SAMPLE_ITEM.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_SAMPLE_ITEM;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_PASS_ITEM_SELECTION.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_PASS_ITEM_SELECTION;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_OIC_V4_PRICE_FIRST.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V4_PRICE_FIRST.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V4_PRICE_FIRST;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2_PRICE_FIRST.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_OPEN_ITEM_COLLECTION_FESTIVE_V2_PRICE_FIRST;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_PASS_ITEM_SELECTION_PRICE_FIRST.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_PASS_ITEM_SELECTION_PRICE_FIRST;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_PASS_ITEM_SELECTION_V2.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_PASS_ITEM_SELECTION_V2;
        }
        if (Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_BXGY_FREEBIE.INSTANCE)) {
            return ItemWidgetType.VIEW_TYPE_BXGY_FREEBIE;
        }
        return Intrinsics.e(t, ItemCollectionCard.ViewType.VIEW_TYPE_HORIZONTAL_ITEM_TILE.INSTANCE) ? ItemWidgetType.VIEW_TYPE_HORIZONTAL_ITEM_TILE : ItemWidgetType.VIEW_TYPE_INVALID;
    }
}
