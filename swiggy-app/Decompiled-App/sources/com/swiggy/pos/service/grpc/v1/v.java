package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<LabelStyle> protoAdapter = LabelStyle.ADAPTER;
        return LabelStyle.Companion.a(i2);
    }
}
