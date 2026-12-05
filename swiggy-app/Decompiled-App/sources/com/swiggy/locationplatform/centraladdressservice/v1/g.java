package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<AddressDormancy> protoAdapter = AddressDormancy.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new AddressDormancy.Unrecognized(i2) : AddressDormancy.ADDRESS_DORMANCY_VALID.INSTANCE;
        }
        return AddressDormancy.ADDRESS_DORMANCY_INVALID.INSTANCE;
    }
}
