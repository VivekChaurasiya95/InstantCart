package com.swiggy.just.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ListingVariantDisplayStyle> protoAdapter = ListingVariantDisplayStyle.ADAPTER;
        if (i2 == 0) {
            return ListingVariantDisplayStyle.LISTING_VARIANT_DISPLAY_STYLE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ListingVariantDisplayStyle.Unrecognized(i2) : ListingVariantDisplayStyle.LISTING_VARIANT_DISPLAY_STYLE_SWATCH.INSTANCE;
        }
        return ListingVariantDisplayStyle.LISTING_VARIANT_DISPLAY_STYLE_WITH_TEXT.INSTANCE;
    }
}
