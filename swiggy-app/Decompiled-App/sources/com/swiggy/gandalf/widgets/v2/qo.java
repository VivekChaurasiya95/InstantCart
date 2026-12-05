package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class qo extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StylizedText stylizedTextDecode = null;
        StylizedText stylizedTextDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextBlock(stylizedTextDecode, stylizedTextDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                stylizedTextDecode2 = StylizedText.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextBlock textBlock = (TextBlock) obj;
        if (textBlock.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 1, textBlock.getTitle());
        }
        if (textBlock.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 2, textBlock.getSubtitle());
        }
        protoWriter.writeBytes(textBlock.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextBlock textBlock = (TextBlock) obj;
        int iE = textBlock.unknownFields().e();
        if (textBlock.getTitle() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(1, textBlock.getTitle());
        }
        return textBlock.getSubtitle() != null ? StylizedText.ADAPTER.encodedSizeWithTag(2, textBlock.getSubtitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TextBlock textBlock = (TextBlock) obj;
        StylizedText title = textBlock.getTitle();
        StylizedText stylizedTextRedact = title != null ? StylizedText.ADAPTER.redact(title) : null;
        StylizedText subtitle = textBlock.getSubtitle();
        return new TextBlock(stylizedTextRedact, subtitle != null ? StylizedText.ADAPTER.redact(subtitle) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextBlock textBlock = (TextBlock) obj;
        reverseProtoWriter.writeBytes(textBlock.unknownFields());
        if (textBlock.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 2, textBlock.getSubtitle());
        }
        if (textBlock.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, textBlock.getTitle());
        }
    }
}
