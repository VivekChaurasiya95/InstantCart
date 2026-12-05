package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class g4 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<WidgetType> protoAdapter = WidgetType.ADAPTER;
        return WidgetType.Companion.a(i2);
    }
}
