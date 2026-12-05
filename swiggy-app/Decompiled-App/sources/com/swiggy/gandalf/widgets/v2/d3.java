package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class d3 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CardListViewType> protoAdapter = CardListViewType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new CardListViewType.Unrecognized(i2) : CardListViewType.CARD_LIST_VIEW_TYPE_THEMED.INSTANCE;
        }
        return CardListViewType.CARD_LIST_VIEW_TYPE_INVALID.INSTANCE;
    }
}
