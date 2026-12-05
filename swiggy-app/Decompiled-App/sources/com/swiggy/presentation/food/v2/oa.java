package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class oa extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<RestaurantSla.LongDistance> protoAdapter = RestaurantSla.LongDistance.ADAPTER;
        if (i2 == 0) {
            return RestaurantSla.LongDistance.LONG_DISTANCE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new RestaurantSla.LongDistance.Unrecognized(i2) : RestaurantSla.LongDistance.LONG_DISTANCE_IT_IS_LONG_DISTANCE.INSTANCE;
        }
        return RestaurantSla.LongDistance.LONG_DISTANCE_NOT_LONG_DISTANCE.INSTANCE;
    }
}
