package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class mm extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<StatusCard.CoreSection.BodyLayout> protoAdapter = StatusCard.CoreSection.BodyLayout.ADAPTER;
        if (i2 == 0) {
            return StatusCard.CoreSection.BodyLayout.BODY_LAYOUT_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new StatusCard.CoreSection.BodyLayout.Unrecognized(i2) : StatusCard.CoreSection.BodyLayout.BODY_LAYOUT_LIST.INSTANCE;
        }
        return StatusCard.CoreSection.BodyLayout.BODY_LAYOUT_SWIPE.INSTANCE;
    }
}
