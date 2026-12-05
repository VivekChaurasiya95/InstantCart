package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class c1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<InlineBanner.CreativeAssetType> protoAdapter = InlineBanner.CreativeAssetType.ADAPTER;
        if (i2 == 0) {
            return InlineBanner.CreativeAssetType.CREATIVE_ASSET_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new InlineBanner.CreativeAssetType.Unrecognized(i2) : InlineBanner.CreativeAssetType.CREATIVE_ASSET_TYPE_IMAGE.INSTANCE;
        }
        return InlineBanner.CreativeAssetType.CREATIVE_ASSET_TYPE_VIDEO.INSTANCE;
    }
}
