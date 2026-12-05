package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class y4 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CreativeTemplateLoadType> protoAdapter = CreativeTemplateLoadType.ADAPTER;
        if (i2 == 0) {
            return CreativeTemplateLoadType.CREATIVE_TEMPLATE_LOAD_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new CreativeTemplateLoadType.Unrecognized(i2) : CreativeTemplateLoadType.CREATIVE_TEMPLATE_LOAD_TYPE_FROM_BACKEND.INSTANCE;
        }
        return CreativeTemplateLoadType.CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN.INSTANCE;
    }
}
