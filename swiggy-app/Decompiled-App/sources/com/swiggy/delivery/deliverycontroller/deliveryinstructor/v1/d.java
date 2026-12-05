package com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<InstructorType> protoAdapter = InstructorType.ADAPTER;
        return InstructorType.Companion.a(i2);
    }
}
