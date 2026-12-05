package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class v7 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<FloatingCTAWidget.FABWidgetAlignment> protoAdapter = FloatingCTAWidget.FABWidgetAlignment.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new FloatingCTAWidget.FABWidgetAlignment.Unrecognized(i2) : FloatingCTAWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_RIGHT.INSTANCE;
        }
        return FloatingCTAWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE;
    }
}
