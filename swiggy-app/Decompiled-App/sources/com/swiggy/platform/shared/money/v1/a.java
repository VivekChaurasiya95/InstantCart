package com.swiggy.platform.shared.money.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CurrencyCode> protoAdapter = CurrencyCode.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new CurrencyCode.Unrecognized(i2) : CurrencyCode.CURRENCY_CODE_INR.INSTANCE;
        }
        return CurrencyCode.CURRENCY_CODE_INVALID.INSTANCE;
    }
}
