package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class l3 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<OfferPanel.OfferType> protoAdapter = OfferPanel.OfferType.ADAPTER;
        return OfferPanel.OfferType.Companion.a(i2);
    }
}
