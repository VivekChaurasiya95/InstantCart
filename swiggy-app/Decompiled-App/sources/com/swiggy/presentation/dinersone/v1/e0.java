package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<DineoutDeal.BookingCardType> protoAdapter = DineoutDeal.BookingCardType.ADAPTER;
        if (i2 == 0) {
            return DineoutDeal.BookingCardType.BOOKING_CARD_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new DineoutDeal.BookingCardType.Unrecognized(i2) : DineoutDeal.BookingCardType.BOOKING_CARD_TYPE_MINI.INSTANCE;
        }
        return DineoutDeal.BookingCardType.BOOKING_CARD_TYPE_V2.INSTANCE;
    }
}
