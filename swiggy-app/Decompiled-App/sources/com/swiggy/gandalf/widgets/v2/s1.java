package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class s1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<BottomBar.Overlay.OverlayType> protoAdapter = BottomBar.Overlay.OverlayType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new BottomBar.Overlay.OverlayType.Unrecognized(i2) : BottomBar.Overlay.OverlayType.OVERLAY_TYPE_BADGE.INSTANCE;
        }
        return BottomBar.Overlay.OverlayType.OVERLAY_TYPE_INVALID.INSTANCE;
    }
}
