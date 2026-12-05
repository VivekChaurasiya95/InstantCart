package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<HeaderTypeV2> protoAdapter = HeaderTypeV2.ADAPTER;
        return HeaderTypeV2.Companion.a(i2);
    }
}
