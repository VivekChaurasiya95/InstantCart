package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class e3 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CardVisibility> protoAdapter = CardVisibility.ADAPTER;
        if (i2 == 0) {
            return CardVisibility.CARD_VISIBILITY_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new CardVisibility.Unrecognized(i2) : CardVisibility.CARD_VISIBILITY_NOT_VISIBLE.INSTANCE;
        }
        return CardVisibility.CARD_VISIBILITY_VISIBLE.INSTANCE;
    }
}
