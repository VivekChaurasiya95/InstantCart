package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class ij extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Rating.RatingStyle> protoAdapter = Rating.RatingStyle.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new Rating.RatingStyle.Unrecognized(i2) : Rating.RatingStyle.RATING_STYLE_V2.INSTANCE;
        }
        return Rating.RatingStyle.RATING_STYLE_INVALID.INSTANCE;
    }
}
