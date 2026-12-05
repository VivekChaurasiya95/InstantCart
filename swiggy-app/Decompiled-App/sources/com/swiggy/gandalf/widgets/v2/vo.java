package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class vo extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<TextChart.ChartType> protoAdapter = TextChart.ChartType.ADAPTER;
        if (i2 == 0) {
            return TextChart.ChartType.CHART_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new TextChart.ChartType.Unrecognized(i2) : TextChart.ChartType.CHART_TYPE_NUMBERED.INSTANCE;
        }
        return TextChart.ChartType.CHART_TYPE_BULLET.INSTANCE;
    }
}
