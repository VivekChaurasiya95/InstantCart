package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ed extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LeftToRightLinearGradient(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        LeftToRightLinearGradient leftToRightLinearGradient = (LeftToRightLinearGradient) obj;
        if (!Intrinsics.e(leftToRightLinearGradient.getStart_color_hexcode(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, leftToRightLinearGradient.getStart_color_hexcode());
        }
        if (!Intrinsics.e(leftToRightLinearGradient.getEnd_color_hexcode(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, leftToRightLinearGradient.getEnd_color_hexcode());
        }
        if (!Intrinsics.e(leftToRightLinearGradient.getMid_color_hexcode(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, leftToRightLinearGradient.getMid_color_hexcode());
        }
        protoWriter.writeBytes(leftToRightLinearGradient.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LeftToRightLinearGradient leftToRightLinearGradient = (LeftToRightLinearGradient) obj;
        int iE = leftToRightLinearGradient.unknownFields().e();
        if (!Intrinsics.e(leftToRightLinearGradient.getStart_color_hexcode(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, leftToRightLinearGradient.getStart_color_hexcode());
        }
        if (!Intrinsics.e(leftToRightLinearGradient.getEnd_color_hexcode(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, leftToRightLinearGradient.getEnd_color_hexcode());
        }
        return !Intrinsics.e(leftToRightLinearGradient.getMid_color_hexcode(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, leftToRightLinearGradient.getMid_color_hexcode()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return LeftToRightLinearGradient.a((LeftToRightLinearGradient) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LeftToRightLinearGradient leftToRightLinearGradient = (LeftToRightLinearGradient) obj;
        reverseProtoWriter.writeBytes(leftToRightLinearGradient.unknownFields());
        if (!Intrinsics.e(leftToRightLinearGradient.getMid_color_hexcode(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, leftToRightLinearGradient.getMid_color_hexcode());
        }
        if (!Intrinsics.e(leftToRightLinearGradient.getEnd_color_hexcode(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, leftToRightLinearGradient.getEnd_color_hexcode());
        }
        if (Intrinsics.e(leftToRightLinearGradient.getStart_color_hexcode(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, leftToRightLinearGradient.getStart_color_hexcode());
    }
}
