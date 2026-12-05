package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextContainer;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ContentBlock contentBlockDecode = null;
        TextContainer textContainerDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Content(contentBlockDecode, textContainerDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                contentBlockDecode = ContentBlock.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textContainerDecode = TextContainer.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Content content = (Content) obj;
        ContentBlock.ADAPTER.encodeWithTag(protoWriter, 1, content.getContent_block());
        TextContainer.ADAPTER.encodeWithTag(protoWriter, 2, content.getText_container());
        protoWriter.writeBytes(content.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Content content = (Content) obj;
        return TextContainer.ADAPTER.encodedSizeWithTag(2, content.getText_container()) + ContentBlock.ADAPTER.encodedSizeWithTag(1, content.getContent_block()) + content.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Content content = (Content) obj;
        ContentBlock content_block = content.getContent_block();
        ContentBlock contentBlockRedact = content_block != null ? ContentBlock.ADAPTER.redact(content_block) : null;
        TextContainer text_container = content.getText_container();
        return new Content(contentBlockRedact, text_container != null ? TextContainer.ADAPTER.redact(text_container) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Content content = (Content) obj;
        reverseProtoWriter.writeBytes(content.unknownFields());
        TextContainer.ADAPTER.encodeWithTag(reverseProtoWriter, 2, content.getText_container());
        ContentBlock.ADAPTER.encodeWithTag(reverseProtoWriter, 1, content.getContent_block());
    }
}
