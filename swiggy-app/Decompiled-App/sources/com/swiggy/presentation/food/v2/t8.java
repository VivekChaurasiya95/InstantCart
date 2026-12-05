package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class t8 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<PositionedWidgetBadgeList.LayoutStyleType> protoAdapter = PositionedWidgetBadgeList.LayoutStyleType.ADAPTER;
        if (i2 == 0) {
            return PositionedWidgetBadgeList.LayoutStyleType.LAYOUT_STYLE_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new PositionedWidgetBadgeList.LayoutStyleType.Unrecognized(i2) : PositionedWidgetBadgeList.LayoutStyleType.LAYOUT_STYLE_TYPE_FLEX.INSTANCE;
        }
        return PositionedWidgetBadgeList.LayoutStyleType.LAYOUT_STYLE_TYPE_DEFAULT.INSTANCE;
    }
}
