package com.swiggy.assure.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<MultiCategoryCard.Entity.AnimationType> protoAdapter = MultiCategoryCard.Entity.AnimationType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new MultiCategoryCard.Entity.AnimationType.Unrecognized(i2) : MultiCategoryCard.Entity.AnimationType.ANIMATION_TYPE_CONTEXTUAL_BASKET.INSTANCE;
        }
        return MultiCategoryCard.Entity.AnimationType.ANIMATION_TYPE_INVALID.INSTANCE;
    }
}
