package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<AdsImageAnimationDetails.AdsAnimationRepeatMode> protoAdapter = AdsImageAnimationDetails.AdsAnimationRepeatMode.ADAPTER;
        return AdsImageAnimationDetails.AdsAnimationRepeatMode.Companion.a(i2);
    }
}
