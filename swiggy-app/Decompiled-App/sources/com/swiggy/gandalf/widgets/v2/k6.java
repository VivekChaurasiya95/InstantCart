package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class k6 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<EventTriggerCtaType> protoAdapter = EventTriggerCtaType.ADAPTER;
        if (i2 == 0) {
            return EventTriggerCtaType.EVENT_TRIGGER_CTA_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new EventTriggerCtaType.Unrecognized(i2) : EventTriggerCtaType.EVENT_TRIGGER_CTA_TYPE_STATIC.INSTANCE;
        }
        return EventTriggerCtaType.EVENT_TRIGGER_CTA_TYPE_SWIPE.INSTANCE;
    }
}
