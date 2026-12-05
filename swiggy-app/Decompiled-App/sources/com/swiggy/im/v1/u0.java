package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Header(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode5 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Header header = (Header) obj;
        if (!Intrinsics.e(header.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, header.getIcon());
        }
        if (!Intrinsics.e(header.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, header.getText());
        }
        if (!Intrinsics.e(header.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, header.getSub_text());
        }
        if (!Intrinsics.e(header.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, header.getText_color());
        }
        if (!Intrinsics.e(header.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, header.getSub_text_color());
        }
        protoWriter.writeBytes(header.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Header header = (Header) obj;
        int iE = header.unknownFields().e();
        if (!Intrinsics.e(header.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, header.getIcon());
        }
        if (!Intrinsics.e(header.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, header.getText());
        }
        if (!Intrinsics.e(header.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, header.getSub_text());
        }
        if (!Intrinsics.e(header.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, header.getText_color());
        }
        return !Intrinsics.e(header.getSub_text_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, header.getSub_text_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Header.a((Header) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Header header = (Header) obj;
        reverseProtoWriter.writeBytes(header.unknownFields());
        if (!Intrinsics.e(header.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, header.getSub_text_color());
        }
        if (!Intrinsics.e(header.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, header.getText_color());
        }
        if (!Intrinsics.e(header.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, header.getSub_text());
        }
        if (!Intrinsics.e(header.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, header.getText());
        }
        if (Intrinsics.e(header.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, header.getIcon());
    }
}
