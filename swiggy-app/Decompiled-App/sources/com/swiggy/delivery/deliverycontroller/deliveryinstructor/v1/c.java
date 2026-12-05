package com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<InstructionType> protoAdapter = InstructionType.ADAPTER;
        return InstructionType.Companion.a(i2);
    }
}
