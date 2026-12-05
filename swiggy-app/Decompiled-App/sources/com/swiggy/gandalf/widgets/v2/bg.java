package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class bg extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<NavigationViewType> protoAdapter = NavigationViewType.ADAPTER;
        if (i2 == 0) {
            return NavigationViewType.NAVIGATION_VIEW_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new NavigationViewType.Unrecognized(i2) : NavigationViewType.NAVIGATION_VIEW_TYPE_VERTICAL_TABS.INSTANCE;
        }
        return NavigationViewType.NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS.INSTANCE;
    }
}
