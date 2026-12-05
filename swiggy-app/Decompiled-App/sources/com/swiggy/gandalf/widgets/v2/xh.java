package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PollingResponse(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(WidgetInfo.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PollingResponse pollingResponse = (PollingResponse) obj;
        WidgetInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, pollingResponse.getWidgets());
        protoWriter.writeBytes(pollingResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PollingResponse pollingResponse = (PollingResponse) obj;
        return WidgetInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, pollingResponse.getWidgets()) + pollingResponse.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new PollingResponse(Internal.m256redactElements(((PollingResponse) obj).getWidgets(), WidgetInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PollingResponse pollingResponse = (PollingResponse) obj;
        reverseProtoWriter.writeBytes(pollingResponse.unknownFields());
        WidgetInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, pollingResponse.getWidgets());
    }
}
