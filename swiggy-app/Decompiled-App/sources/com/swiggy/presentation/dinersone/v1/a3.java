package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class a3 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<RestaurantType> protoAdapter = RestaurantType.ADAPTER;
        if (i2 == 0) {
            return RestaurantType.RESTAURANT_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new RestaurantType.Unrecognized(i2) : RestaurantType.RESTAURANT_TYPE_NON_PARTICIPATING.INSTANCE;
        }
        return RestaurantType.RESTAURANT_TYPE_PARTICIPATING.INSTANCE;
    }
}
