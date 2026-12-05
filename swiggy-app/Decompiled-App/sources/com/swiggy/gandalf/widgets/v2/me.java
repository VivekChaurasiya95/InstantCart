package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class me extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Media.BytesVideoSource> protoAdapter = Media.BytesVideoSource.ADAPTER;
        if (i2 == 0) {
            return Media.BytesVideoSource.BYTES_VIDEO_SOURCE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Media.BytesVideoSource.Unrecognized(i2) : Media.BytesVideoSource.BYTES_VIDEO_SOURCE_MANUAL.INSTANCE;
        }
        return Media.BytesVideoSource.BYTES_VIDEO_SOURCE_AI.INSTANCE;
    }
}
