package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        VerifyPin verifyPinDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VerifyPinResponse(iIntValue, strDecode, verifyPinDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                verifyPinDecode = VerifyPin.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VerifyPinResponse verifyPinResponse = (VerifyPinResponse) obj;
        if (verifyPinResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(verifyPinResponse.getStatus_code()));
        }
        if (!Intrinsics.e(verifyPinResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, verifyPinResponse.getStatus_message());
        }
        if (verifyPinResponse.getVerify_pin() != null) {
            VerifyPin.ADAPTER.encodeWithTag(protoWriter, 3, verifyPinResponse.getVerify_pin());
        }
        protoWriter.writeBytes(verifyPinResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VerifyPinResponse verifyPinResponse = (VerifyPinResponse) obj;
        int iE = verifyPinResponse.unknownFields().e();
        if (verifyPinResponse.getStatus_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(verifyPinResponse.getStatus_code()));
        }
        if (!Intrinsics.e(verifyPinResponse.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, verifyPinResponse.getStatus_message());
        }
        return verifyPinResponse.getVerify_pin() != null ? VerifyPin.ADAPTER.encodedSizeWithTag(3, verifyPinResponse.getVerify_pin()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VerifyPinResponse verifyPinResponse = (VerifyPinResponse) obj;
        VerifyPin verify_pin = verifyPinResponse.getVerify_pin();
        return VerifyPinResponse.a(verifyPinResponse, verify_pin != null ? VerifyPin.ADAPTER.redact(verify_pin) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VerifyPinResponse verifyPinResponse = (VerifyPinResponse) obj;
        reverseProtoWriter.writeBytes(verifyPinResponse.unknownFields());
        if (verifyPinResponse.getVerify_pin() != null) {
            VerifyPin.ADAPTER.encodeWithTag(reverseProtoWriter, 3, verifyPinResponse.getVerify_pin());
        }
        if (!Intrinsics.e(verifyPinResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, verifyPinResponse.getStatus_message());
        }
        if (verifyPinResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(verifyPinResponse.getStatus_code()));
        }
    }
}
