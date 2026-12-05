package com.swiggy.presentation.dinersone.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        DigitalMenuUserSessionConfig digitalMenuUserSessionConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DigitalMenuUserSessionConfigResponse(iIntValue, strDecode, digitalMenuUserSessionConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                digitalMenuUserSessionConfigDecode = DigitalMenuUserSessionConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DigitalMenuUserSessionConfigResponse digitalMenuUserSessionConfigResponse = (DigitalMenuUserSessionConfigResponse) obj;
        if (digitalMenuUserSessionConfigResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(digitalMenuUserSessionConfigResponse.getStatus_code()));
        }
        if (!Intrinsics.e(digitalMenuUserSessionConfigResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, digitalMenuUserSessionConfigResponse.getStatus_message());
        }
        if (digitalMenuUserSessionConfigResponse.getConfig() != null) {
            DigitalMenuUserSessionConfig.ADAPTER.encodeWithTag(protoWriter, 3, digitalMenuUserSessionConfigResponse.getConfig());
        }
        protoWriter.writeBytes(digitalMenuUserSessionConfigResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DigitalMenuUserSessionConfigResponse digitalMenuUserSessionConfigResponse = (DigitalMenuUserSessionConfigResponse) obj;
        int iE = digitalMenuUserSessionConfigResponse.unknownFields().e();
        if (digitalMenuUserSessionConfigResponse.getStatus_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(digitalMenuUserSessionConfigResponse.getStatus_code()));
        }
        if (!Intrinsics.e(digitalMenuUserSessionConfigResponse.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, digitalMenuUserSessionConfigResponse.getStatus_message());
        }
        return digitalMenuUserSessionConfigResponse.getConfig() != null ? DigitalMenuUserSessionConfig.ADAPTER.encodedSizeWithTag(3, digitalMenuUserSessionConfigResponse.getConfig()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DigitalMenuUserSessionConfigResponse digitalMenuUserSessionConfigResponse = (DigitalMenuUserSessionConfigResponse) obj;
        DigitalMenuUserSessionConfig config = digitalMenuUserSessionConfigResponse.getConfig();
        return DigitalMenuUserSessionConfigResponse.a(digitalMenuUserSessionConfigResponse, config != null ? DigitalMenuUserSessionConfig.ADAPTER.redact(config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DigitalMenuUserSessionConfigResponse digitalMenuUserSessionConfigResponse = (DigitalMenuUserSessionConfigResponse) obj;
        reverseProtoWriter.writeBytes(digitalMenuUserSessionConfigResponse.unknownFields());
        if (digitalMenuUserSessionConfigResponse.getConfig() != null) {
            DigitalMenuUserSessionConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, digitalMenuUserSessionConfigResponse.getConfig());
        }
        if (!Intrinsics.e(digitalMenuUserSessionConfigResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, digitalMenuUserSessionConfigResponse.getStatus_message());
        }
        if (digitalMenuUserSessionConfigResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(digitalMenuUserSessionConfigResponse.getStatus_code()));
        }
    }
}
