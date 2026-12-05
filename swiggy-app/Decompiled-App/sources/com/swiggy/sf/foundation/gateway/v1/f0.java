package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<OverlayResponse.OverlayName> protoAdapter = OverlayResponse.OverlayName.ADAPTER;
        return OverlayResponse.OverlayName.Companion.a(i2);
    }
}
