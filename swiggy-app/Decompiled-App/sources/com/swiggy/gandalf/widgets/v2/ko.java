package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class ko extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Tag.DisplayType> protoAdapter = Tag.DisplayType.ADAPTER;
        if (i2 == 0) {
            return Tag.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Tag.DisplayType.Unrecognized(i2) : Tag.DisplayType.DISPLAY_TYPE_FLIP.INSTANCE;
        }
        return Tag.DisplayType.DISPLAY_TYPE_SEQUENCE.INSTANCE;
    }
}
