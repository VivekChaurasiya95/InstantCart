package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class x extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<AnimationConfig.Interpolator> protoAdapter = AnimationConfig.Interpolator.ADAPTER;
        return AnimationConfig.Interpolator.Companion.a(i2);
    }
}
