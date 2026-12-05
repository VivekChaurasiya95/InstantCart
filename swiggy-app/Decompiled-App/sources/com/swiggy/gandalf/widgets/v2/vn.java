package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class vn extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<SurgeWidget.SurgeVariant> protoAdapter = SurgeWidget.SurgeVariant.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new SurgeWidget.SurgeVariant.Unrecognized(i2) : SurgeWidget.SurgeVariant.SURGE_VARIANT_DEFAULT.INSTANCE;
        }
        return SurgeWidget.SurgeVariant.SURGE_VARIANT_INVALID.INSTANCE;
    }
}
