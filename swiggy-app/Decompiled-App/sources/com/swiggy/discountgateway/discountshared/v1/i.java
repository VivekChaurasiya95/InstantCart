package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Image.LinkType> protoAdapter = Image.LinkType.ADAPTER;
        if (i2 == 0) {
            return Image.LinkType.LINK_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Image.LinkType.Unrecognized(i2) : Image.LinkType.LINK_TYPE_ID.INSTANCE;
        }
        return Image.LinkType.LINK_TYPE_CLOUDINARY.INSTANCE;
    }
}
