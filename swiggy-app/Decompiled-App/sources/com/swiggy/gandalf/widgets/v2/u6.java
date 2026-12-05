package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class u6 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<FacetSelectionBehaviour> protoAdapter = FacetSelectionBehaviour.ADAPTER;
        if (i2 == 0) {
            return FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new FacetSelectionBehaviour.Unrecognized(i2) : FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_DEFAULT.INSTANCE;
        }
        return FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET.INSTANCE;
    }
}
