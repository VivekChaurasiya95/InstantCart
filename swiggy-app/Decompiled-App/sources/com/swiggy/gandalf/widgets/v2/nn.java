package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class nn extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<SuperButtonState> protoAdapter = SuperButtonState.ADAPTER;
        if (i2 == 0) {
            return SuperButtonState.SUPER_BUTTON_STATE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new SuperButtonState.Unrecognized(i2) : SuperButtonState.SUPER_BUTTON_STATE_DISABLED.INSTANCE;
        }
        return SuperButtonState.SUPER_BUTTON_STATE_ENABLED.INSTANCE;
    }
}
