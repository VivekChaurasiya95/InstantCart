package com.swiggy.assure.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<MultiCategoryCard.Entity.ViewType> protoAdapter = MultiCategoryCard.Entity.ViewType.ADAPTER;
        return MultiCategoryCard.Entity.ViewType.Companion.a(i2);
    }
}
