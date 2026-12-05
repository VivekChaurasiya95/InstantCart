package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ContentBlockV2 contentBlockV2Decode = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ExtendedContentBlock(contentBlockV2Decode, arrayList, ctaDecode, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                contentBlockV2Decode = ContentBlockV2.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(TextInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList2.add(ContentBlockV2.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ExtendedContentBlock extendedContentBlock = (ExtendedContentBlock) obj;
        if (extendedContentBlock.getContent_block() != null) {
            ContentBlockV2.ADAPTER.encodeWithTag(protoWriter, 1, extendedContentBlock.getContent_block());
        }
        TextInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, extendedContentBlock.getText_info_list());
        if (extendedContentBlock.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, extendedContentBlock.getCta());
        }
        ContentBlockV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, extendedContentBlock.getContent_block_list());
        protoWriter.writeBytes(extendedContentBlock.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ExtendedContentBlock extendedContentBlock = (ExtendedContentBlock) obj;
        int iE = extendedContentBlock.unknownFields().e();
        if (extendedContentBlock.getContent_block() != null) {
            iE += ContentBlockV2.ADAPTER.encodedSizeWithTag(1, extendedContentBlock.getContent_block());
        }
        int iEncodedSizeWithTag = TextInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, extendedContentBlock.getText_info_list()) + iE;
        if (extendedContentBlock.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(3, extendedContentBlock.getCta());
        }
        return ContentBlockV2.ADAPTER.asRepeated().encodedSizeWithTag(4, extendedContentBlock.getContent_block_list()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ExtendedContentBlock extendedContentBlock = (ExtendedContentBlock) obj;
        ContentBlockV2 content_block = extendedContentBlock.getContent_block();
        ContentBlockV2 contentBlockV2Redact = content_block != null ? ContentBlockV2.ADAPTER.redact(content_block) : null;
        List listM256redactElements = Internal.m256redactElements(extendedContentBlock.getText_info_list(), TextInfo.ADAPTER);
        Cta cta = extendedContentBlock.getCta();
        return new ExtendedContentBlock(contentBlockV2Redact, listM256redactElements, cta != null ? Cta.ADAPTER.redact(cta) : null, Internal.m256redactElements(extendedContentBlock.getContent_block_list(), ContentBlockV2.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ExtendedContentBlock extendedContentBlock = (ExtendedContentBlock) obj;
        reverseProtoWriter.writeBytes(extendedContentBlock.unknownFields());
        ProtoAdapter<ContentBlockV2> protoAdapter = ContentBlockV2.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 4, extendedContentBlock.getContent_block_list());
        if (extendedContentBlock.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, extendedContentBlock.getCta());
        }
        TextInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, extendedContentBlock.getText_info_list());
        if (extendedContentBlock.getContent_block() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 1, extendedContentBlock.getContent_block());
        }
    }
}
