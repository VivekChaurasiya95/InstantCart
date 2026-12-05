package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<DeliverySpeedMode> protoAdapter = DeliverySpeedMode.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new DeliverySpeedMode.Unrecognized(i2) : DeliverySpeedMode.DELIVERY_SPEED_MODE_FAST_MODE.INSTANCE;
        }
        return DeliverySpeedMode.DELIVERY_SPEED_MODE_INVALID.INSTANCE;
    }
}
