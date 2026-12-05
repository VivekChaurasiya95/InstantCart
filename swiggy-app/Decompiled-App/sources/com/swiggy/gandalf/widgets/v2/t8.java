package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class t8 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<GestureConfig.GestureType> protoAdapter = GestureConfig.GestureType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new GestureConfig.GestureType.Unrecognized(i2) : GestureConfig.GestureType.GESTURE_TYPE_PINCH_ZOOM.INSTANCE;
        }
        return GestureConfig.GestureType.GESTURE_TYPE_INVALID.INSTANCE;
    }
}
