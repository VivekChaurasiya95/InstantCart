package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class e3 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<NavigationCard.TabType> protoAdapter = NavigationCard.TabType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new NavigationCard.TabType.Unrecognized(i2) : NavigationCard.TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM.INSTANCE;
        }
        return NavigationCard.TabType.TAB_TYPE_INVALID.INSTANCE;
    }
}
