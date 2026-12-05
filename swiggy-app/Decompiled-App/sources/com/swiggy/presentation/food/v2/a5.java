package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        HeaderStyling headerStylingDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HeaderAction(textInfoDecode, headerStylingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                headerStylingDecode = HeaderStyling.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HeaderAction headerAction = (HeaderAction) obj;
        if (headerAction.getTitle_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, headerAction.getTitle_info());
        }
        if (headerAction.getHeader_styling() != null) {
            HeaderStyling.ADAPTER.encodeWithTag(protoWriter, 2, headerAction.getHeader_styling());
        }
        protoWriter.writeBytes(headerAction.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HeaderAction headerAction = (HeaderAction) obj;
        int iE = headerAction.unknownFields().e();
        if (headerAction.getTitle_info() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, headerAction.getTitle_info());
        }
        return headerAction.getHeader_styling() != null ? HeaderStyling.ADAPTER.encodedSizeWithTag(2, headerAction.getHeader_styling()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        HeaderAction headerAction = (HeaderAction) obj;
        TextInfo title_info = headerAction.getTitle_info();
        TextInfo textInfoRedact = title_info != null ? TextInfo.ADAPTER.redact(title_info) : null;
        HeaderStyling header_styling = headerAction.getHeader_styling();
        return new HeaderAction(textInfoRedact, header_styling != null ? HeaderStyling.ADAPTER.redact(header_styling) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HeaderAction headerAction = (HeaderAction) obj;
        reverseProtoWriter.writeBytes(headerAction.unknownFields());
        if (headerAction.getHeader_styling() != null) {
            HeaderStyling.ADAPTER.encodeWithTag(reverseProtoWriter, 2, headerAction.getHeader_styling());
        }
        if (headerAction.getTitle_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, headerAction.getTitle_info());
        }
    }
}
