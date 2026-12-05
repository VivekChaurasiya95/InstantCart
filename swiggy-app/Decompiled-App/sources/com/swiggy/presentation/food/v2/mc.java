package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class mc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetSlot(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        StackedWidgetSlot stackedWidgetSlot = (StackedWidgetSlot) obj;
        if (!Intrinsics.e(stackedWidgetSlot.getFrom(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stackedWidgetSlot.getFrom());
        }
        if (!Intrinsics.e(stackedWidgetSlot.getTo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stackedWidgetSlot.getTo());
        }
        protoWriter.writeBytes(stackedWidgetSlot.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetSlot stackedWidgetSlot = (StackedWidgetSlot) obj;
        int iE = stackedWidgetSlot.unknownFields().e();
        if (!Intrinsics.e(stackedWidgetSlot.getFrom(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stackedWidgetSlot.getFrom());
        }
        return !Intrinsics.e(stackedWidgetSlot.getTo(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, stackedWidgetSlot.getTo()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return StackedWidgetSlot.a((StackedWidgetSlot) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetSlot stackedWidgetSlot = (StackedWidgetSlot) obj;
        reverseProtoWriter.writeBytes(stackedWidgetSlot.unknownFields());
        if (!Intrinsics.e(stackedWidgetSlot.getTo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stackedWidgetSlot.getTo());
        }
        if (Intrinsics.e(stackedWidgetSlot.getFrom(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stackedWidgetSlot.getFrom());
    }
}
