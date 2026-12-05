package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class j2 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CPPopupWidget.BannerType> protoAdapter = CPPopupWidget.BannerType.ADAPTER;
        return CPPopupWidget.BannerType.Companion.a(i2);
    }
}
