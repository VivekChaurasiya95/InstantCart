package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class m1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Item.CalloutInfo.Type> protoAdapter = Item.CalloutInfo.Type.ADAPTER;
        if (i2 == 0) {
            return Item.CalloutInfo.Type.TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Item.CalloutInfo.Type.Unrecognized(i2) : Item.CalloutInfo.Type.TYPE_LPG.INSTANCE;
        }
        return Item.CalloutInfo.Type.TYPE_SWITCH.INSTANCE;
    }
}
