package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class p9 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<GridWidgetMeta.RenderType> protoAdapter = GridWidgetMeta.RenderType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new GridWidgetMeta.RenderType.Unrecognized(i2) : GridWidgetMeta.RenderType.RENDER_TYPE_IMMERSIVE.INSTANCE;
        }
        return GridWidgetMeta.RenderType.RENDER_TYPE_INVALID.INSTANCE;
    }
}
