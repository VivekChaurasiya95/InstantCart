package com.swiggy.just.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<MultiCategoryCard.ViewType> protoAdapter = MultiCategoryCard.ViewType.ADAPTER;
        return MultiCategoryCard.ViewType.Companion.a(i2);
    }
}
