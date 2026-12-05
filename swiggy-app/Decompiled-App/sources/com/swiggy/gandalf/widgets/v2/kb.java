package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class kb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        GradientStyle gradientStyleDecode = null;
        FontName fontNameDecode = font_name_invalid;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InfoStyle(strDecode4, strDecode, gradientStyleDecode, fontNameDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    gradientStyleDecode = GradientStyle.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InfoStyle infoStyle = (InfoStyle) obj;
        if (!Intrinsics.e(infoStyle.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, infoStyle.getText_colour());
        }
        if (!Intrinsics.e(infoStyle.getBg_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, infoStyle.getBg_colour());
        }
        if (infoStyle.getGradient_style() != null) {
            GradientStyle.ADAPTER.encodeWithTag(protoWriter, 3, infoStyle.getGradient_style());
        }
        if (!Intrinsics.e(infoStyle.getFont_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 4, infoStyle.getFont_name());
        }
        if (!Intrinsics.e(infoStyle.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, infoStyle.getIcon());
        }
        if (!Intrinsics.e(infoStyle.getBackground_shadow(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, infoStyle.getBackground_shadow());
        }
        protoWriter.writeBytes(infoStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InfoStyle infoStyle = (InfoStyle) obj;
        int iE = infoStyle.unknownFields().e();
        if (!Intrinsics.e(infoStyle.getText_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, infoStyle.getText_colour());
        }
        if (!Intrinsics.e(infoStyle.getBg_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, infoStyle.getBg_colour());
        }
        if (infoStyle.getGradient_style() != null) {
            iE += GradientStyle.ADAPTER.encodedSizeWithTag(3, infoStyle.getGradient_style());
        }
        if (!Intrinsics.e(infoStyle.getFont_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(4, infoStyle.getFont_name());
        }
        if (!Intrinsics.e(infoStyle.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, infoStyle.getIcon());
        }
        return !Intrinsics.e(infoStyle.getBackground_shadow(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, infoStyle.getBackground_shadow()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InfoStyle infoStyle = (InfoStyle) obj;
        GradientStyle gradient_style = infoStyle.getGradient_style();
        return InfoStyle.a(infoStyle, gradient_style != null ? GradientStyle.ADAPTER.redact(gradient_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InfoStyle infoStyle = (InfoStyle) obj;
        reverseProtoWriter.writeBytes(infoStyle.unknownFields());
        if (!Intrinsics.e(infoStyle.getBackground_shadow(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, infoStyle.getBackground_shadow());
        }
        if (!Intrinsics.e(infoStyle.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, infoStyle.getIcon());
        }
        if (!Intrinsics.e(infoStyle.getFont_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 4, infoStyle.getFont_name());
        }
        if (infoStyle.getGradient_style() != null) {
            GradientStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, infoStyle.getGradient_style());
        }
        if (!Intrinsics.e(infoStyle.getBg_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, infoStyle.getBg_colour());
        }
        if (Intrinsics.e(infoStyle.getText_colour(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, infoStyle.getText_colour());
    }
}
