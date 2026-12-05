package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<InlineBanner.WidgetType> protoAdapter = InlineBanner.WidgetType.ADAPTER;
        if (i2 == 0) {
            return InlineBanner.WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new InlineBanner.WidgetType.Unrecognized(i2) : InlineBanner.WidgetType.WIDGET_TYPE_HEADER_STRIP.INSTANCE;
        }
        return InlineBanner.WidgetType.WIDGET_TYPE_SPONSORED.INSTANCE;
    }
}
