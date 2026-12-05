package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class o1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<BottomBar.LayoutOrientation> protoAdapter = BottomBar.LayoutOrientation.ADAPTER;
        if (i2 == 0) {
            return BottomBar.LayoutOrientation.LAYOUT_ORIENTATION_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new BottomBar.LayoutOrientation.Unrecognized(i2) : BottomBar.LayoutOrientation.LAYOUT_ORIENTATION_HORIZONTAL.INSTANCE;
        }
        return BottomBar.LayoutOrientation.LAYOUT_ORIENTATION_VERTICAL.INSTANCE;
    }
}
