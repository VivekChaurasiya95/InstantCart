package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RefundCroutonDetailsCTA(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        RefundCroutonDetailsCTA refundCroutonDetailsCTA = (RefundCroutonDetailsCTA) obj;
        if (!Intrinsics.e(refundCroutonDetailsCTA.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, refundCroutonDetailsCTA.getText());
        }
        if (!Intrinsics.e(refundCroutonDetailsCTA.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, refundCroutonDetailsCTA.getLink());
        }
        if (!Intrinsics.e(refundCroutonDetailsCTA.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, refundCroutonDetailsCTA.getType());
        }
        protoWriter.writeBytes(refundCroutonDetailsCTA.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RefundCroutonDetailsCTA refundCroutonDetailsCTA = (RefundCroutonDetailsCTA) obj;
        int iE = refundCroutonDetailsCTA.unknownFields().e();
        if (!Intrinsics.e(refundCroutonDetailsCTA.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, refundCroutonDetailsCTA.getText());
        }
        if (!Intrinsics.e(refundCroutonDetailsCTA.getLink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, refundCroutonDetailsCTA.getLink());
        }
        return !Intrinsics.e(refundCroutonDetailsCTA.getType(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, refundCroutonDetailsCTA.getType()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RefundCroutonDetailsCTA.a((RefundCroutonDetailsCTA) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RefundCroutonDetailsCTA refundCroutonDetailsCTA = (RefundCroutonDetailsCTA) obj;
        reverseProtoWriter.writeBytes(refundCroutonDetailsCTA.unknownFields());
        if (!Intrinsics.e(refundCroutonDetailsCTA.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, refundCroutonDetailsCTA.getType());
        }
        if (!Intrinsics.e(refundCroutonDetailsCTA.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, refundCroutonDetailsCTA.getLink());
        }
        if (Intrinsics.e(refundCroutonDetailsCTA.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, refundCroutonDetailsCTA.getText());
    }
}
