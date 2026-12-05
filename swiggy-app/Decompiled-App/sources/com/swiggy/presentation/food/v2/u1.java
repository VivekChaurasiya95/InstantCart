package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CustomBackground(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        CustomBackground customBackground = (CustomBackground) obj;
        if (!Intrinsics.e(customBackground.getBg_gradient_color_start(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, customBackground.getBg_gradient_color_start());
        }
        if (!Intrinsics.e(customBackground.getBg_gradient_color_end(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, customBackground.getBg_gradient_color_end());
        }
        protoWriter.writeBytes(customBackground.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CustomBackground customBackground = (CustomBackground) obj;
        int iE = customBackground.unknownFields().e();
        if (!Intrinsics.e(customBackground.getBg_gradient_color_start(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, customBackground.getBg_gradient_color_start());
        }
        return !Intrinsics.e(customBackground.getBg_gradient_color_end(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, customBackground.getBg_gradient_color_end()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CustomBackground.a((CustomBackground) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CustomBackground customBackground = (CustomBackground) obj;
        reverseProtoWriter.writeBytes(customBackground.unknownFields());
        if (!Intrinsics.e(customBackground.getBg_gradient_color_end(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, customBackground.getBg_gradient_color_end());
        }
        if (Intrinsics.e(customBackground.getBg_gradient_color_start(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, customBackground.getBg_gradient_color_start());
    }
}
