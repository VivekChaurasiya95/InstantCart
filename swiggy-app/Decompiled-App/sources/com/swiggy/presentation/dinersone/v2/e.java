package com.swiggy.presentation.dinersone.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<DigitalMenuVersion> protoAdapter = DigitalMenuVersion.ADAPTER;
        if (i2 == 0) {
            return DigitalMenuVersion.DIGITAL_MENU_VERSION_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new DigitalMenuVersion.Unrecognized(i2) : DigitalMenuVersion.DIGITAL_MENU_VERSION_V2.INSTANCE;
        }
        return DigitalMenuVersion.DIGITAL_MENU_VERSION_V1.INSTANCE;
    }
}
