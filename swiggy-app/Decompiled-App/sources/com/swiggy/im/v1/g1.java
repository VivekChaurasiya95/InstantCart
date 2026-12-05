package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class g1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<InputType> protoAdapter = InputType.ADAPTER;
        if (i2 == 0) {
            return InputType.INPUT_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new InputType.Unrecognized(i2) : InputType.INPUT_TYPE_RECEIVER_NAME.INSTANCE;
        }
        return InputType.INPUT_TYPE_SENDER_NAME.INSTANCE;
    }
}
