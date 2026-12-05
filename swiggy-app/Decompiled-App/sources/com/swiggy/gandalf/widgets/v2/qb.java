package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class qb extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<InlineSuggestionContainer.WidgetType> protoAdapter = InlineSuggestionContainer.WidgetType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new InlineSuggestionContainer.WidgetType.Unrecognized(i2) : InlineSuggestionContainer.WidgetType.WIDGET_TYPE_GRADIENT_SUGGESTIONS.INSTANCE;
        }
        return InlineSuggestionContainer.WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
    }
}
