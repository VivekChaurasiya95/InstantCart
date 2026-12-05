package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        OfferInfo offerInfoDecode = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Offer(offerInfoDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                offerInfoDecode = OfferInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Offer offer = (Offer) obj;
        if (offer.getInfo() != null) {
            OfferInfo.ADAPTER.encodeWithTag(protoWriter, 1, offer.getInfo());
        }
        if (offer.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, offer.getCta());
        }
        protoWriter.writeBytes(offer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Offer offer = (Offer) obj;
        int iE = offer.unknownFields().e();
        if (offer.getInfo() != null) {
            iE += OfferInfo.ADAPTER.encodedSizeWithTag(1, offer.getInfo());
        }
        return offer.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(2, offer.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Offer offer = (Offer) obj;
        OfferInfo info = offer.getInfo();
        OfferInfo offerInfoRedact = info != null ? OfferInfo.ADAPTER.redact(info) : null;
        Cta cta = offer.getCta();
        return new Offer(offerInfoRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Offer offer = (Offer) obj;
        reverseProtoWriter.writeBytes(offer.unknownFields());
        if (offer.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offer.getCta());
        }
        if (offer.getInfo() != null) {
            OfferInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offer.getInfo());
        }
    }
}
