package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class k0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ImageValidationStatus> protoAdapter = ImageValidationStatus.ADAPTER;
        return ImageValidationStatus.Companion.a(i2);
    }
}
