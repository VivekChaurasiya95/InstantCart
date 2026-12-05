package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextStyle(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextStyle textStyle = (TextStyle) obj;
        if (!Intrinsics.e(textStyle.getVariant(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textStyle.getVariant());
        }
        if (!Intrinsics.e(textStyle.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, textStyle.getColor());
        }
        protoWriter.writeBytes(textStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextStyle textStyle = (TextStyle) obj;
        int iE = textStyle.unknownFields().e();
        if (!Intrinsics.e(textStyle.getVariant(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textStyle.getVariant());
        }
        return !Intrinsics.e(textStyle.getColor(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, textStyle.getColor()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TextStyle.a((TextStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextStyle textStyle = (TextStyle) obj;
        reverseProtoWriter.writeBytes(textStyle.unknownFields());
        if (!Intrinsics.e(textStyle.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, textStyle.getColor());
        }
        if (Intrinsics.e(textStyle.getVariant(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, textStyle.getVariant());
    }
}
