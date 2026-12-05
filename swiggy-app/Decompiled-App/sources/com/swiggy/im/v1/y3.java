package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        InlineConfig inlineConfigDecode = null;
        SelectionGroup selectionGroupDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrintPreviewConfigItem(inlineConfigDecode, selectionGroupDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                inlineConfigDecode = InlineConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                selectionGroupDecode = SelectionGroup.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PrintPreviewConfigItem printPreviewConfigItem = (PrintPreviewConfigItem) obj;
        InlineConfig.ADAPTER.encodeWithTag(protoWriter, 1, printPreviewConfigItem.getInline_config());
        SelectionGroup.ADAPTER.encodeWithTag(protoWriter, 2, printPreviewConfigItem.getSelection_group());
        protoWriter.writeBytes(printPreviewConfigItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrintPreviewConfigItem printPreviewConfigItem = (PrintPreviewConfigItem) obj;
        return SelectionGroup.ADAPTER.encodedSizeWithTag(2, printPreviewConfigItem.getSelection_group()) + InlineConfig.ADAPTER.encodedSizeWithTag(1, printPreviewConfigItem.getInline_config()) + printPreviewConfigItem.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PrintPreviewConfigItem printPreviewConfigItem = (PrintPreviewConfigItem) obj;
        InlineConfig inline_config = printPreviewConfigItem.getInline_config();
        InlineConfig inlineConfigRedact = inline_config != null ? InlineConfig.ADAPTER.redact(inline_config) : null;
        SelectionGroup selection_group = printPreviewConfigItem.getSelection_group();
        return new PrintPreviewConfigItem(inlineConfigRedact, selection_group != null ? SelectionGroup.ADAPTER.redact(selection_group) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrintPreviewConfigItem printPreviewConfigItem = (PrintPreviewConfigItem) obj;
        reverseProtoWriter.writeBytes(printPreviewConfigItem.unknownFields());
        SelectionGroup.ADAPTER.encodeWithTag(reverseProtoWriter, 2, printPreviewConfigItem.getSelection_group());
        InlineConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 1, printPreviewConfigItem.getInline_config());
    }
}
