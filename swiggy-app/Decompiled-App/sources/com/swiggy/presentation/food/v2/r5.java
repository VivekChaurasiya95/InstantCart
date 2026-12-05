package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class r5 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ItemAddButtonAction> protoAdapter = ItemAddButtonAction.ADAPTER;
        if (i2 == 0) {
            return ItemAddButtonAction.ITEM_ADD_BUTTON_ACTION_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ItemAddButtonAction.Unrecognized(i2) : ItemAddButtonAction.ITEM_ADD_BUTTON_ACTION_BUY.INSTANCE;
        }
        return ItemAddButtonAction.ITEM_ADD_BUTTON_ACTION_ADD.INSTANCE;
    }
}
