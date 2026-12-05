package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class xq extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ViewType> protoAdapter = ViewType.ADAPTER;
        switch (i2) {
            case 0:
                return ViewType.VIEW_TYPE_INVALID.INSTANCE;
            case 1:
                return ViewType.VIEW_TYPE_TABBED_UI.INSTANCE;
            case 2:
                return ViewType.VIEW_TYPE_SQUARE_WITH_TICK.INSTANCE;
            case 3:
                return ViewType.VIEW_TYPE_CIRCLE_WITH_TICK.INSTANCE;
            case 4:
                return ViewType.VIEW_TYPE_SQUARE_WITH_CHECKED.INSTANCE;
            case 5:
                return ViewType.VIEW_TYPE_GEN_AI_UI.INSTANCE;
            case 6:
                return ViewType.VIEW_TYPE_TABBED_UI_V2.INSTANCE;
            default:
                return new ViewType.Unrecognized(i2);
        }
    }
}
