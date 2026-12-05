package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class i1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CompactMenuHeader.ViewType> protoAdapter = CompactMenuHeader.ViewType.ADAPTER;
        if (i2 == 0) {
            return CompactMenuHeader.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new CompactMenuHeader.ViewType.Unrecognized(i2) : CompactMenuHeader.ViewType.VIEW_TYPE_GEN_AI.INSTANCE;
        }
        return CompactMenuHeader.ViewType.VIEW_TYPE_TOING.INSTANCE;
    }
}
