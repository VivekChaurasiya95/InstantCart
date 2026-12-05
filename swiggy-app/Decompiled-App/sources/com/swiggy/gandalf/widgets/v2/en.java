package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class en extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<SubCategoryIcon> protoAdapter = SubCategoryIcon.ADAPTER;
        if (i2 == 0) {
            return SubCategoryIcon.SUB_CATEGORY_ICON_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new SubCategoryIcon.Unrecognized(i2) : SubCategoryIcon.SUB_CATEGORY_ICON_ARROW.INSTANCE;
        }
        return SubCategoryIcon.SUB_CATEGORY_ICON_NONE.INSTANCE;
    }
}
