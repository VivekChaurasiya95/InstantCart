package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Timer.Content(textInfoDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Timer.Content content = (Timer.Content) obj;
        if (content.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, content.getText());
        }
        if (!Intrinsics.e(content.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, content.getLogo());
        }
        protoWriter.writeBytes(content.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Timer.Content content = (Timer.Content) obj;
        int iE = content.unknownFields().e();
        if (content.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, content.getText());
        }
        return !Intrinsics.e(content.getLogo(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, content.getLogo()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Timer.Content content = (Timer.Content) obj;
        TextInfo text = content.getText();
        return Timer.Content.a(content, text != null ? TextInfo.ADAPTER.redact(text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Timer.Content content = (Timer.Content) obj;
        reverseProtoWriter.writeBytes(content.unknownFields());
        if (!Intrinsics.e(content.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, content.getLogo());
        }
        if (content.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, content.getText());
        }
    }
}
