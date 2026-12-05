package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<AddressAccuracy> protoAdapter = AddressAccuracy.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new AddressAccuracy.Unrecognized(i2) : AddressAccuracy.ADDRESS_ACCURACY_INACCURATE.INSTANCE;
        }
        return AddressAccuracy.ADDRESS_ACCURACY_INVALID.INSTANCE;
    }
}
