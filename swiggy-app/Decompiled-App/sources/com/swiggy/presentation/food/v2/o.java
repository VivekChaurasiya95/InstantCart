package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<AdsUIDisplayTypeEnum> protoAdapter = AdsUIDisplayTypeEnum.ADAPTER;
        if (i2 == 0) {
            return AdsUIDisplayTypeEnum.ADS_UI_DISPLAY_TYPE_ENUM_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new AdsUIDisplayTypeEnum.Unrecognized(i2) : AdsUIDisplayTypeEnum.ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED.INSTANCE;
        }
        return AdsUIDisplayTypeEnum.ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT.INSTANCE;
    }
}
