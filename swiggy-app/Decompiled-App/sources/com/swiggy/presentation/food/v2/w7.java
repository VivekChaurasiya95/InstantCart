package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class w7 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<OfferCategory> protoAdapter = OfferCategory.ADAPTER;
        if (i2 == 0) {
            return OfferCategory.OFFER_CATEGORY_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new OfferCategory.Unrecognized(i2) : OfferCategory.OFFER_CATEGORY_LOOT_PRICE.INSTANCE;
        }
        return OfferCategory.OFFER_CATEGORY_DEAL_RUSH.INSTANCE;
    }
}
