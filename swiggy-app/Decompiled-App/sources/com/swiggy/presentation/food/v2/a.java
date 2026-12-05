package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<AddButtonActionType> protoAdapter = AddButtonActionType.ADAPTER;
        if (i2 == 0) {
            return AddButtonActionType.ADD_BUTTON_ACTION_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new AddButtonActionType.Unrecognized(i2) : AddButtonActionType.ADD_BUTTON_ACTION_TYPE_OPTIONS.INSTANCE;
        }
        return AddButtonActionType.ADD_BUTTON_ACTION_TYPE_ADD.INSTANCE;
    }
}
