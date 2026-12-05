package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReviewInfo.Comms(strDecode, jLongValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReviewInfo.Comms comms = (ReviewInfo.Comms) obj;
        if (!Intrinsics.e(comms.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, comms.getMessage());
        }
        if (comms.getTimestamp() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(comms.getTimestamp()));
        }
        protoWriter.writeBytes(comms.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReviewInfo.Comms comms = (ReviewInfo.Comms) obj;
        int iE = comms.unknownFields().e();
        if (!Intrinsics.e(comms.getMessage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, comms.getMessage());
        }
        return comms.getTimestamp() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(comms.getTimestamp())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ReviewInfo.Comms.a((ReviewInfo.Comms) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReviewInfo.Comms comms = (ReviewInfo.Comms) obj;
        reverseProtoWriter.writeBytes(comms.unknownFields());
        if (comms.getTimestamp() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(comms.getTimestamp()));
        }
        if (Intrinsics.e(comms.getMessage(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, comms.getMessage());
    }
}
