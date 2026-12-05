package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class wg extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<OrderItemsCalloutWidget.Placement> protoAdapter = OrderItemsCalloutWidget.Placement.ADAPTER;
        if (i2 == 0) {
            return OrderItemsCalloutWidget.Placement.PLACEMENT_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new OrderItemsCalloutWidget.Placement.Unrecognized(i2) : OrderItemsCalloutWidget.Placement.PLACEMENT_LIST.INSTANCE;
        }
        return OrderItemsCalloutWidget.Placement.PLACEMENT_MAP_CARD.INSTANCE;
    }
}
