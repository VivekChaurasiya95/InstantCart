package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class lb extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<SocialMarkerType> protoAdapter = SocialMarkerType.ADAPTER;
        if (i2 == 0) {
            return SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new SocialMarkerType.Unrecognized(i2) : SocialMarkerType.SOCIAL_MARKER_TYPE_HIGH_PROTEIN.INSTANCE;
        }
        return SocialMarkerType.SOCIAL_MARKER_TYPE_BESTSELLER.INSTANCE;
    }
}
