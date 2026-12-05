package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class t extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<AnimationType> protoAdapter = AnimationType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new AnimationType.Unrecognized(i2) : AnimationType.ANIMATION_TYPE_MILESTONE_UNLOCKED.INSTANCE;
        }
        return AnimationType.ANIMATION_TYPE_INVALID.INSTANCE;
    }
}
