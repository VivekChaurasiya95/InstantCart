package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class sb extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<InlineViewFilterSortWidget.Type> protoAdapter = InlineViewFilterSortWidget.Type.ADAPTER;
        if (i2 == 0) {
            return InlineViewFilterSortWidget.Type.TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new InlineViewFilterSortWidget.Type.Unrecognized(i2) : InlineViewFilterSortWidget.Type.TYPE_DROP_DOWN.INSTANCE;
        }
        return InlineViewFilterSortWidget.Type.TYPE_DEFAULT.INSTANCE;
    }
}
