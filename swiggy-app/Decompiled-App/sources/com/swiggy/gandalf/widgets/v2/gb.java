package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class gb extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ImageInfoLayoutCard.WidgetType> protoAdapter = ImageInfoLayoutCard.WidgetType.ADAPTER;
        if (i2 == 0) {
            return ImageInfoLayoutCard.WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ImageInfoLayoutCard.WidgetType.Unrecognized(i2) : ImageInfoLayoutCard.WidgetType.WIDGET_TYPE_IMAGE_WITH_TEXT.INSTANCE;
        }
        return ImageInfoLayoutCard.WidgetType.WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION.INSTANCE;
    }
}
