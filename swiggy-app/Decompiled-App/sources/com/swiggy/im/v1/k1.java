package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class k1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Item.CalloutInfo.LpgCallout.LpgType> protoAdapter = Item.CalloutInfo.LpgCallout.LpgType.ADAPTER;
        if (i2 == 0) {
            return Item.CalloutInfo.LpgCallout.LpgType.LPG_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Item.CalloutInfo.LpgCallout.LpgType.Unrecognized(i2) : Item.CalloutInfo.LpgCallout.LpgType.LPG_TYPE_REFILL.INSTANCE;
        }
        return Item.CalloutInfo.LpgCallout.LpgType.LPG_TYPE_NEW.INSTANCE;
    }
}
