package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class j5 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ImageSize> protoAdapter = ImageSize.ADAPTER;
        if (i2 == 0) {
            return ImageSize.IMAGE_SIZE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ImageSize.Unrecognized(i2) : ImageSize.IMAGE_SIZE_LARGE.INSTANCE;
        }
        return ImageSize.IMAGE_SIZE_SMALL.INSTANCE;
    }
}
