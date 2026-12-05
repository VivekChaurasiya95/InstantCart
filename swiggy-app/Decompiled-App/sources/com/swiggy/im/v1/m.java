package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CardType> protoAdapter = CardType.ADAPTER;
        if (i2 == 0) {
            return CardType.CARD_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new CardType.Unrecognized(i2) : CardType.CARD_TYPE_TOGGLE.INSTANCE;
        }
        return CardType.CARD_TYPE_DEFAULT.INSTANCE;
    }
}
