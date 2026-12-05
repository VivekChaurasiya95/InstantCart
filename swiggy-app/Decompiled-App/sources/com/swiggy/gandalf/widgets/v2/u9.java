package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class u9 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<GyroConfig.GyroScopeStyle> protoAdapter = GyroConfig.GyroScopeStyle.ADAPTER;
        return GyroConfig.GyroScopeStyle.Companion.a(i2);
    }
}
