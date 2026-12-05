package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ThemeMessage(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ThemeMessage themeMessage = (ThemeMessage) obj;
        if (!Intrinsics.e(themeMessage.getMessage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, themeMessage.getMessage_id());
        }
        if (!Intrinsics.e(themeMessage.getBody_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, themeMessage.getBody_text());
        }
        protoWriter.writeBytes(themeMessage.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ThemeMessage themeMessage = (ThemeMessage) obj;
        int iE = themeMessage.unknownFields().e();
        if (!Intrinsics.e(themeMessage.getMessage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, themeMessage.getMessage_id());
        }
        return !Intrinsics.e(themeMessage.getBody_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, themeMessage.getBody_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ThemeMessage.a((ThemeMessage) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ThemeMessage themeMessage = (ThemeMessage) obj;
        reverseProtoWriter.writeBytes(themeMessage.unknownFields());
        if (!Intrinsics.e(themeMessage.getBody_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, themeMessage.getBody_text());
        }
        if (Intrinsics.e(themeMessage.getMessage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, themeMessage.getMessage_id());
    }
}
