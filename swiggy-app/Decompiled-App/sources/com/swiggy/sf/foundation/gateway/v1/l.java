package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        ConsentPageDetails consentPageDetailsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GetUserConsentResponse(iIntValue, strDecode, consentPageDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                consentPageDetailsDecode = ConsentPageDetails.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GetUserConsentResponse getUserConsentResponse = (GetUserConsentResponse) obj;
        if (getUserConsentResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(getUserConsentResponse.getStatus_code()));
        }
        if (!Intrinsics.e(getUserConsentResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, getUserConsentResponse.getStatus_message());
        }
        if (getUserConsentResponse.getPage_details() != null) {
            ConsentPageDetails.ADAPTER.encodeWithTag(protoWriter, 3, getUserConsentResponse.getPage_details());
        }
        protoWriter.writeBytes(getUserConsentResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GetUserConsentResponse getUserConsentResponse = (GetUserConsentResponse) obj;
        int iE = getUserConsentResponse.unknownFields().e();
        if (getUserConsentResponse.getStatus_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(getUserConsentResponse.getStatus_code()));
        }
        if (!Intrinsics.e(getUserConsentResponse.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, getUserConsentResponse.getStatus_message());
        }
        return getUserConsentResponse.getPage_details() != null ? ConsentPageDetails.ADAPTER.encodedSizeWithTag(3, getUserConsentResponse.getPage_details()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GetUserConsentResponse getUserConsentResponse = (GetUserConsentResponse) obj;
        ConsentPageDetails page_details = getUserConsentResponse.getPage_details();
        return GetUserConsentResponse.a(getUserConsentResponse, page_details != null ? ConsentPageDetails.ADAPTER.redact(page_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GetUserConsentResponse getUserConsentResponse = (GetUserConsentResponse) obj;
        reverseProtoWriter.writeBytes(getUserConsentResponse.unknownFields());
        if (getUserConsentResponse.getPage_details() != null) {
            ConsentPageDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 3, getUserConsentResponse.getPage_details());
        }
        if (!Intrinsics.e(getUserConsentResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, getUserConsentResponse.getStatus_message());
        }
        if (getUserConsentResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(getUserConsentResponse.getStatus_code()));
        }
    }
}
