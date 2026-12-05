package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ro extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        TextBoxV2.TextStyle textStyleDecode = null;
        TextBoxV2.TextStyle textStyleDecode2 = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextBoxV2(strDecode, textStyleDecode, strDecode2, textStyleDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                textStyleDecode = TextBoxV2.TextStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textStyleDecode2 = TextBoxV2.TextStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextBoxV2 textBoxV2 = (TextBoxV2) obj;
        if (!Intrinsics.e(textBoxV2.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textBoxV2.getText());
        }
        if (textBoxV2.getHeader_styling() != null) {
            TextBoxV2.TextStyle.ADAPTER.encodeWithTag(protoWriter, 2, textBoxV2.getHeader_styling());
        }
        if (!Intrinsics.e(textBoxV2.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, textBoxV2.getSubtext());
        }
        if (textBoxV2.getSubtext_styling() != null) {
            TextBoxV2.TextStyle.ADAPTER.encodeWithTag(protoWriter, 4, textBoxV2.getSubtext_styling());
        }
        protoWriter.writeBytes(textBoxV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextBoxV2 textBoxV2 = (TextBoxV2) obj;
        int iE = textBoxV2.unknownFields().e();
        if (!Intrinsics.e(textBoxV2.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textBoxV2.getText());
        }
        if (textBoxV2.getHeader_styling() != null) {
            iE += TextBoxV2.TextStyle.ADAPTER.encodedSizeWithTag(2, textBoxV2.getHeader_styling());
        }
        if (!Intrinsics.e(textBoxV2.getSubtext(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, textBoxV2.getSubtext());
        }
        return textBoxV2.getSubtext_styling() != null ? TextBoxV2.TextStyle.ADAPTER.encodedSizeWithTag(4, textBoxV2.getSubtext_styling()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TextBoxV2 textBoxV2 = (TextBoxV2) obj;
        TextBoxV2.TextStyle header_styling = textBoxV2.getHeader_styling();
        TextBoxV2.TextStyle textStyleRedact = header_styling != null ? TextBoxV2.TextStyle.ADAPTER.redact(header_styling) : null;
        TextBoxV2.TextStyle subtext_styling = textBoxV2.getSubtext_styling();
        return TextBoxV2.a(textBoxV2, textStyleRedact, subtext_styling != null ? TextBoxV2.TextStyle.ADAPTER.redact(subtext_styling) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextBoxV2 textBoxV2 = (TextBoxV2) obj;
        reverseProtoWriter.writeBytes(textBoxV2.unknownFields());
        if (textBoxV2.getSubtext_styling() != null) {
            TextBoxV2.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, textBoxV2.getSubtext_styling());
        }
        if (!Intrinsics.e(textBoxV2.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, textBoxV2.getSubtext());
        }
        if (textBoxV2.getHeader_styling() != null) {
            TextBoxV2.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, textBoxV2.getHeader_styling());
        }
        if (Intrinsics.e(textBoxV2.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, textBoxV2.getText());
    }
}
