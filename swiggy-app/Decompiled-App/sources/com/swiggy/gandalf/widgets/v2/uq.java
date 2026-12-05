package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class uq extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<VideoPopup.VideoPopupType> protoAdapter = VideoPopup.VideoPopupType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new VideoPopup.VideoPopupType.Unrecognized(i2) : VideoPopup.VideoPopupType.VIDEO_POPUP_TYPE_AD.INSTANCE;
        }
        return VideoPopup.VideoPopupType.VIDEO_POPUP_TYPE_INVALID.INSTANCE;
    }
}
