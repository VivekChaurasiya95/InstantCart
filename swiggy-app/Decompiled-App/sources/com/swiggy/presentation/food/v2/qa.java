package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class qa extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<RestaurantSla.RainMode> protoAdapter = RestaurantSla.RainMode.ADAPTER;
        return RestaurantSla.RainMode.Companion.a(i2);
    }
}
