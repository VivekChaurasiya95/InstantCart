package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ig extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferTagInfo(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        OfferTagInfo offerTagInfo = (OfferTagInfo) obj;
        if (!Intrinsics.e(offerTagInfo.getOffer_tag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerTagInfo.getOffer_tag());
        }
        if (!Intrinsics.e(offerTagInfo.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerTagInfo.getText_color());
        }
        if (!Intrinsics.e(offerTagInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerTagInfo.getBackground_color());
        }
        protoWriter.writeBytes(offerTagInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferTagInfo offerTagInfo = (OfferTagInfo) obj;
        int iE = offerTagInfo.unknownFields().e();
        if (!Intrinsics.e(offerTagInfo.getOffer_tag(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerTagInfo.getOffer_tag());
        }
        if (!Intrinsics.e(offerTagInfo.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerTagInfo.getText_color());
        }
        return !Intrinsics.e(offerTagInfo.getBackground_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, offerTagInfo.getBackground_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OfferTagInfo.a((OfferTagInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferTagInfo offerTagInfo = (OfferTagInfo) obj;
        reverseProtoWriter.writeBytes(offerTagInfo.unknownFields());
        if (!Intrinsics.e(offerTagInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offerTagInfo.getBackground_color());
        }
        if (!Intrinsics.e(offerTagInfo.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerTagInfo.getText_color());
        }
        if (Intrinsics.e(offerTagInfo.getOffer_tag(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerTagInfo.getOffer_tag());
    }
}
