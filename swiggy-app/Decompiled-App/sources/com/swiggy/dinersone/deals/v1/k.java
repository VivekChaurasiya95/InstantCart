package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<DurationOfTheWeek> protoAdapter = DurationOfTheWeek.ADAPTER;
        if (i2 == 0) {
            return DurationOfTheWeek.DURATION_OF_THE_WEEK_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new DurationOfTheWeek.Unrecognized(i2) : DurationOfTheWeek.DURATION_OF_THE_WEEK_WEEKDAY.INSTANCE;
        }
        return DurationOfTheWeek.DURATION_OF_THE_WEEK_WEEKEND.INSTANCE;
    }
}
