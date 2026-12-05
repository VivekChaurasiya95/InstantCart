package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<AdditionalInfo.AdditionalInfoDetails.DisplayType> protoAdapter = AdditionalInfo.AdditionalInfoDetails.DisplayType.ADAPTER;
        if (i2 == 0) {
            return AdditionalInfo.AdditionalInfoDetails.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new AdditionalInfo.AdditionalInfoDetails.DisplayType.Unrecognized(i2) : AdditionalInfo.AdditionalInfoDetails.DisplayType.DISPLAY_TYPE_MX2.INSTANCE;
        }
        return AdditionalInfo.AdditionalInfoDetails.DisplayType.DISPLAY_TYPE_FULL_WIDTH_CONTENT.INSTANCE;
    }
}
