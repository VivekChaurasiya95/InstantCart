package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class p4 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<RetryFeedbackWidget.TextStyleType> protoAdapter = RetryFeedbackWidget.TextStyleType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new RetryFeedbackWidget.TextStyleType.Unrecognized(i2) : RetryFeedbackWidget.TextStyleType.TEXT_STYLE_TYPE_GRADIENT.INSTANCE;
        }
        return RetryFeedbackWidget.TextStyleType.TEXT_STYLE_TYPE_INVALID.INSTANCE;
    }
}
