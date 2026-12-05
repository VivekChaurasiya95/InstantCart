package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class lc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetServiceability(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        StackedWidgetServiceability stackedWidgetServiceability = (StackedWidgetServiceability) obj;
        if (!Intrinsics.e(stackedWidgetServiceability.getStatus(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stackedWidgetServiceability.getStatus());
        }
        if (!Intrinsics.e(stackedWidgetServiceability.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stackedWidgetServiceability.getStatus_message());
        }
        protoWriter.writeBytes(stackedWidgetServiceability.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetServiceability stackedWidgetServiceability = (StackedWidgetServiceability) obj;
        int iE = stackedWidgetServiceability.unknownFields().e();
        if (!Intrinsics.e(stackedWidgetServiceability.getStatus(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stackedWidgetServiceability.getStatus());
        }
        return !Intrinsics.e(stackedWidgetServiceability.getStatus_message(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, stackedWidgetServiceability.getStatus_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return StackedWidgetServiceability.a((StackedWidgetServiceability) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetServiceability stackedWidgetServiceability = (StackedWidgetServiceability) obj;
        reverseProtoWriter.writeBytes(stackedWidgetServiceability.unknownFields());
        if (!Intrinsics.e(stackedWidgetServiceability.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stackedWidgetServiceability.getStatus_message());
        }
        if (Intrinsics.e(stackedWidgetServiceability.getStatus(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stackedWidgetServiceability.getStatus());
    }
}
