package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StyleInfo(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        StyleInfo styleInfo = (StyleInfo) obj;
        if (!Intrinsics.e(styleInfo.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, styleInfo.getTitle_color());
        }
        if (!Intrinsics.e(styleInfo.getSubtitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, styleInfo.getSubtitle_color());
        }
        protoWriter.writeBytes(styleInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StyleInfo styleInfo = (StyleInfo) obj;
        int iE = styleInfo.unknownFields().e();
        if (!Intrinsics.e(styleInfo.getTitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, styleInfo.getTitle_color());
        }
        return !Intrinsics.e(styleInfo.getSubtitle_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, styleInfo.getSubtitle_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return StyleInfo.a((StyleInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StyleInfo styleInfo = (StyleInfo) obj;
        reverseProtoWriter.writeBytes(styleInfo.unknownFields());
        if (!Intrinsics.e(styleInfo.getSubtitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, styleInfo.getSubtitle_color());
        }
        if (Intrinsics.e(styleInfo.getTitle_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, styleInfo.getTitle_color());
    }
}
