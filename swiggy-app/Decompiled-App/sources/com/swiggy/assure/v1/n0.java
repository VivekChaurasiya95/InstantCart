package com.swiggy.assure.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class n0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Variation.Media.MediaType> protoAdapter = Variation.Media.MediaType.ADAPTER;
        if (i2 == 0) {
            return Variation.Media.MediaType.MEDIA_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Variation.Media.MediaType.Unrecognized(i2) : Variation.Media.MediaType.MEDIA_TYPE_VIDEO.INSTANCE;
        }
        return Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE;
    }
}
