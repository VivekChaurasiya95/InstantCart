package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Badge.Shape> protoAdapter = Badge.Shape.ADAPTER;
        if (i2 == 0) {
            return Badge.Shape.SHAPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Badge.Shape.Unrecognized(i2) : Badge.Shape.SHAPE_HEXAGON.INSTANCE;
        }
        return Badge.Shape.SHAPE_CIRCLE.INSTANCE;
    }
}
