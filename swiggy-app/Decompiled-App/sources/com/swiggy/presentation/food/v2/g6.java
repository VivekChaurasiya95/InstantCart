package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class g6 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<LayoutAlignment> protoAdapter = LayoutAlignment.ADAPTER;
        if (i2 == 0) {
            return LayoutAlignment.LAYOUT_ALIGNMENT_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new LayoutAlignment.Unrecognized(i2) : LayoutAlignment.LAYOUT_ALIGNMENT_LEFT.INSTANCE;
        }
        return LayoutAlignment.LAYOUT_ALIGNMENT_CENTER.INSTANCE;
    }
}
