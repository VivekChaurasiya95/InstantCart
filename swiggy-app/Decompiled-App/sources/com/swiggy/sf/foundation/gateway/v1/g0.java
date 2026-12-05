package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<OverlayResponse.PageName> protoAdapter = OverlayResponse.PageName.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new OverlayResponse.PageName.Unrecognized(i2) : OverlayResponse.PageName.PAGE_NAME_HOME.INSTANCE;
        }
        return OverlayResponse.PageName.PAGE_NAME_INVALID.INSTANCE;
    }
}
