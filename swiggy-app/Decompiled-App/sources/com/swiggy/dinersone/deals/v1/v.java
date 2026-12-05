package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<OfferTypeV2> protoAdapter = OfferTypeV2.ADAPTER;
        return OfferTypeV2.Companion.a(i2);
    }
}
