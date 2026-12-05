package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class y6 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Variation.OfferPanel.OfferType> protoAdapter = Variation.OfferPanel.OfferType.ADAPTER;
        return Variation.OfferPanel.OfferType.Companion.a(i2);
    }
}
