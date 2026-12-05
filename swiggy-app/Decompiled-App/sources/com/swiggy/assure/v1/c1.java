package com.swiggy.assure.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class c1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Variation.VariationTag.TagType> protoAdapter = Variation.VariationTag.TagType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new Variation.VariationTag.TagType.Unrecognized(i2) : Variation.VariationTag.TagType.TAG_TYPE_RX.INSTANCE;
        }
        return Variation.VariationTag.TagType.TAG_TYPE_INVALID.INSTANCE;
    }
}
