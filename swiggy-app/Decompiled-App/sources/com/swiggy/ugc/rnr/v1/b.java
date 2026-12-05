package com.swiggy.ugc.rnr.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Entity.EntityType> protoAdapter = Entity.EntityType.ADAPTER;
        return Entity.EntityType.Companion.a(i2);
    }
}
