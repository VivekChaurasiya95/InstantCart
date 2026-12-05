package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class nb extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<InlineSeparatorConfig.SeparatorType> protoAdapter = InlineSeparatorConfig.SeparatorType.ADAPTER;
        if (i2 == 0) {
            return InlineSeparatorConfig.SeparatorType.SEPARATOR_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new InlineSeparatorConfig.SeparatorType.Unrecognized(i2) : InlineSeparatorConfig.SeparatorType.SEPARATOR_TYPE_TEXT.INSTANCE;
        }
        return InlineSeparatorConfig.SeparatorType.SEPARATOR_TYPE_SPACER.INSTANCE;
    }
}
