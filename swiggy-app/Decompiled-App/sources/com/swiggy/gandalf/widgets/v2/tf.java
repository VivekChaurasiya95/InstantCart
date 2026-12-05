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
public final class tf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NBAV2Widgets(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(NBAWidgetV2.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NBAV2Widgets nBAV2Widgets = (NBAV2Widgets) obj;
        NBAWidgetV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, nBAV2Widgets.getNba_list());
        protoWriter.writeBytes(nBAV2Widgets.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NBAV2Widgets nBAV2Widgets = (NBAV2Widgets) obj;
        return NBAWidgetV2.ADAPTER.asRepeated().encodedSizeWithTag(1, nBAV2Widgets.getNba_list()) + nBAV2Widgets.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new NBAV2Widgets(Internal.m256redactElements(((NBAV2Widgets) obj).getNba_list(), NBAWidgetV2.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NBAV2Widgets nBAV2Widgets = (NBAV2Widgets) obj;
        reverseProtoWriter.writeBytes(nBAV2Widgets.unknownFields());
        NBAWidgetV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, nBAV2Widgets.getNba_list());
    }
}
