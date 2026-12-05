package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class t3 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<TicketDetail.DisplayType> protoAdapter = TicketDetail.DisplayType.ADAPTER;
        if (i2 == 0) {
            return TicketDetail.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new TicketDetail.DisplayType.Unrecognized(i2) : TicketDetail.DisplayType.DISPLAY_TYPE_SCROLL.INSTANCE;
        }
        return TicketDetail.DisplayType.DISPLAY_TYPE_DROPDOWN.INSTANCE;
    }
}
