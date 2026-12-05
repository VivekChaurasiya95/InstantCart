package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class yk extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ScrollAnchorBehaviourType> protoAdapter = ScrollAnchorBehaviourType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new ScrollAnchorBehaviourType.Unrecognized(i2) : ScrollAnchorBehaviourType.SCROLL_ANCHOR_BEHAVIOUR_TYPE_MEAL.INSTANCE;
        }
        return ScrollAnchorBehaviourType.SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID.INSTANCE;
    }
}
