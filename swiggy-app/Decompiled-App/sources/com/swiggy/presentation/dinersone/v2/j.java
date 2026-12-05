package com.swiggy.presentation.dinersone.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UpdateDigitalMenuUserConsentResponse(iIntValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UpdateDigitalMenuUserConsentResponse updateDigitalMenuUserConsentResponse = (UpdateDigitalMenuUserConsentResponse) obj;
        if (updateDigitalMenuUserConsentResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(updateDigitalMenuUserConsentResponse.getStatus_code()));
        }
        if (!Intrinsics.e(updateDigitalMenuUserConsentResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, updateDigitalMenuUserConsentResponse.getStatus_message());
        }
        protoWriter.writeBytes(updateDigitalMenuUserConsentResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UpdateDigitalMenuUserConsentResponse updateDigitalMenuUserConsentResponse = (UpdateDigitalMenuUserConsentResponse) obj;
        int iE = updateDigitalMenuUserConsentResponse.unknownFields().e();
        if (updateDigitalMenuUserConsentResponse.getStatus_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(updateDigitalMenuUserConsentResponse.getStatus_code()));
        }
        return !Intrinsics.e(updateDigitalMenuUserConsentResponse.getStatus_message(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, updateDigitalMenuUserConsentResponse.getStatus_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return UpdateDigitalMenuUserConsentResponse.a((UpdateDigitalMenuUserConsentResponse) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UpdateDigitalMenuUserConsentResponse updateDigitalMenuUserConsentResponse = (UpdateDigitalMenuUserConsentResponse) obj;
        reverseProtoWriter.writeBytes(updateDigitalMenuUserConsentResponse.unknownFields());
        if (!Intrinsics.e(updateDigitalMenuUserConsentResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, updateDigitalMenuUserConsentResponse.getStatus_message());
        }
        if (updateDigitalMenuUserConsentResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(updateDigitalMenuUserConsentResponse.getStatus_code()));
        }
    }
}
