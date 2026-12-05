package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<BlPathwaysWidget.ViewType> protoAdapter = BlPathwaysWidget.ViewType.ADAPTER;
        if (i2 == 0) {
            return BlPathwaysWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new BlPathwaysWidget.ViewType.Unrecognized(i2) : BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE;
        }
        return BlPathwaysWidget.ViewType.VIEW_TYPE_HORIZONTAL.INSTANCE;
    }
}
