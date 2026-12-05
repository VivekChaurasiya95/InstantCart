package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class kg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferTimerTextInfo(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        OfferTimerTextInfo offerTimerTextInfo = (OfferTimerTextInfo) obj;
        if (!Intrinsics.e(offerTimerTextInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerTimerTextInfo.getText());
        }
        if (!Intrinsics.e(offerTimerTextInfo.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerTimerTextInfo.getText_color());
        }
        if (!Intrinsics.e(offerTimerTextInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerTimerTextInfo.getIcon());
        }
        protoWriter.writeBytes(offerTimerTextInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferTimerTextInfo offerTimerTextInfo = (OfferTimerTextInfo) obj;
        int iE = offerTimerTextInfo.unknownFields().e();
        if (!Intrinsics.e(offerTimerTextInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerTimerTextInfo.getText());
        }
        if (!Intrinsics.e(offerTimerTextInfo.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerTimerTextInfo.getText_color());
        }
        return !Intrinsics.e(offerTimerTextInfo.getIcon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, offerTimerTextInfo.getIcon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OfferTimerTextInfo.a((OfferTimerTextInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferTimerTextInfo offerTimerTextInfo = (OfferTimerTextInfo) obj;
        reverseProtoWriter.writeBytes(offerTimerTextInfo.unknownFields());
        if (!Intrinsics.e(offerTimerTextInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offerTimerTextInfo.getIcon());
        }
        if (!Intrinsics.e(offerTimerTextInfo.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerTimerTextInfo.getText_color());
        }
        if (Intrinsics.e(offerTimerTextInfo.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerTimerTextInfo.getText());
    }
}
