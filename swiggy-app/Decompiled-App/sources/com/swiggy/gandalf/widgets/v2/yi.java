package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class yi extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<PrimaryFacetWidget.VegModeFacet.VegModeType> protoAdapter = PrimaryFacetWidget.VegModeFacet.VegModeType.ADAPTER;
        return PrimaryFacetWidget.VegModeFacet.VegModeType.Companion.a(i2);
    }
}
