package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrintPreviewConfig(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(PrintPreviewConfigItem.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PrintPreviewConfig printPreviewConfig = (PrintPreviewConfig) obj;
        PrintPreviewConfigItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, printPreviewConfig.getConfigs());
        protoWriter.writeBytes(printPreviewConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrintPreviewConfig printPreviewConfig = (PrintPreviewConfig) obj;
        return PrintPreviewConfigItem.ADAPTER.asRepeated().encodedSizeWithTag(1, printPreviewConfig.getConfigs()) + printPreviewConfig.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new PrintPreviewConfig(Internal.m256redactElements(((PrintPreviewConfig) obj).getConfigs(), PrintPreviewConfigItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrintPreviewConfig printPreviewConfig = (PrintPreviewConfig) obj;
        reverseProtoWriter.writeBytes(printPreviewConfig.unknownFields());
        PrintPreviewConfigItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, printPreviewConfig.getConfigs());
    }
}
