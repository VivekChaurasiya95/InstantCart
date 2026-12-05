package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class n2 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<DineoutRestaurantInfo.ContentAlignment> protoAdapter = DineoutRestaurantInfo.ContentAlignment.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new DineoutRestaurantInfo.ContentAlignment.Unrecognized(i2) : DineoutRestaurantInfo.ContentAlignment.CONTENT_ALIGNMENT_HORIZONTAL.INSTANCE;
        }
        return DineoutRestaurantInfo.ContentAlignment.CONTENT_ALIGNMENT_INVALID.INSTANCE;
    }
}
