package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class h2 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CPPopupWidget.ActionScrollToWidget> protoAdapter = CPPopupWidget.ActionScrollToWidget.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new CPPopupWidget.ActionScrollToWidget.Unrecognized(i2) : CPPopupWidget.ActionScrollToWidget.ACTION_SCROLL_TO_WIDGET_HABIT_FORMING.INSTANCE;
        }
        return CPPopupWidget.ActionScrollToWidget.ACTION_SCROLL_TO_WIDGET_INVALID.INSTANCE;
    }
}
