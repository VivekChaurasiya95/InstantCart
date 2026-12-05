package com.swiggy.presentation.dinersone.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        DigitalMenuConfig digitalMenuConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DigitalMenuConfigResponse(iIntValue, strDecode, digitalMenuConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                digitalMenuConfigDecode = DigitalMenuConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DigitalMenuConfigResponse digitalMenuConfigResponse = (DigitalMenuConfigResponse) obj;
        if (digitalMenuConfigResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(digitalMenuConfigResponse.getStatus_code()));
        }
        if (!Intrinsics.e(digitalMenuConfigResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, digitalMenuConfigResponse.getStatus_message());
        }
        if (digitalMenuConfigResponse.getConfig() != null) {
            DigitalMenuConfig.ADAPTER.encodeWithTag(protoWriter, 3, digitalMenuConfigResponse.getConfig());
        }
        protoWriter.writeBytes(digitalMenuConfigResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DigitalMenuConfigResponse digitalMenuConfigResponse = (DigitalMenuConfigResponse) obj;
        int iE = digitalMenuConfigResponse.unknownFields().e();
        if (digitalMenuConfigResponse.getStatus_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(digitalMenuConfigResponse.getStatus_code()));
        }
        if (!Intrinsics.e(digitalMenuConfigResponse.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, digitalMenuConfigResponse.getStatus_message());
        }
        return digitalMenuConfigResponse.getConfig() != null ? DigitalMenuConfig.ADAPTER.encodedSizeWithTag(3, digitalMenuConfigResponse.getConfig()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DigitalMenuConfigResponse digitalMenuConfigResponse = (DigitalMenuConfigResponse) obj;
        DigitalMenuConfig config = digitalMenuConfigResponse.getConfig();
        return DigitalMenuConfigResponse.a(digitalMenuConfigResponse, config != null ? DigitalMenuConfig.ADAPTER.redact(config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DigitalMenuConfigResponse digitalMenuConfigResponse = (DigitalMenuConfigResponse) obj;
        reverseProtoWriter.writeBytes(digitalMenuConfigResponse.unknownFields());
        if (digitalMenuConfigResponse.getConfig() != null) {
            DigitalMenuConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, digitalMenuConfigResponse.getConfig());
        }
        if (!Intrinsics.e(digitalMenuConfigResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, digitalMenuConfigResponse.getStatus_message());
        }
        if (digitalMenuConfigResponse.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(digitalMenuConfigResponse.getStatus_code()));
        }
    }
}
