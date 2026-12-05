package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class f5 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<IconSource> protoAdapter = IconSource.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new IconSource.Unrecognized(i2) : IconSource.ICON_SOURCE_CLOUDINARY.INSTANCE;
        }
        return IconSource.ICON_SOURCE_INVALID.INSTANCE;
    }
}
