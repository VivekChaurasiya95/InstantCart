package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class y1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Button.ButtonType> protoAdapter = Button.ButtonType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new Button.ButtonType.Unrecognized(i2) : Button.ButtonType.BUTTON_TYPE_POSITIVE.INSTANCE;
        }
        return Button.ButtonType.BUTTON_TYPE_INVALID.INSTANCE;
    }
}
