package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Bytes.BytesDisplayType> protoAdapter = Bytes.BytesDisplayType.ADAPTER;
        if (i2 == 0) {
            return Bytes.BytesDisplayType.BYTES_DISPLAY_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Bytes.BytesDisplayType.Unrecognized(i2) : Bytes.BytesDisplayType.BYTES_DISPLAY_TYPE_STORIES.INSTANCE;
        }
        return Bytes.BytesDisplayType.BYTES_DISPLAY_TYPE_REELS.INSTANCE;
    }
}
