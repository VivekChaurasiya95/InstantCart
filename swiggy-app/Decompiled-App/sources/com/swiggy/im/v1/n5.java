package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ThemeConfig(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ThemeConfig themeConfig = (ThemeConfig) obj;
        if (!Intrinsics.e(themeConfig.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, themeConfig.getBackground_color());
        }
        protoWriter.writeBytes(themeConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ThemeConfig themeConfig = (ThemeConfig) obj;
        int iE = themeConfig.unknownFields().e();
        return !Intrinsics.e(themeConfig.getBackground_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, themeConfig.getBackground_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ThemeConfig.a((ThemeConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ThemeConfig themeConfig = (ThemeConfig) obj;
        reverseProtoWriter.writeBytes(themeConfig.unknownFields());
        if (Intrinsics.e(themeConfig.getBackground_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, themeConfig.getBackground_color());
    }
}
