package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class tb extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<InlineViewFilterSortWidget.UIType> protoAdapter = InlineViewFilterSortWidget.UIType.ADAPTER;
        if (i2 == 0) {
            return InlineViewFilterSortWidget.UIType.UI_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new InlineViewFilterSortWidget.UIType.Unrecognized(i2) : InlineViewFilterSortWidget.UIType.UI_TYPE_SWIGGYAI.INSTANCE;
        }
        return InlineViewFilterSortWidget.UIType.UI_TYPE_DEFAULT.INSTANCE;
    }
}
