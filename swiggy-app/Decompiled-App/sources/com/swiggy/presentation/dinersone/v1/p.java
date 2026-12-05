package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CtaList.CtaListState> protoAdapter = CtaList.CtaListState.ADAPTER;
        if (i2 == 0) {
            return CtaList.CtaListState.CTA_LIST_STATE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new CtaList.CtaListState.Unrecognized(i2) : CtaList.CtaListState.CTA_LIST_STATE_DISABLED.INSTANCE;
        }
        return CtaList.CtaListState.CTA_LIST_STATE_ENABLED.INSTANCE;
    }
}
