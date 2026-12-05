package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class o2 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<PayAtRestaurantOffers.OrientationType> protoAdapter = PayAtRestaurantOffers.OrientationType.ADAPTER;
        if (i2 == 0) {
            return PayAtRestaurantOffers.OrientationType.ORIENTATION_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new PayAtRestaurantOffers.OrientationType.Unrecognized(i2) : PayAtRestaurantOffers.OrientationType.ORIENTATION_TYPE_VERTICAL.INSTANCE;
        }
        return PayAtRestaurantOffers.OrientationType.ORIENTATION_TYPE_HORIZONTAL.INSTANCE;
    }
}
