package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<RewardCampaignType> protoAdapter = RewardCampaignType.ADAPTER;
        return RewardCampaignType.Companion.a(i2);
    }
}
