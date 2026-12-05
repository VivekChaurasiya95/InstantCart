package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class q3 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ChevronType> protoAdapter = ChevronType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new ChevronType.Unrecognized(i2) : ChevronType.CHEVRON_TYPE_ARROW.INSTANCE;
        }
        return ChevronType.CHEVRON_TYPE_INVALID.INSTANCE;
    }
}
