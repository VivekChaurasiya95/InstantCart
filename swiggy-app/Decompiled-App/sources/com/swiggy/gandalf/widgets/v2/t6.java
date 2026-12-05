package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class t6 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<FacetBehaviour> protoAdapter = FacetBehaviour.ADAPTER;
        if (i2 == 0) {
            return FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new FacetBehaviour.Unrecognized(i2) : FacetBehaviour.FACET_BEHAVIOUR_HALFCARD.INSTANCE;
        }
        return FacetBehaviour.FACET_BEHAVIOUR_NEW_PAGE.INSTANCE;
    }
}
