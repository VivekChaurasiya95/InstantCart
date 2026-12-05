package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GetWidgetsByIDResponse(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        GetWidgetsByIDResponse getWidgetsByIDResponse = (GetWidgetsByIDResponse) obj;
        WidgetInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getWidgetsByIDResponse.getWidgets());
        protoWriter.writeBytes(getWidgetsByIDResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GetWidgetsByIDResponse getWidgetsByIDResponse = (GetWidgetsByIDResponse) obj;
        return WidgetInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, getWidgetsByIDResponse.getWidgets()) + getWidgetsByIDResponse.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new GetWidgetsByIDResponse(Internal.m256redactElements(((GetWidgetsByIDResponse) obj).getWidgets(), WidgetInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GetWidgetsByIDResponse getWidgetsByIDResponse = (GetWidgetsByIDResponse) obj;
        reverseProtoWriter.writeBytes(getWidgetsByIDResponse.unknownFields());
        WidgetInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, getWidgetsByIDResponse.getWidgets());
    }
}
