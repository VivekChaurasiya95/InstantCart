package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CreativeType> protoAdapter = CreativeType.ADAPTER;
        if (i2 == 0) {
            return CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new CreativeType.Unrecognized(i2) : CreativeType.CREATIVE_TYPE_IMAGE.INSTANCE;
        }
        return CreativeType.CREATIVE_TYPE_LOTTIE.INSTANCE;
    }
}
