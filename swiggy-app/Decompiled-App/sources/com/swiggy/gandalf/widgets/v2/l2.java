package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class l2 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CPPopupWidget.CardSize> protoAdapter = CPPopupWidget.CardSize.ADAPTER;
        return CPPopupWidget.CardSize.Companion.a(i2);
    }
}
