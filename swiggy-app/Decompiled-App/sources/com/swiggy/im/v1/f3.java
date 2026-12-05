package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class f3 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<NavigationCard.ViewType> protoAdapter = NavigationCard.ViewType.ADAPTER;
        if (i2 == 0) {
            return NavigationCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new NavigationCard.ViewType.Unrecognized(i2) : NavigationCard.ViewType.VIEW_TYPE_VERTICAL.INSTANCE;
        }
        return NavigationCard.ViewType.VIEW_TYPE_HORIZONTAL.INSTANCE;
    }
}
