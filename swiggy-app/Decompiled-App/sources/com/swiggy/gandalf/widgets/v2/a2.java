package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class a2 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ButtonStyle> protoAdapter = ButtonStyle.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new ButtonStyle.Unrecognized(i2) : ButtonStyle.BUTTON_STYLE_ICON.INSTANCE;
        }
        return ButtonStyle.BUTTON_STYLE_INVALID.INSTANCE;
    }
}
