package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VerifyPin(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        VerifyPin verifyPin = (VerifyPin) obj;
        if (!Intrinsics.e(verifyPin.getStatus(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, verifyPin.getStatus());
        }
        if (!Intrinsics.e(verifyPin.getParent_order_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, verifyPin.getParent_order_id());
        }
        protoWriter.writeBytes(verifyPin.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VerifyPin verifyPin = (VerifyPin) obj;
        int iE = verifyPin.unknownFields().e();
        if (!Intrinsics.e(verifyPin.getStatus(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, verifyPin.getStatus());
        }
        return !Intrinsics.e(verifyPin.getParent_order_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, verifyPin.getParent_order_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return VerifyPin.a((VerifyPin) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VerifyPin verifyPin = (VerifyPin) obj;
        reverseProtoWriter.writeBytes(verifyPin.unknownFields());
        if (!Intrinsics.e(verifyPin.getParent_order_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, verifyPin.getParent_order_id());
        }
        if (Intrinsics.e(verifyPin.getStatus(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, verifyPin.getStatus());
    }
}
