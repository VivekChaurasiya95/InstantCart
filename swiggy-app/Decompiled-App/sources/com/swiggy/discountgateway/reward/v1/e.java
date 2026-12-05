package com.swiggy.discountgateway.reward.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<RewardOffer.State> protoAdapter = RewardOffer.State.ADAPTER;
        return RewardOffer.State.Companion.a(i2);
    }
}
