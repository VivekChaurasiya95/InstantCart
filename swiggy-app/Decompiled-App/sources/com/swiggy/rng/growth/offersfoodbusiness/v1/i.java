package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<LogoPosition> protoAdapter = LogoPosition.ADAPTER;
        if (i2 == 0) {
            return LogoPosition.LOGO_POSITION_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new LogoPosition.Unrecognized(i2) : LogoPosition.LOGO_POSITION_SUFFIX.INSTANCE;
        }
        return LogoPosition.LOGO_POSITION_PREFIX.INSTANCE;
    }
}
