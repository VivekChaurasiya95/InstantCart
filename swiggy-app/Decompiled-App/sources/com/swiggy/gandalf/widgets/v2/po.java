package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class po extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<TextBannerDisplayType> protoAdapter = TextBannerDisplayType.ADAPTER;
        switch (i2) {
            case 0:
                return TextBannerDisplayType.TEXT_BANNER_DISPLAY_TYPE_INVALID.INSTANCE;
            case 1:
                return TextBannerDisplayType.TEXT_BANNER_DISPLAY_TYPE_DEFAULT.INSTANCE;
            case 2:
                return TextBannerDisplayType.TEXT_BANNER_DISPLAY_TYPE_DINEOUT_SAVINGS.INSTANCE;
            case 3:
                return TextBannerDisplayType.TEXT_BANNER_DISPLAY_TYPE_DINEOUT_PURCHASE_INTRO.INSTANCE;
            case 4:
                return TextBannerDisplayType.TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CANCEL_RESERVATION.INSTANCE;
            case 5:
                return TextBannerDisplayType.TEXT_BANNER_DISPLAY_TYPE_DINEOUT_CHARGE_CALLOUT.INSTANCE;
            case 6:
                return TextBannerDisplayType.TEXT_BANNER_DISPLAY_TYPE_DINEOUT_EVENTS.INSTANCE;
            default:
                return new TextBannerDisplayType.Unrecognized(i2);
        }
    }
}
