package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class x5 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<TopPicksCard.ViewType> protoAdapter = TopPicksCard.ViewType.ADAPTER;
        if (i2 == 0) {
            return TopPicksCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new TopPicksCard.ViewType.Unrecognized(i2) : TopPicksCard.ViewType.VIEW_TYPE_TOP_PICKS_CARD_V2.INSTANCE;
        }
        return TopPicksCard.ViewType.VIEW_TYPE_TOP_PICKS_CARD_V1.INSTANCE;
    }
}
