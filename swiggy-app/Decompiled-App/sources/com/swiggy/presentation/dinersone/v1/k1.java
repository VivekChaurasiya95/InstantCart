package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class k1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<GenerateBillState> protoAdapter = GenerateBillState.ADAPTER;
        switch (i2) {
            case 0:
                return GenerateBillState.GENERATE_BILL_STATE_INVALID.INSTANCE;
            case 1:
                return GenerateBillState.GENERATE_BILL_STATE_DEFAULT.INSTANCE;
            case 2:
                return GenerateBillState.GENERATE_BILL_STATE_GENERATE.INSTANCE;
            case 3:
                return GenerateBillState.GENERATE_BILL_STATE_PENDING.INSTANCE;
            case 4:
                return GenerateBillState.GENERATE_BILL_STATE_TAKING_LONGER.INSTANCE;
            case 5:
                return GenerateBillState.GENERATE_BILL_STATE_RETRY.INSTANCE;
            case 6:
                return GenerateBillState.GENERATE_BILL_STATE_RECEIVED.INSTANCE;
            default:
                return new GenerateBillState.Unrecognized(i2);
        }
    }
}
