package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class x5 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ItemCategoryCreative.CreativeType> protoAdapter = ItemCategoryCreative.CreativeType.ADAPTER;
        if (i2 == 0) {
            return ItemCategoryCreative.CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ItemCategoryCreative.CreativeType.Unrecognized(i2) : ItemCategoryCreative.CreativeType.CREATIVE_TYPE_LOTTIE.INSTANCE;
        }
        return ItemCategoryCreative.CreativeType.CREATIVE_TYPE_IMAGE.INSTANCE;
    }
}
