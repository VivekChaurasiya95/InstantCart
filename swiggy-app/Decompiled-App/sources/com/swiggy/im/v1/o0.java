package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<FeaturedProductsWidgetViewType> protoAdapter = FeaturedProductsWidgetViewType.ADAPTER;
        if (i2 == 0) {
            return FeaturedProductsWidgetViewType.FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new FeaturedProductsWidgetViewType.Unrecognized(i2) : FeaturedProductsWidgetViewType.FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP.INSTANCE;
        }
        return FeaturedProductsWidgetViewType.FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INSTA_UP.INSTANCE;
    }
}
