package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ImageDisplayStatus> protoAdapter = ImageDisplayStatus.ADAPTER;
        if (i2 == 0) {
            return ImageDisplayStatus.IMAGE_DISPLAY_STATUS_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ImageDisplayStatus.Unrecognized(i2) : ImageDisplayStatus.IMAGE_DISPLAY_STATUS_DISCARDED.INSTANCE;
        }
        return ImageDisplayStatus.IMAGE_DISPLAY_STATUS_DISPLAYABLE.INSTANCE;
    }
}
