package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class p0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.OfferPanel.AdditionalInfo(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.OfferPanel.AdditionalInfo additionalInfo = (Variation.OfferPanel.AdditionalInfo) obj;
        if (!Intrinsics.e(additionalInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, additionalInfo.getText());
        }
        if (!Intrinsics.e(additionalInfo.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, additionalInfo.getText_color());
        }
        if (!Intrinsics.e(additionalInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, additionalInfo.getBackground_color());
        }
        if (!Intrinsics.e(additionalInfo.getOffer_value(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, additionalInfo.getOffer_value());
        }
        protoWriter.writeBytes(additionalInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.OfferPanel.AdditionalInfo additionalInfo = (Variation.OfferPanel.AdditionalInfo) obj;
        int iE = additionalInfo.unknownFields().e();
        if (!Intrinsics.e(additionalInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, additionalInfo.getText());
        }
        if (!Intrinsics.e(additionalInfo.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, additionalInfo.getText_color());
        }
        if (!Intrinsics.e(additionalInfo.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, additionalInfo.getBackground_color());
        }
        return !Intrinsics.e(additionalInfo.getOffer_value(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, additionalInfo.getOffer_value()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Variation.OfferPanel.AdditionalInfo.a((Variation.OfferPanel.AdditionalInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.OfferPanel.AdditionalInfo additionalInfo = (Variation.OfferPanel.AdditionalInfo) obj;
        reverseProtoWriter.writeBytes(additionalInfo.unknownFields());
        if (!Intrinsics.e(additionalInfo.getOffer_value(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, additionalInfo.getOffer_value());
        }
        if (!Intrinsics.e(additionalInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, additionalInfo.getBackground_color());
        }
        if (!Intrinsics.e(additionalInfo.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, additionalInfo.getText_color());
        }
        if (Intrinsics.e(additionalInfo.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, additionalInfo.getText());
    }
}
