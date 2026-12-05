package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class u extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<DealAndOfferInfo.DealAndOfferInfoType> protoAdapter = DealAndOfferInfo.DealAndOfferInfoType.ADAPTER;
        if (i2 == 0) {
            return DealAndOfferInfo.DealAndOfferInfoType.DEAL_AND_OFFER_INFO_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new DealAndOfferInfo.DealAndOfferInfoType.Unrecognized(i2) : DealAndOfferInfo.DealAndOfferInfoType.DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2.INSTANCE;
        }
        return DealAndOfferInfo.DealAndOfferInfoType.DEAL_AND_OFFER_INFO_TYPE_PILL_TAB.INSTANCE;
    }
}
