package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<DiscoveryMedium.Type> protoAdapter = DiscoveryMedium.Type.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new DiscoveryMedium.Type.Unrecognized(i2) : DiscoveryMedium.Type.TYPE_SCRATCH_CARD.INSTANCE;
        }
        return DiscoveryMedium.Type.TYPE_INVALID.INSTANCE;
    }
}
