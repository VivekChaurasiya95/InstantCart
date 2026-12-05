package com.swiggy.just.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Badge.BadgeType> protoAdapter = Badge.BadgeType.ADAPTER;
        return Badge.BadgeType.Companion.a(i2);
    }
}
