package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class zk extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ScrollAnimationType> protoAdapter = ScrollAnimationType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new ScrollAnimationType.Unrecognized(i2) : ScrollAnimationType.SCROLL_ANIMATION_TYPE_CAROUSEL.INSTANCE;
        }
        return ScrollAnimationType.SCROLL_ANIMATION_TYPE_INVALID.INSTANCE;
    }
}
