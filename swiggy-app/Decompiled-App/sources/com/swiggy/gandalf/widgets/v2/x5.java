package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class x5 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<DotScrollBar.DotType> protoAdapter = DotScrollBar.DotType.ADAPTER;
        if (i2 == 0) {
            return DotScrollBar.DotType.DOT_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new DotScrollBar.DotType.Unrecognized(i2) : DotScrollBar.DotType.DOT_TYPE_SEEK_BAR.INSTANCE;
        }
        return DotScrollBar.DotType.DOT_TYPE_DEFAULT.INSTANCE;
    }
}
