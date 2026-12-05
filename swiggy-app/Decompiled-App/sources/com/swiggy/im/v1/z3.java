package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        DocumentInfo documentInfoDecode = null;
        ItemInfo itemInfoDecode = null;
        PrintPreviewConfig printPreviewConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrintPreviewDocument(documentInfoDecode, itemInfoDecode, printPreviewConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                documentInfoDecode = DocumentInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                itemInfoDecode = ItemInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                printPreviewConfigDecode = PrintPreviewConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PrintPreviewDocument printPreviewDocument = (PrintPreviewDocument) obj;
        if (printPreviewDocument.getDocument_info() != null) {
            DocumentInfo.ADAPTER.encodeWithTag(protoWriter, 1, printPreviewDocument.getDocument_info());
        }
        if (printPreviewDocument.getItem_info() != null) {
            ItemInfo.ADAPTER.encodeWithTag(protoWriter, 2, printPreviewDocument.getItem_info());
        }
        if (printPreviewDocument.getPrint_preview_config() != null) {
            PrintPreviewConfig.ADAPTER.encodeWithTag(protoWriter, 3, printPreviewDocument.getPrint_preview_config());
        }
        protoWriter.writeBytes(printPreviewDocument.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrintPreviewDocument printPreviewDocument = (PrintPreviewDocument) obj;
        int iE = printPreviewDocument.unknownFields().e();
        if (printPreviewDocument.getDocument_info() != null) {
            iE += DocumentInfo.ADAPTER.encodedSizeWithTag(1, printPreviewDocument.getDocument_info());
        }
        if (printPreviewDocument.getItem_info() != null) {
            iE += ItemInfo.ADAPTER.encodedSizeWithTag(2, printPreviewDocument.getItem_info());
        }
        return printPreviewDocument.getPrint_preview_config() != null ? PrintPreviewConfig.ADAPTER.encodedSizeWithTag(3, printPreviewDocument.getPrint_preview_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PrintPreviewDocument printPreviewDocument = (PrintPreviewDocument) obj;
        DocumentInfo document_info = printPreviewDocument.getDocument_info();
        DocumentInfo documentInfoRedact = document_info != null ? DocumentInfo.ADAPTER.redact(document_info) : null;
        ItemInfo item_info = printPreviewDocument.getItem_info();
        ItemInfo itemInfoRedact = item_info != null ? ItemInfo.ADAPTER.redact(item_info) : null;
        PrintPreviewConfig print_preview_config = printPreviewDocument.getPrint_preview_config();
        return new PrintPreviewDocument(documentInfoRedact, itemInfoRedact, print_preview_config != null ? PrintPreviewConfig.ADAPTER.redact(print_preview_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrintPreviewDocument printPreviewDocument = (PrintPreviewDocument) obj;
        reverseProtoWriter.writeBytes(printPreviewDocument.unknownFields());
        if (printPreviewDocument.getPrint_preview_config() != null) {
            PrintPreviewConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, printPreviewDocument.getPrint_preview_config());
        }
        if (printPreviewDocument.getItem_info() != null) {
            ItemInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, printPreviewDocument.getItem_info());
        }
        if (printPreviewDocument.getDocument_info() != null) {
            DocumentInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, printPreviewDocument.getDocument_info());
        }
    }
}
