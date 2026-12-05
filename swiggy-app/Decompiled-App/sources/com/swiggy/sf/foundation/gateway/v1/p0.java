package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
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
                return new RequestEnricherDebugResponse(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        RequestEnricherDebugResponse requestEnricherDebugResponse = (RequestEnricherDebugResponse) obj;
        if (!Intrinsics.e(requestEnricherDebugResponse.getEnricher(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, requestEnricherDebugResponse.getEnricher());
        }
        if (!Intrinsics.e(requestEnricherDebugResponse.getEnricher_response(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, requestEnricherDebugResponse.getEnricher_response());
        }
        if (!Intrinsics.e(requestEnricherDebugResponse.getEnricher_err(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, requestEnricherDebugResponse.getEnricher_err());
        }
        if (!Intrinsics.e(requestEnricherDebugResponse.getEnricher_req(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, requestEnricherDebugResponse.getEnricher_req());
        }
        protoWriter.writeBytes(requestEnricherDebugResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RequestEnricherDebugResponse requestEnricherDebugResponse = (RequestEnricherDebugResponse) obj;
        int iE = requestEnricherDebugResponse.unknownFields().e();
        if (!Intrinsics.e(requestEnricherDebugResponse.getEnricher(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, requestEnricherDebugResponse.getEnricher());
        }
        if (!Intrinsics.e(requestEnricherDebugResponse.getEnricher_response(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, requestEnricherDebugResponse.getEnricher_response());
        }
        if (!Intrinsics.e(requestEnricherDebugResponse.getEnricher_err(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, requestEnricherDebugResponse.getEnricher_err());
        }
        return !Intrinsics.e(requestEnricherDebugResponse.getEnricher_req(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, requestEnricherDebugResponse.getEnricher_req()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RequestEnricherDebugResponse.a((RequestEnricherDebugResponse) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RequestEnricherDebugResponse requestEnricherDebugResponse = (RequestEnricherDebugResponse) obj;
        reverseProtoWriter.writeBytes(requestEnricherDebugResponse.unknownFields());
        if (!Intrinsics.e(requestEnricherDebugResponse.getEnricher_req(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, requestEnricherDebugResponse.getEnricher_req());
        }
        if (!Intrinsics.e(requestEnricherDebugResponse.getEnricher_err(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, requestEnricherDebugResponse.getEnricher_err());
        }
        if (!Intrinsics.e(requestEnricherDebugResponse.getEnricher_response(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, requestEnricherDebugResponse.getEnricher_response());
        }
        if (Intrinsics.e(requestEnricherDebugResponse.getEnricher(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, requestEnricherDebugResponse.getEnricher());
    }
}
