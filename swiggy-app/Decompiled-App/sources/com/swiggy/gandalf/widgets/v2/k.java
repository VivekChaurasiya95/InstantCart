package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<AdditionalInfo.AdditionalInfoType> protoAdapter = AdditionalInfo.AdditionalInfoType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new AdditionalInfo.AdditionalInfoType.Unrecognized(i2) : AdditionalInfo.AdditionalInfoType.ADDITIONAL_INFO_TYPE_BOTTOM_SHEET.INSTANCE;
        }
        return AdditionalInfo.AdditionalInfoType.ADDITIONAL_INFO_TYPE_INVALID.INSTANCE;
    }
}
