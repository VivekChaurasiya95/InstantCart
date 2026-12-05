package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class zc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextMessage(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        TextMessage textMessage = (TextMessage) obj;
        if (!Intrinsics.e(textMessage.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textMessage.getText());
        }
        if (!Intrinsics.e(textMessage.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, textMessage.getText_colour());
        }
        protoWriter.writeBytes(textMessage.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextMessage textMessage = (TextMessage) obj;
        int iE = textMessage.unknownFields().e();
        if (!Intrinsics.e(textMessage.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textMessage.getText());
        }
        return !Intrinsics.e(textMessage.getText_colour(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, textMessage.getText_colour()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TextMessage.a((TextMessage) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextMessage textMessage = (TextMessage) obj;
        reverseProtoWriter.writeBytes(textMessage.unknownFields());
        if (!Intrinsics.e(textMessage.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, textMessage.getText_colour());
        }
        if (Intrinsics.e(textMessage.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, textMessage.getText());
    }
}
