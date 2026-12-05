package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class yb extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<IplFloatyWidget.FloatyType> protoAdapter = IplFloatyWidget.FloatyType.ADAPTER;
        switch (i2) {
            case 0:
                return IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID.INSTANCE;
            case 1:
                return IplFloatyWidget.FloatyType.FLOATY_TYPE_DEFAULT.INSTANCE;
            case 2:
                return IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL.INSTANCE;
            case 3:
                return IplFloatyWidget.FloatyType.FLOATY_TYPE_INSTARUSH.INSTANCE;
            case 4:
                return IplFloatyWidget.FloatyType.FLOATY_TYPE_TIMED_FREE_CASH.INSTANCE;
            case 5:
                return IplFloatyWidget.FloatyType.FLOATY_TYPE_FOOD_DEALS.INSTANCE;
            case 6:
                return IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL_IM_SIXES.INSTANCE;
            default:
                return new IplFloatyWidget.FloatyType.Unrecognized(i2);
        }
    }
}
