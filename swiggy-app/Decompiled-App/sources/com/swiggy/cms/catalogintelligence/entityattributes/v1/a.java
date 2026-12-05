package com.swiggy.cms.catalogintelligence.entityattributes.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ItemCartCategoryType> protoAdapter = ItemCartCategoryType.ADAPTER;
        if (i2 == 0) {
            return ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ItemCartCategoryType.Unrecognized(i2) : ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_SOLO.INSTANCE;
        }
        return ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_AFFORDABLE.INSTANCE;
    }
}
