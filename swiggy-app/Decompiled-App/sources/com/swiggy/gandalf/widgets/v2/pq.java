package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class pq extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<VegModeWidget.VegModeType> protoAdapter = VegModeWidget.VegModeType.ADAPTER;
        return VegModeWidget.VegModeType.Companion.a(i2);
    }
}
