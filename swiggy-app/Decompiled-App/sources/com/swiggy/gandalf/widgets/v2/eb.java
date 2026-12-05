package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class eb extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ImageInfoLayoutCard.TextDecoration> protoAdapter = ImageInfoLayoutCard.TextDecoration.ADAPTER;
        if (i2 == 0) {
            return ImageInfoLayoutCard.TextDecoration.TEXT_DECORATION_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ImageInfoLayoutCard.TextDecoration.Unrecognized(i2) : ImageInfoLayoutCard.TextDecoration.TEXT_DECORATION_UNDERLINE.INSTANCE;
        }
        return ImageInfoLayoutCard.TextDecoration.TEXT_DECORATION_STRIKE_THROUGH.INSTANCE;
    }
}
