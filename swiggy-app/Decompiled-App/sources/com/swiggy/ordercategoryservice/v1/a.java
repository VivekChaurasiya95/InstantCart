package com.swiggy.ordercategoryservice.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<RestaurantCategory> protoAdapter = RestaurantCategory.ADAPTER;
        return RestaurantCategory.Companion.a(i2);
    }
}
