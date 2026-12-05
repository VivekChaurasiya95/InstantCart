package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class cb extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ImageInfoLayoutCard.SlaDetails.BlockPosition> protoAdapter = ImageInfoLayoutCard.SlaDetails.BlockPosition.ADAPTER;
        if (i2 == 0) {
            return ImageInfoLayoutCard.SlaDetails.BlockPosition.BLOCK_POSITION_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ImageInfoLayoutCard.SlaDetails.BlockPosition.Unrecognized(i2) : ImageInfoLayoutCard.SlaDetails.BlockPosition.BLOCK_POSITION_TOP_RIGHT.INSTANCE;
        }
        return ImageInfoLayoutCard.SlaDetails.BlockPosition.BLOCK_POSITION_BOTTOM_CENTRE.INSTANCE;
    }
}
