package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class bf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MessageBar(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MessageBar messageBar = (MessageBar) obj;
        if (!Intrinsics.e(messageBar.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, messageBar.getIcon());
        }
        if (!Intrinsics.e(messageBar.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, messageBar.getText());
        }
        if (!Intrinsics.e(messageBar.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, messageBar.getText_color());
        }
        if (!Intrinsics.e(messageBar.getBg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, messageBar.getBg_color());
        }
        protoWriter.writeBytes(messageBar.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MessageBar messageBar = (MessageBar) obj;
        int iE = messageBar.unknownFields().e();
        if (!Intrinsics.e(messageBar.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, messageBar.getIcon());
        }
        if (!Intrinsics.e(messageBar.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, messageBar.getText());
        }
        if (!Intrinsics.e(messageBar.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, messageBar.getText_color());
        }
        return !Intrinsics.e(messageBar.getBg_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, messageBar.getBg_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MessageBar.a((MessageBar) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MessageBar messageBar = (MessageBar) obj;
        reverseProtoWriter.writeBytes(messageBar.unknownFields());
        if (!Intrinsics.e(messageBar.getBg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, messageBar.getBg_color());
        }
        if (!Intrinsics.e(messageBar.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, messageBar.getText_color());
        }
        if (!Intrinsics.e(messageBar.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, messageBar.getText());
        }
        if (Intrinsics.e(messageBar.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, messageBar.getIcon());
    }
}
