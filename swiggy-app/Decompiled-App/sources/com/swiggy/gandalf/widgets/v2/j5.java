package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class j5 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CtaBehaviour> protoAdapter = CtaBehaviour.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new CtaBehaviour.Unrecognized(i2) : CtaBehaviour.CTA_BEHAVIOUR_ON_SCROLL.INSTANCE;
        }
        return CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE;
    }
}
