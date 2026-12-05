package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class k1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<BotSummary.Type> protoAdapter = BotSummary.Type.ADAPTER;
        if (i2 == 0) {
            return BotSummary.Type.TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new BotSummary.Type.Unrecognized(i2) : BotSummary.Type.TYPE_FOLLOWUP_QUESTION.INSTANCE;
        }
        return BotSummary.Type.TYPE_SUMMARY.INSTANCE;
    }
}
