package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PayAtRestaurantOffers.Offer.Header(textInfoDecode, textInfoDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PayAtRestaurantOffers.Offer.Header header = (PayAtRestaurantOffers.Offer.Header) obj;
        if (header.getDefault() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, header.getDefault());
        }
        if (header.getExpired() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, header.getExpired());
        }
        protoWriter.writeBytes(header.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PayAtRestaurantOffers.Offer.Header header = (PayAtRestaurantOffers.Offer.Header) obj;
        int iE = header.unknownFields().e();
        if (header.getDefault() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, header.getDefault());
        }
        return header.getExpired() != null ? TextInfo.ADAPTER.encodedSizeWithTag(2, header.getExpired()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PayAtRestaurantOffers.Offer.Header header = (PayAtRestaurantOffers.Offer.Header) obj;
        TextInfo textInfo = header.getDefault();
        TextInfo textInfoRedact = textInfo != null ? TextInfo.ADAPTER.redact(textInfo) : null;
        TextInfo expired = header.getExpired();
        return new PayAtRestaurantOffers.Offer.Header(textInfoRedact, expired != null ? TextInfo.ADAPTER.redact(expired) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PayAtRestaurantOffers.Offer.Header header = (PayAtRestaurantOffers.Offer.Header) obj;
        reverseProtoWriter.writeBytes(header.unknownFields());
        if (header.getExpired() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, header.getExpired());
        }
        if (header.getDefault() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, header.getDefault());
        }
    }
}
