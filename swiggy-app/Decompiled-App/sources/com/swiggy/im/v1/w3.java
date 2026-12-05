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
public final class w3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrintPreviewCard(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(PrintPreviewDocument.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PrintPreviewCard printPreviewCard = (PrintPreviewCard) obj;
        PrintPreviewDocument.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, printPreviewCard.getDocuments());
        protoWriter.writeBytes(printPreviewCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrintPreviewCard printPreviewCard = (PrintPreviewCard) obj;
        return PrintPreviewDocument.ADAPTER.asRepeated().encodedSizeWithTag(1, printPreviewCard.getDocuments()) + printPreviewCard.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new PrintPreviewCard(Internal.m256redactElements(((PrintPreviewCard) obj).getDocuments(), PrintPreviewDocument.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrintPreviewCard printPreviewCard = (PrintPreviewCard) obj;
        reverseProtoWriter.writeBytes(printPreviewCard.unknownFields());
        PrintPreviewDocument.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, printPreviewCard.getDocuments());
    }
}
