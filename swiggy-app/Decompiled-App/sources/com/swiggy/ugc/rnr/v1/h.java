package com.swiggy.ugc.rnr.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<RatingDisposition.Disposition.PossibleRatings> protoAdapter = RatingDisposition.Disposition.PossibleRatings.ADAPTER;
        return RatingDisposition.Disposition.PossibleRatings.Companion.a(i2);
    }
}
