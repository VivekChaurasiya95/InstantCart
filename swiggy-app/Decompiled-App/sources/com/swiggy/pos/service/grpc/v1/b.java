package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ActionType> protoAdapter = ActionType.ADAPTER;
        return ActionType.Companion.a(i2);
    }
}
