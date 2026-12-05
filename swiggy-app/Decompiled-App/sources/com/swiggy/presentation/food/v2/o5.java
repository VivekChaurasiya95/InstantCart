package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class o5 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<InlineImagePosition> protoAdapter = InlineImagePosition.ADAPTER;
        if (i2 == 0) {
            return InlineImagePosition.INLINE_IMAGE_POSITION_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new InlineImagePosition.Unrecognized(i2) : InlineImagePosition.INLINE_IMAGE_POSITION_SUFFIX.INSTANCE;
        }
        return InlineImagePosition.INLINE_IMAGE_POSITION_PREFIX.INSTANCE;
    }
}
