package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferCommsStyle(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferCommsStyle offerCommsStyle = (OfferCommsStyle) obj;
        if (!Intrinsics.e(offerCommsStyle.getDls_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerCommsStyle.getDls_color());
        }
        protoWriter.writeBytes(offerCommsStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferCommsStyle offerCommsStyle = (OfferCommsStyle) obj;
        int iE = offerCommsStyle.unknownFields().e();
        return !Intrinsics.e(offerCommsStyle.getDls_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, offerCommsStyle.getDls_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OfferCommsStyle.a((OfferCommsStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferCommsStyle offerCommsStyle = (OfferCommsStyle) obj;
        reverseProtoWriter.writeBytes(offerCommsStyle.unknownFields());
        if (Intrinsics.e(offerCommsStyle.getDls_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerCommsStyle.getDls_color());
    }
}
