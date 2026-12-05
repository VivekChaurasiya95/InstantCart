package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class qd extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<LotteInfoLayoutCard.LotteBehaviour> protoAdapter = LotteInfoLayoutCard.LotteBehaviour.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new LotteInfoLayoutCard.LotteBehaviour.Unrecognized(i2) : LotteInfoLayoutCard.LotteBehaviour.LOTTE_BEHAVIOUR_PLAY_ON_CLICK.INSTANCE;
        }
        return LotteInfoLayoutCard.LotteBehaviour.LOTTE_BEHAVIOUR_INVALID.INSTANCE;
    }
}
