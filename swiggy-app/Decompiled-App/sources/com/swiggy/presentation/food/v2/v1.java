package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CustomIcon(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CustomIcon customIcon = (CustomIcon) obj;
        if (!Intrinsics.e(customIcon.getBg_gradient_color_start(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, customIcon.getBg_gradient_color_start());
        }
        if (!Intrinsics.e(customIcon.getBg_gradient_color_end(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, customIcon.getBg_gradient_color_end());
        }
        if (!Intrinsics.e(customIcon.getIcon_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, customIcon.getIcon_image());
        }
        protoWriter.writeBytes(customIcon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CustomIcon customIcon = (CustomIcon) obj;
        int iE = customIcon.unknownFields().e();
        if (!Intrinsics.e(customIcon.getBg_gradient_color_start(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, customIcon.getBg_gradient_color_start());
        }
        if (!Intrinsics.e(customIcon.getBg_gradient_color_end(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, customIcon.getBg_gradient_color_end());
        }
        return !Intrinsics.e(customIcon.getIcon_image(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, customIcon.getIcon_image()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CustomIcon.a((CustomIcon) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CustomIcon customIcon = (CustomIcon) obj;
        reverseProtoWriter.writeBytes(customIcon.unknownFields());
        if (!Intrinsics.e(customIcon.getIcon_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, customIcon.getIcon_image());
        }
        if (!Intrinsics.e(customIcon.getBg_gradient_color_end(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, customIcon.getBg_gradient_color_end());
        }
        if (Intrinsics.e(customIcon.getBg_gradient_color_start(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, customIcon.getBg_gradient_color_start());
    }
}
