package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<AdsLottie.AdsLottieRepeatMode> protoAdapter = AdsLottie.AdsLottieRepeatMode.ADAPTER;
        return AdsLottie.AdsLottieRepeatMode.Companion.a(i2);
    }
}
