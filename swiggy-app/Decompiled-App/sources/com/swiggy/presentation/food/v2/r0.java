package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CTAType> protoAdapter = CTAType.ADAPTER;
        if (i2 == 0) {
            return CTAType.CTA_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new CTAType.Unrecognized(i2) : CTAType.CTA_TYPE_MENU.INSTANCE;
        }
        return CTAType.CTA_TYPE_CART.INSTANCE;
    }
}
