package com.swiggy.platform.shared.iso.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<InSubdivision> protoAdapter = InSubdivision.ADAPTER;
        return InSubdivision.Companion.a(i2);
    }
}
