package com.swiggy.im.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class v6 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Variation.OfferCallout.OfferCalloutType> protoAdapter = Variation.OfferCallout.OfferCalloutType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new Variation.OfferCallout.OfferCalloutType.Unrecognized(i2) : Variation.OfferCallout.OfferCalloutType.OFFER_CALLOUT_TYPE_BXGY.INSTANCE;
        }
        return Variation.OfferCallout.OfferCalloutType.OFFER_CALLOUT_TYPE_INVALID.INSTANCE;
    }
}
