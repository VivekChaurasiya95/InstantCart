package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class ci extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<PopUpWidget.BannerType> protoAdapter = PopUpWidget.BannerType.ADAPTER;
        return PopUpWidget.BannerType.Companion.a(i2);
    }
}
