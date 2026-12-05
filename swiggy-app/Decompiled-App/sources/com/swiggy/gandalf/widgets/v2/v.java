package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<AnimationConfig.AnimationType> protoAdapter = AnimationConfig.AnimationType.ADAPTER;
        return AnimationConfig.AnimationType.Companion.a(i2);
    }
}
