package com.swiggy.just.v1;

import com.google.type.Money;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Money moneyDecode = null;
        Variation.Price.OfferApplied offerAppliedDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Price.ReferencePrice(strDecode, moneyDecode, offerAppliedDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                moneyDecode = Money.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                offerAppliedDecode = Variation.Price.OfferApplied.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.Price.ReferencePrice referencePrice = (Variation.Price.ReferencePrice) obj;
        if (!Intrinsics.e(referencePrice.getLabel(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, referencePrice.getLabel());
        }
        if (referencePrice.getValue_() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 2, referencePrice.getValue_());
        }
        if (referencePrice.getOffer_details() != null) {
            Variation.Price.OfferApplied.ADAPTER.encodeWithTag(protoWriter, 3, referencePrice.getOffer_details());
        }
        protoWriter.writeBytes(referencePrice.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.Price.ReferencePrice referencePrice = (Variation.Price.ReferencePrice) obj;
        int iE = referencePrice.unknownFields().e();
        if (!Intrinsics.e(referencePrice.getLabel(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, referencePrice.getLabel());
        }
        if (referencePrice.getValue_() != null) {
            iE += Money.ADAPTER.encodedSizeWithTag(2, referencePrice.getValue_());
        }
        return referencePrice.getOffer_details() != null ? Variation.Price.OfferApplied.ADAPTER.encodedSizeWithTag(3, referencePrice.getOffer_details()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.Price.ReferencePrice referencePrice = (Variation.Price.ReferencePrice) obj;
        Money value_ = referencePrice.getValue_();
        Money moneyRedact = value_ != null ? Money.ADAPTER.redact(value_) : null;
        Variation.Price.OfferApplied offer_details = referencePrice.getOffer_details();
        return Variation.Price.ReferencePrice.a(referencePrice, moneyRedact, offer_details != null ? Variation.Price.OfferApplied.ADAPTER.redact(offer_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Price.ReferencePrice referencePrice = (Variation.Price.ReferencePrice) obj;
        reverseProtoWriter.writeBytes(referencePrice.unknownFields());
        if (referencePrice.getOffer_details() != null) {
            Variation.Price.OfferApplied.ADAPTER.encodeWithTag(reverseProtoWriter, 3, referencePrice.getOffer_details());
        }
        if (referencePrice.getValue_() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 2, referencePrice.getValue_());
        }
        if (Intrinsics.e(referencePrice.getLabel(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, referencePrice.getLabel());
    }
}
