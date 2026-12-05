package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        Communication communicationDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FailureResponse(iIntValue, strDecode, communicationDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                communicationDecode = Communication.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FailureResponse failureResponse = (FailureResponse) obj;
        if (failureResponse.getError_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(failureResponse.getError_code()));
        }
        if (!Intrinsics.e(failureResponse.getError_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, failureResponse.getError_message());
        }
        if (failureResponse.getCommunication() != null) {
            Communication.ADAPTER.encodeWithTag(protoWriter, 3, failureResponse.getCommunication());
        }
        protoWriter.writeBytes(failureResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FailureResponse failureResponse = (FailureResponse) obj;
        int iE = failureResponse.unknownFields().e();
        if (failureResponse.getError_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(failureResponse.getError_code()));
        }
        if (!Intrinsics.e(failureResponse.getError_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, failureResponse.getError_message());
        }
        return failureResponse.getCommunication() != null ? Communication.ADAPTER.encodedSizeWithTag(3, failureResponse.getCommunication()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FailureResponse failureResponse = (FailureResponse) obj;
        Communication communication = failureResponse.getCommunication();
        return FailureResponse.a(failureResponse, communication != null ? Communication.ADAPTER.redact(communication) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FailureResponse failureResponse = (FailureResponse) obj;
        reverseProtoWriter.writeBytes(failureResponse.unknownFields());
        if (failureResponse.getCommunication() != null) {
            Communication.ADAPTER.encodeWithTag(reverseProtoWriter, 3, failureResponse.getCommunication());
        }
        if (!Intrinsics.e(failureResponse.getError_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, failureResponse.getError_message());
        }
        if (failureResponse.getError_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(failureResponse.getError_code()));
        }
    }
}
