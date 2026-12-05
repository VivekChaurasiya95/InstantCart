package com.swiggy.ugc.rnr.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<RatingDisposition.Type> protoAdapter = RatingDisposition.Type.ADAPTER;
        if (i2 == 0) {
            return RatingDisposition.Type.TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new RatingDisposition.Type.Unrecognized(i2) : RatingDisposition.Type.TYPE_SPIN.INSTANCE;
        }
        return RatingDisposition.Type.TYPE_DE.INSTANCE;
    }
}
