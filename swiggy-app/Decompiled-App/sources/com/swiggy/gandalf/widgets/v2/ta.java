package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class ta extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<IconType> protoAdapter = IconType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new IconType.Unrecognized(i2) : IconType.ICON_TYPE_EXPRESS.INSTANCE;
        }
        return IconType.ICON_TYPE_INVALID.INSTANCE;
    }
}
