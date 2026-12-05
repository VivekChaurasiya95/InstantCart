package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class hp extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextLimiter textLimiterDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextWithLimiter(textInfoDecode, textLimiterDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textLimiterDecode = TextLimiter.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextWithLimiter textWithLimiter = (TextWithLimiter) obj;
        if (textWithLimiter.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, textWithLimiter.getText());
        }
        if (textWithLimiter.getLimiter() != null) {
            TextLimiter.ADAPTER.encodeWithTag(protoWriter, 2, textWithLimiter.getLimiter());
        }
        protoWriter.writeBytes(textWithLimiter.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextWithLimiter textWithLimiter = (TextWithLimiter) obj;
        int iE = textWithLimiter.unknownFields().e();
        if (textWithLimiter.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, textWithLimiter.getText());
        }
        return textWithLimiter.getLimiter() != null ? TextLimiter.ADAPTER.encodedSizeWithTag(2, textWithLimiter.getLimiter()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TextWithLimiter textWithLimiter = (TextWithLimiter) obj;
        TextInfo text = textWithLimiter.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        TextLimiter limiter = textWithLimiter.getLimiter();
        return new TextWithLimiter(textInfoRedact, limiter != null ? TextLimiter.ADAPTER.redact(limiter) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextWithLimiter textWithLimiter = (TextWithLimiter) obj;
        reverseProtoWriter.writeBytes(textWithLimiter.unknownFields());
        if (textWithLimiter.getLimiter() != null) {
            TextLimiter.ADAPTER.encodeWithTag(reverseProtoWriter, 2, textWithLimiter.getLimiter());
        }
        if (textWithLimiter.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, textWithLimiter.getText());
        }
    }
}
