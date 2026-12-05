package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class yo extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextWithLimiter textWithLimiterDecode = null;
        ContainerStyle containerStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextContainer(textInfoDecode, textWithLimiterDecode, containerStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                textWithLimiterDecode = TextWithLimiter.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextContainer textContainer = (TextContainer) obj;
        if (textContainer.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 3, textContainer.getContainer_style());
        }
        TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, textContainer.getText());
        TextWithLimiter.ADAPTER.encodeWithTag(protoWriter, 2, textContainer.getText_with_limiter());
        protoWriter.writeBytes(textContainer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextContainer textContainer = (TextContainer) obj;
        int iEncodedSizeWithTag = TextWithLimiter.ADAPTER.encodedSizeWithTag(2, textContainer.getText_with_limiter()) + TextInfo.ADAPTER.encodedSizeWithTag(1, textContainer.getText()) + textContainer.unknownFields().e();
        return textContainer.getContainer_style() != null ? ContainerStyle.ADAPTER.encodedSizeWithTag(3, textContainer.getContainer_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TextContainer textContainer = (TextContainer) obj;
        TextInfo text = textContainer.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        TextWithLimiter text_with_limiter = textContainer.getText_with_limiter();
        TextWithLimiter textWithLimiterRedact = text_with_limiter != null ? TextWithLimiter.ADAPTER.redact(text_with_limiter) : null;
        ContainerStyle container_style = textContainer.getContainer_style();
        return new TextContainer(textInfoRedact, textWithLimiterRedact, container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextContainer textContainer = (TextContainer) obj;
        reverseProtoWriter.writeBytes(textContainer.unknownFields());
        TextWithLimiter.ADAPTER.encodeWithTag(reverseProtoWriter, 2, textContainer.getText_with_limiter());
        TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, textContainer.getText());
        if (textContainer.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, textContainer.getContainer_style());
        }
    }
}
