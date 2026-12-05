package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class e7 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<FacetWidget.Type> protoAdapter = FacetWidget.Type.ADAPTER;
        if (i2 == 0) {
            return FacetWidget.Type.TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new FacetWidget.Type.Unrecognized(i2) : FacetWidget.Type.TYPE_QUICK.INSTANCE;
        }
        return FacetWidget.Type.TYPE_FIXED.INSTANCE;
    }
}
