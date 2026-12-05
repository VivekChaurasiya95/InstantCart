package com.google.rpc;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Status(iIntValue, strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(AnyMessage.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Status status = (Status) obj;
        if (status.getCode() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(status.getCode()));
        }
        if (!Intrinsics.e(status.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, status.getMessage());
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, status.getDetails());
        protoWriter.writeBytes(status.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Status status = (Status) obj;
        int iE = status.unknownFields().e();
        if (status.getCode() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(status.getCode()));
        }
        if (!Intrinsics.e(status.getMessage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, status.getMessage());
        }
        return AnyMessage.ADAPTER.asRepeated().encodedSizeWithTag(3, status.getDetails()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Status status = (Status) obj;
        return Status.a(status, Internal.m256redactElements(status.getDetails(), AnyMessage.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Status status = (Status) obj;
        reverseProtoWriter.writeBytes(status.unknownFields());
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, status.getDetails());
        if (!Intrinsics.e(status.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, status.getMessage());
        }
        if (status.getCode() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(status.getCode()));
        }
    }
}
