package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class mn extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<SuperButtonLoaderType> protoAdapter = SuperButtonLoaderType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new SuperButtonLoaderType.Unrecognized(i2) : SuperButtonLoaderType.SUPER_BUTTON_LOADER_TYPE_INDEFINITE.INSTANCE;
        }
        return SuperButtonLoaderType.SUPER_BUTTON_LOADER_TYPE_INVALID.INSTANCE;
    }
}
