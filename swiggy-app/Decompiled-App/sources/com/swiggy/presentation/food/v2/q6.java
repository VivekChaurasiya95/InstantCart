package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class q6 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Masthead.MediaType> protoAdapter = Masthead.MediaType.ADAPTER;
        if (i2 == 0) {
            return Masthead.MediaType.MEDIA_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Masthead.MediaType.Unrecognized(i2) : Masthead.MediaType.MEDIA_TYPE_VIDEO.INSTANCE;
        }
        return Masthead.MediaType.MEDIA_TYPE_IMAGE.INSTANCE;
    }
}
