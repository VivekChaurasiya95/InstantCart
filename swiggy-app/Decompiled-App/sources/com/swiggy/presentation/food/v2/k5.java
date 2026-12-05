package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class k5 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ImageView> protoAdapter = ImageView.ADAPTER;
        if (i2 == 0) {
            return ImageView.IMAGE_VIEW_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ImageView.Unrecognized(i2) : ImageView.IMAGE_VIEW_COLLAPSED.INSTANCE;
        }
        return ImageView.IMAGE_VIEW_ENLARGED.INSTANCE;
    }
}
