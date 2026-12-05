package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        GetBillPayload getBillPayloadDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GetBillResponse(iIntValue, strDecode, getBillPayloadDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                getBillPayloadDecode = GetBillPayload.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GetBillResponse getBillResponse = (GetBillResponse) obj;
        if (getBillResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(getBillResponse.getStatus_code()));
        }
        if (!Intrinsics.e(getBillResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, getBillResponse.getStatus_message());
        }
        if (getBillResponse.getGet_bill() != null) {
            GetBillPayload.ADAPTER.encodeWithTag(protoWriter, 3, getBillResponse.getGet_bill());
        }
        protoWriter.writeBytes(getBillResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GetBillResponse getBillResponse = (GetBillResponse) obj;
        int iE = getBillResponse.unknownFields().e();
        if (getBillResponse.getStatus_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(getBillResponse.getStatus_code()));
        }
        if (!Intrinsics.e(getBillResponse.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, getBillResponse.getStatus_message());
        }
        return getBillResponse.getGet_bill() != null ? GetBillPayload.ADAPTER.encodedSizeWithTag(3, getBillResponse.getGet_bill()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GetBillResponse getBillResponse = (GetBillResponse) obj;
        GetBillPayload get_bill = getBillResponse.getGet_bill();
        return GetBillResponse.a(getBillResponse, get_bill != null ? GetBillPayload.ADAPTER.redact(get_bill) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GetBillResponse getBillResponse = (GetBillResponse) obj;
        reverseProtoWriter.writeBytes(getBillResponse.unknownFields());
        if (getBillResponse.getGet_bill() != null) {
            GetBillPayload.ADAPTER.encodeWithTag(reverseProtoWriter, 3, getBillResponse.getGet_bill());
        }
        if (!Intrinsics.e(getBillResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, getBillResponse.getStatus_message());
        }
        if (getBillResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(getBillResponse.getStatus_code()));
        }
    }
}
