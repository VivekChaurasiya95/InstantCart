package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class y8 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<GlobalAutoSuggestion.Badge.BadgeType> protoAdapter = GlobalAutoSuggestion.Badge.BadgeType.ADAPTER;
        if (i2 == 0) {
            return GlobalAutoSuggestion.Badge.BadgeType.BADGE_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new GlobalAutoSuggestion.Badge.BadgeType.Unrecognized(i2) : GlobalAutoSuggestion.Badge.BadgeType.BADGE_TYPE_OVERLAY.INSTANCE;
        }
        return GlobalAutoSuggestion.Badge.BadgeType.BADGE_TYPE_AD.INSTANCE;
    }
}
