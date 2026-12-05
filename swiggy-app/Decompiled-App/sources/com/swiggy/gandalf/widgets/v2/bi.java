package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class bi extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<PopUpOnboardingLotteStyle.LotteRepeatMode> protoAdapter = PopUpOnboardingLotteStyle.LotteRepeatMode.ADAPTER;
        if (i2 == 0) {
            return PopUpOnboardingLotteStyle.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new PopUpOnboardingLotteStyle.LotteRepeatMode.Unrecognized(i2) : PopUpOnboardingLotteStyle.LotteRepeatMode.LOTTE_REPEAT_MODE_RESTART.INSTANCE;
        }
        return PopUpOnboardingLotteStyle.LotteRepeatMode.LOTTE_REPEAT_MODE_REVERSE.INSTANCE;
    }
}
