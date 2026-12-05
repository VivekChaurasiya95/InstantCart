package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class ll extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<SelectionConfig.SelectType> protoAdapter = SelectionConfig.SelectType.ADAPTER;
        if (i2 == 0) {
            return SelectionConfig.SelectType.SELECT_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new SelectionConfig.SelectType.Unrecognized(i2) : SelectionConfig.SelectType.SELECT_TYPE_MULTISELECT.INSTANCE;
        }
        return SelectionConfig.SelectType.SELECT_TYPE_SINGLESELECT.INSTANCE;
    }
}
