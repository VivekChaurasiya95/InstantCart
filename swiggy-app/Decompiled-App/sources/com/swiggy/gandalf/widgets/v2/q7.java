package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class q7 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<FloatingActionWidget.FABWidgetAlignment> protoAdapter = FloatingActionWidget.FABWidgetAlignment.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new FloatingActionWidget.FABWidgetAlignment.Unrecognized(i2) : FloatingActionWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_LEFT.INSTANCE;
        }
        return FloatingActionWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE;
    }
}
