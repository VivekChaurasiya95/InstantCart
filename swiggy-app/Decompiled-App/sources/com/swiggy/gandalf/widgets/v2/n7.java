package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class n7 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<FixedFacetConfig.ViewType> protoAdapter = FixedFacetConfig.ViewType.ADAPTER;
        if (i2 == 0) {
            return FixedFacetConfig.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new FixedFacetConfig.ViewType.Unrecognized(i2) : FixedFacetConfig.ViewType.VIEW_TYPE_RECTANGLE.INSTANCE;
        }
        return FixedFacetConfig.ViewType.VIEW_TYPE_CIRCLE.INSTANCE;
    }
}
