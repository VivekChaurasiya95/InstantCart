package com.swiggy.gandalf.home.protobuf;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Dimension$RelativeDimensionReference> protoAdapter = Dimension$RelativeDimensionReference.ADAPTER;
        return Dimension$RelativeDimensionReference.Companion.a(i2);
    }
}
