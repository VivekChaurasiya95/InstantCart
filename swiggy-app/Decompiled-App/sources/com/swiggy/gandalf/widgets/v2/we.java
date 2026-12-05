package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class we extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<MediaInfoOverlay.RenderType> protoAdapter = MediaInfoOverlay.RenderType.ADAPTER;
        if (i2 == 0) {
            return MediaInfoOverlay.RenderType.RENDER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new MediaInfoOverlay.RenderType.Unrecognized(i2) : MediaInfoOverlay.RenderType.RENDER_TYPE_BOTTOM.INSTANCE;
        }
        return MediaInfoOverlay.RenderType.RENDER_TYPE_OVERLAY.INSTANCE;
    }
}
