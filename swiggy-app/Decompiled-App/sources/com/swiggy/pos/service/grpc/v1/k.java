package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ButtonType> protoAdapter = ButtonType.ADAPTER;
        if (i2 == 0) {
            return ButtonType.BUTTON_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ButtonType.Unrecognized(i2) : ButtonType.BUTTON_TYPE_BUTTON.INSTANCE;
        }
        return ButtonType.BUTTON_TYPE_CLICKABLE_TEXT.INSTANCE;
    }
}
