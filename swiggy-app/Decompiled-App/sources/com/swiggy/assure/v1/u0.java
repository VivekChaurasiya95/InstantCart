package com.swiggy.assure.v1;

import com.google.type.Money;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class u0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Money moneyDecode = null;
        String strDecode = "";
        Variation.Price.OfferApplied offerAppliedDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Price.MaxSaverPrice(moneyDecode, offerAppliedDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                moneyDecode = Money.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                offerAppliedDecode = Variation.Price.OfferApplied.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.Price.MaxSaverPrice maxSaverPrice = (Variation.Price.MaxSaverPrice) obj;
        if (maxSaverPrice.getOffer_price() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 1, maxSaverPrice.getOffer_price());
        }
        if (maxSaverPrice.getOffer_details() != null) {
            Variation.Price.OfferApplied.ADAPTER.encodeWithTag(protoWriter, 2, maxSaverPrice.getOffer_details());
        }
        if (!Intrinsics.e(maxSaverPrice.getUnit_level_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, maxSaverPrice.getUnit_level_price());
        }
        protoWriter.writeBytes(maxSaverPrice.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.Price.MaxSaverPrice maxSaverPrice = (Variation.Price.MaxSaverPrice) obj;
        int iE = maxSaverPrice.unknownFields().e();
        if (maxSaverPrice.getOffer_price() != null) {
            iE += Money.ADAPTER.encodedSizeWithTag(1, maxSaverPrice.getOffer_price());
        }
        if (maxSaverPrice.getOffer_details() != null) {
            iE += Variation.Price.OfferApplied.ADAPTER.encodedSizeWithTag(2, maxSaverPrice.getOffer_details());
        }
        return !Intrinsics.e(maxSaverPrice.getUnit_level_price(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, maxSaverPrice.getUnit_level_price()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.Price.MaxSaverPrice maxSaverPrice = (Variation.Price.MaxSaverPrice) obj;
        Money offer_price = maxSaverPrice.getOffer_price();
        Money moneyRedact = offer_price != null ? Money.ADAPTER.redact(offer_price) : null;
        Variation.Price.OfferApplied offer_details = maxSaverPrice.getOffer_details();
        return Variation.Price.MaxSaverPrice.a(maxSaverPrice, moneyRedact, offer_details != null ? Variation.Price.OfferApplied.ADAPTER.redact(offer_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Price.MaxSaverPrice maxSaverPrice = (Variation.Price.MaxSaverPrice) obj;
        reverseProtoWriter.writeBytes(maxSaverPrice.unknownFields());
        if (!Intrinsics.e(maxSaverPrice.getUnit_level_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, maxSaverPrice.getUnit_level_price());
        }
        if (maxSaverPrice.getOffer_details() != null) {
            Variation.Price.OfferApplied.ADAPTER.encodeWithTag(reverseProtoWriter, 2, maxSaverPrice.getOffer_details());
        }
        if (maxSaverPrice.getOffer_price() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 1, maxSaverPrice.getOffer_price());
        }
    }
}
