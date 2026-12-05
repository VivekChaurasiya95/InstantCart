package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class u2 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<RestaurantHighlights.RestaurantHighlightsType> protoAdapter = RestaurantHighlights.RestaurantHighlightsType.ADAPTER;
        if (i2 == 0) {
            return RestaurantHighlights.RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new RestaurantHighlights.RestaurantHighlightsType.Unrecognized(i2) : RestaurantHighlights.RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_EVENT.INSTANCE;
        }
        return RestaurantHighlights.RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT.INSTANCE;
    }
}
