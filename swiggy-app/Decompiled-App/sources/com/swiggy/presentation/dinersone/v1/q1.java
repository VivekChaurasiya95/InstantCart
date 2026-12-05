package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TablePin tablePinDecode = null;
        Response responseDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Info(tablePinDecode, responseDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                tablePinDecode = TablePin.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                responseDecode = Response.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Info info = (Info) obj;
        TablePin.ADAPTER.encodeWithTag(protoWriter, 1, info.getTable_pin());
        Response.ADAPTER.encodeWithTag(protoWriter, 2, info.getQuick_action_response());
        protoWriter.writeBytes(info.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Info info = (Info) obj;
        return Response.ADAPTER.encodedSizeWithTag(2, info.getQuick_action_response()) + TablePin.ADAPTER.encodedSizeWithTag(1, info.getTable_pin()) + info.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Info info = (Info) obj;
        TablePin table_pin = info.getTable_pin();
        TablePin tablePinRedact = table_pin != null ? TablePin.ADAPTER.redact(table_pin) : null;
        Response quick_action_response = info.getQuick_action_response();
        return new Info(tablePinRedact, quick_action_response != null ? Response.ADAPTER.redact(quick_action_response) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Info info = (Info) obj;
        reverseProtoWriter.writeBytes(info.unknownFields());
        Response.ADAPTER.encodeWithTag(reverseProtoWriter, 2, info.getQuick_action_response());
        TablePin.ADAPTER.encodeWithTag(reverseProtoWriter, 1, info.getTable_pin());
    }
}
