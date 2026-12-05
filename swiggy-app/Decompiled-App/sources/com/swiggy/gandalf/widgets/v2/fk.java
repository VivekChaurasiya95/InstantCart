package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class fk extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        RequestMode.Companion companion = RequestMode.b;
        switch (i2) {
            case 0:
                return RequestMode.REQUEST_MODE_INVALID.INSTANCE;
            case 1:
                return RequestMode.REQUEST_MODE_MANUAL_REFRESH.INSTANCE;
            case 2:
                return RequestMode.REQUEST_MODE_AUTO_REFRESH.INSTANCE;
            case 3:
                return RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE;
            case 4:
                return RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE;
            case 5:
                return RequestMode.REQUEST_MODE_TAB_CLICK.INSTANCE;
            case 6:
                return RequestMode.REQUEST_MODE_BL_LAUNCH.INSTANCE;
            default:
                return new RequestMode.Unrecognized(i2);
        }
    }
}
