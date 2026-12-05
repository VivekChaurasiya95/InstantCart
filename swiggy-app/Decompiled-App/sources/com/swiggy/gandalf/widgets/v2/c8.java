package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class c8 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<FloatingProgressButtonVariant> protoAdapter = FloatingProgressButtonVariant.ADAPTER;
        if (i2 == 0) {
            return FloatingProgressButtonVariant.FLOATING_PROGRESS_BUTTON_VARIANT_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new FloatingProgressButtonVariant.Unrecognized(i2) : FloatingProgressButtonVariant.FLOATING_PROGRESS_BUTTON_VARIANT_OUTSIDE.INSTANCE;
        }
        return FloatingProgressButtonVariant.FLOATING_PROGRESS_BUTTON_VARIANT_INSIDE.INSTANCE;
    }
}
