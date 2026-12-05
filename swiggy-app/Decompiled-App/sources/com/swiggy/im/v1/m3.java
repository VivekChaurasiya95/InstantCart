package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OffersCard(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(OfferPanel.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OffersCard offersCard = (OffersCard) obj;
        OfferPanel.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, offersCard.getOffer_panels());
        protoWriter.writeBytes(offersCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OffersCard offersCard = (OffersCard) obj;
        return OfferPanel.ADAPTER.asRepeated().encodedSizeWithTag(1, offersCard.getOffer_panels()) + offersCard.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new OffersCard(Internal.m256redactElements(((OffersCard) obj).getOffer_panels(), OfferPanel.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OffersCard offersCard = (OffersCard) obj;
        reverseProtoWriter.writeBytes(offersCard.unknownFields());
        OfferPanel.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, offersCard.getOffer_panels());
    }
}
