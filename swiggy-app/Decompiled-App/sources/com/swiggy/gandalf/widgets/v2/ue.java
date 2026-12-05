package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class ue extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<MediaInfoLayoutCard.MediaInfoWidgetType> protoAdapter = MediaInfoLayoutCard.MediaInfoWidgetType.ADAPTER;
        return MediaInfoLayoutCard.MediaInfoWidgetType.Companion.a(i2);
    }
}
