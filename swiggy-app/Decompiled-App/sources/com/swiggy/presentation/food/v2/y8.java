package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class y8 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<PriceComparisonCommElement.AssetType> protoAdapter = PriceComparisonCommElement.AssetType.ADAPTER;
        if (i2 == 0) {
            return PriceComparisonCommElement.AssetType.ASSET_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new PriceComparisonCommElement.AssetType.Unrecognized(i2) : PriceComparisonCommElement.AssetType.ASSET_TYPE_LOTTIE.INSTANCE;
        }
        return PriceComparisonCommElement.AssetType.ASSET_TYPE_IMAGE.INSTANCE;
    }
}
