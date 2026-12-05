package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<AdProviderType> protoAdapter = AdProviderType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new AdProviderType.Unrecognized(i2) : AdProviderType.AD_PROVIDER_TYPE_AD_MOB.INSTANCE;
        }
        return AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE;
    }
}
