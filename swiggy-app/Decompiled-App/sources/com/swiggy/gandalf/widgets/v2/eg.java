package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class eg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferApplied(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferApplied offerApplied = (OfferApplied) obj;
        if (!Intrinsics.e(offerApplied.getOffer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerApplied.getOffer_id());
        }
        if (!Intrinsics.e(offerApplied.getListing_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerApplied.getListing_description());
        }
        if (!Intrinsics.e(offerApplied.getProduct_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerApplied.getProduct_description());
        }
        protoWriter.writeBytes(offerApplied.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferApplied offerApplied = (OfferApplied) obj;
        int iE = offerApplied.unknownFields().e();
        if (!Intrinsics.e(offerApplied.getOffer_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerApplied.getOffer_id());
        }
        if (!Intrinsics.e(offerApplied.getListing_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerApplied.getListing_description());
        }
        return !Intrinsics.e(offerApplied.getProduct_description(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, offerApplied.getProduct_description()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OfferApplied.a((OfferApplied) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferApplied offerApplied = (OfferApplied) obj;
        reverseProtoWriter.writeBytes(offerApplied.unknownFields());
        if (!Intrinsics.e(offerApplied.getProduct_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offerApplied.getProduct_description());
        }
        if (!Intrinsics.e(offerApplied.getListing_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerApplied.getListing_description());
        }
        if (Intrinsics.e(offerApplied.getOffer_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerApplied.getOffer_id());
    }
}
