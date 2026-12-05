package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Serviceability(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Serviceability serviceability = (Serviceability) obj;
        if (!Intrinsics.e(serviceability.getStatus(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, serviceability.getStatus());
        }
        if (!Intrinsics.e(serviceability.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, serviceability.getStatus_message());
        }
        protoWriter.writeBytes(serviceability.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Serviceability serviceability = (Serviceability) obj;
        int iE = serviceability.unknownFields().e();
        if (!Intrinsics.e(serviceability.getStatus(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, serviceability.getStatus());
        }
        return !Intrinsics.e(serviceability.getStatus_message(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, serviceability.getStatus_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Serviceability.a((Serviceability) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Serviceability serviceability = (Serviceability) obj;
        reverseProtoWriter.writeBytes(serviceability.unknownFields());
        if (!Intrinsics.e(serviceability.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, serviceability.getStatus_message());
        }
        if (Intrinsics.e(serviceability.getStatus(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, serviceability.getStatus());
    }
}
