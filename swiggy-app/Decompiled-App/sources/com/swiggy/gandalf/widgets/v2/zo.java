package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class zo extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        Icon iconDecode = null;
        TextInfo textInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextContentWidget$ContentBlock(textInfoDecode, iconDecode, textInfoDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                iconDecode = Icon.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextContentWidget$ContentBlock textContentWidget$ContentBlock = (TextContentWidget$ContentBlock) obj;
        if (textContentWidget$ContentBlock.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, textContentWidget$ContentBlock.getText());
        }
        if (textContentWidget$ContentBlock.getIcon() != null) {
            Icon.ADAPTER.encodeWithTag(protoWriter, 2, textContentWidget$ContentBlock.getIcon());
        }
        if (textContentWidget$ContentBlock.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, textContentWidget$ContentBlock.getSubtext());
        }
        protoWriter.writeBytes(textContentWidget$ContentBlock.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextContentWidget$ContentBlock textContentWidget$ContentBlock = (TextContentWidget$ContentBlock) obj;
        int iE = textContentWidget$ContentBlock.unknownFields().e();
        if (textContentWidget$ContentBlock.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, textContentWidget$ContentBlock.getText());
        }
        if (textContentWidget$ContentBlock.getIcon() != null) {
            iE += Icon.ADAPTER.encodedSizeWithTag(2, textContentWidget$ContentBlock.getIcon());
        }
        return textContentWidget$ContentBlock.getSubtext() != null ? TextInfo.ADAPTER.encodedSizeWithTag(3, textContentWidget$ContentBlock.getSubtext()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TextContentWidget$ContentBlock textContentWidget$ContentBlock = (TextContentWidget$ContentBlock) obj;
        TextInfo text = textContentWidget$ContentBlock.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        Icon icon = textContentWidget$ContentBlock.getIcon();
        Icon iconRedact = icon != null ? Icon.ADAPTER.redact(icon) : null;
        TextInfo subtext = textContentWidget$ContentBlock.getSubtext();
        return new TextContentWidget$ContentBlock(textInfoRedact, iconRedact, subtext != null ? TextInfo.ADAPTER.redact(subtext) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextContentWidget$ContentBlock textContentWidget$ContentBlock = (TextContentWidget$ContentBlock) obj;
        reverseProtoWriter.writeBytes(textContentWidget$ContentBlock.unknownFields());
        if (textContentWidget$ContentBlock.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, textContentWidget$ContentBlock.getSubtext());
        }
        if (textContentWidget$ContentBlock.getIcon() != null) {
            Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 2, textContentWidget$ContentBlock.getIcon());
        }
        if (textContentWidget$ContentBlock.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, textContentWidget$ContentBlock.getText());
        }
    }
}
