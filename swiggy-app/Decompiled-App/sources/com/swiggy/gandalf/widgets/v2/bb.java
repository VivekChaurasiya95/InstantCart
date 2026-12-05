package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class bb extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ImageInfoLayoutCard.OverlayIcon.Position> protoAdapter = ImageInfoLayoutCard.OverlayIcon.Position.ADAPTER;
        switch (i2) {
            case 0:
                return ImageInfoLayoutCard.OverlayIcon.Position.POSITION_INVALID.INSTANCE;
            case 1:
                return ImageInfoLayoutCard.OverlayIcon.Position.POSITION_TOP_LEFT.INSTANCE;
            case 2:
                return ImageInfoLayoutCard.OverlayIcon.Position.POSITION_TOP_RIGHT.INSTANCE;
            case 3:
                return ImageInfoLayoutCard.OverlayIcon.Position.POSITION_BOTTOM_LEFT.INSTANCE;
            case 4:
                return ImageInfoLayoutCard.OverlayIcon.Position.POSITION_BOTTOM_RIGHT.INSTANCE;
            case 5:
                return ImageInfoLayoutCard.OverlayIcon.Position.POSITION_TOP_CENTER.INSTANCE;
            case 6:
                return ImageInfoLayoutCard.OverlayIcon.Position.POSITION_BOTTOM_CENTER.INSTANCE;
            default:
                return new ImageInfoLayoutCard.OverlayIcon.Position.Unrecognized(i2);
        }
    }
}
