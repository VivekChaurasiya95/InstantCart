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
public final class hn extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SuccessResponse.PageConfigs(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Card.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SuccessResponse.PageConfigs pageConfigs = (SuccessResponse.PageConfigs) obj;
        Card.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, pageConfigs.getConfig_info());
        protoWriter.writeBytes(pageConfigs.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SuccessResponse.PageConfigs pageConfigs = (SuccessResponse.PageConfigs) obj;
        return Card.ADAPTER.asRepeated().encodedSizeWithTag(1, pageConfigs.getConfig_info()) + pageConfigs.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new SuccessResponse.PageConfigs(Internal.m256redactElements(((SuccessResponse.PageConfigs) obj).getConfig_info(), Card.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SuccessResponse.PageConfigs pageConfigs = (SuccessResponse.PageConfigs) obj;
        reverseProtoWriter.writeBytes(pageConfigs.unknownFields());
        Card.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, pageConfigs.getConfig_info());
    }
}
