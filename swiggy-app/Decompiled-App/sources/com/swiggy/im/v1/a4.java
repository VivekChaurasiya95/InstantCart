package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class a4 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ProductType> protoAdapter = ProductType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new ProductType.Unrecognized(i2) : ProductType.PRODUCT_TYPE_DIGITAL_GIFT_CARD.INSTANCE;
        }
        return ProductType.PRODUCT_TYPE_INVALID.INSTANCE;
    }
}
