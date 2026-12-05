package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        TextInfo textInfoDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LineItem(textInfoDecode, textInfoDecode2, textInfoDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textInfoDecode3 = TextInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LineItem lineItem = (LineItem) obj;
        if (lineItem.getLeading_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, lineItem.getLeading_text());
        }
        if (lineItem.getTrailing_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, lineItem.getTrailing_text());
        }
        if (lineItem.getIntermediate_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, lineItem.getIntermediate_text());
        }
        protoWriter.writeBytes(lineItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LineItem lineItem = (LineItem) obj;
        int iE = lineItem.unknownFields().e();
        if (lineItem.getLeading_text() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, lineItem.getLeading_text());
        }
        if (lineItem.getTrailing_text() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, lineItem.getTrailing_text());
        }
        return lineItem.getIntermediate_text() != null ? TextInfo.ADAPTER.encodedSizeWithTag(3, lineItem.getIntermediate_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LineItem lineItem = (LineItem) obj;
        TextInfo leading_text = lineItem.getLeading_text();
        TextInfo textInfoRedact = leading_text != null ? TextInfo.ADAPTER.redact(leading_text) : null;
        TextInfo trailing_text = lineItem.getTrailing_text();
        TextInfo textInfoRedact2 = trailing_text != null ? TextInfo.ADAPTER.redact(trailing_text) : null;
        TextInfo intermediate_text = lineItem.getIntermediate_text();
        return new LineItem(textInfoRedact, textInfoRedact2, intermediate_text != null ? TextInfo.ADAPTER.redact(intermediate_text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LineItem lineItem = (LineItem) obj;
        reverseProtoWriter.writeBytes(lineItem.unknownFields());
        if (lineItem.getIntermediate_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, lineItem.getIntermediate_text());
        }
        if (lineItem.getTrailing_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, lineItem.getTrailing_text());
        }
        if (lineItem.getLeading_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, lineItem.getLeading_text());
        }
    }
}
