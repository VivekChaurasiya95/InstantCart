package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class i7 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Variation.Price.SalePriceType> protoAdapter = Variation.Price.SalePriceType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new Variation.Price.SalePriceType.Unrecognized(i2) : Variation.Price.SalePriceType.SALE_PRICE_TYPE_ITEM_PASS.INSTANCE;
        }
        return Variation.Price.SalePriceType.SALE_PRICE_TYPE_INVALID.INSTANCE;
    }
}
