package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<FeatureType> protoAdapter = FeatureType.ADAPTER;
        if (i2 == 0) {
            return FeatureType.FEATURE_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new FeatureType.Unrecognized(i2) : FeatureType.FEATURE_TYPE_REGULAR_PRODUCT.INSTANCE;
        }
        return FeatureType.FEATURE_TYPE_INSTA_UP_PRODUCT.INSTANCE;
    }
}
