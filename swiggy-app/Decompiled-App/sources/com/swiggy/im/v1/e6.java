package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class e6 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<UserPassWidget.ViewType> protoAdapter = UserPassWidget.ViewType.ADAPTER;
        return UserPassWidget.ViewType.Companion.a(i2);
    }
}
