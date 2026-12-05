package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<SecondaryHeaderType> protoAdapter = SecondaryHeaderType.ADAPTER;
        if (i2 == 0) {
            return SecondaryHeaderType.SECONDARY_HEADER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new SecondaryHeaderType.Unrecognized(i2) : SecondaryHeaderType.SECONDARY_HEADER_TYPE_EO_OFFER.INSTANCE;
        }
        return SecondaryHeaderType.SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER.INSTANCE;
    }
}
