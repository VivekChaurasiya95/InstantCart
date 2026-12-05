package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        GradientStyle gradientStyleDecode = null;
        Timer timerDecode = null;
        FontName fontNameDecode = font_name_invalid;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LogoCtx(strDecode3, strDecode, strDecode2, gradientStyleDecode, fontNameDecode, timerDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    gradientStyleDecode = GradientStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 6:
                    timerDecode = Timer.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LogoCtx logoCtx = (LogoCtx) obj;
        if (!Intrinsics.e(logoCtx.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, logoCtx.getText());
        }
        if (!Intrinsics.e(logoCtx.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, logoCtx.getLogo());
        }
        if (!Intrinsics.e(logoCtx.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, logoCtx.getText_color());
        }
        if (logoCtx.getGradient_style() != null) {
            GradientStyle.ADAPTER.encodeWithTag(protoWriter, 4, logoCtx.getGradient_style());
        }
        if (!Intrinsics.e(logoCtx.getText_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 5, logoCtx.getText_font());
        }
        if (logoCtx.getTimer() != null) {
            Timer.ADAPTER.encodeWithTag(protoWriter, 6, logoCtx.getTimer());
        }
        protoWriter.writeBytes(logoCtx.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LogoCtx logoCtx = (LogoCtx) obj;
        int iE = logoCtx.unknownFields().e();
        if (!Intrinsics.e(logoCtx.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, logoCtx.getText());
        }
        if (!Intrinsics.e(logoCtx.getLogo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, logoCtx.getLogo());
        }
        if (!Intrinsics.e(logoCtx.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, logoCtx.getText_color());
        }
        if (logoCtx.getGradient_style() != null) {
            iE += GradientStyle.ADAPTER.encodedSizeWithTag(4, logoCtx.getGradient_style());
        }
        if (!Intrinsics.e(logoCtx.getText_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(5, logoCtx.getText_font());
        }
        return logoCtx.getTimer() != null ? Timer.ADAPTER.encodedSizeWithTag(6, logoCtx.getTimer()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LogoCtx logoCtx = (LogoCtx) obj;
        GradientStyle gradient_style = logoCtx.getGradient_style();
        GradientStyle gradientStyleRedact = gradient_style != null ? GradientStyle.ADAPTER.redact(gradient_style) : null;
        Timer timer = logoCtx.getTimer();
        return LogoCtx.a(logoCtx, gradientStyleRedact, timer != null ? Timer.ADAPTER.redact(timer) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LogoCtx logoCtx = (LogoCtx) obj;
        reverseProtoWriter.writeBytes(logoCtx.unknownFields());
        if (logoCtx.getTimer() != null) {
            Timer.ADAPTER.encodeWithTag(reverseProtoWriter, 6, logoCtx.getTimer());
        }
        if (!Intrinsics.e(logoCtx.getText_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 5, logoCtx.getText_font());
        }
        if (logoCtx.getGradient_style() != null) {
            GradientStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, logoCtx.getGradient_style());
        }
        if (!Intrinsics.e(logoCtx.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, logoCtx.getText_color());
        }
        if (!Intrinsics.e(logoCtx.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, logoCtx.getLogo());
        }
        if (Intrinsics.e(logoCtx.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, logoCtx.getText());
    }
}
