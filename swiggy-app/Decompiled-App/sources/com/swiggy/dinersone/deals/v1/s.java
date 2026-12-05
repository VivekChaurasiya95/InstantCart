package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<OfferSubType> protoAdapter = OfferSubType.ADAPTER;
        if (i2 == 0) {
            return OfferSubType.OFFER_SUB_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new OfferSubType.Unrecognized(i2) : OfferSubType.OFFER_SUB_TYPE_BUFFET.INSTANCE;
        }
        return OfferSubType.OFFER_SUB_TYPE_TOTAL_BILL.INSTANCE;
    }
}
