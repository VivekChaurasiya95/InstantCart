package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class zj extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ReminderNudgeWidget.ViewType> protoAdapter = ReminderNudgeWidget.ViewType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new ReminderNudgeWidget.ViewType.Unrecognized(i2) : ReminderNudgeWidget.ViewType.VIEW_TYPE_COMPACT.INSTANCE;
        }
        return ReminderNudgeWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE;
    }
}
