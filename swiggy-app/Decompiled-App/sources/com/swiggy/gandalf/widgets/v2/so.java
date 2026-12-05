package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class so extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<TextBoxV2.TextStyle.Alignment> protoAdapter = TextBoxV2.TextStyle.Alignment.ADAPTER;
        return TextBoxV2.TextStyle.Alignment.Companion.a(i2);
    }
}
