package com.swiggy.assure.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<StealDealStatus> protoAdapter = StealDealStatus.ADAPTER;
        if (i2 == 0) {
            return StealDealStatus.STEAL_DEAL_STATUS_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new StealDealStatus.Unrecognized(i2) : StealDealStatus.STEAL_DEAL_STATUS_UNCLAIMABLE.INSTANCE;
        }
        return StealDealStatus.STEAL_DEAL_STATUS_CLAIMABLE.INSTANCE;
    }
}
