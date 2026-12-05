package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.Label;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Label.FontName.FONT_NAME_INVALID font_name_invalid = Label.FontName.FONT_NAME_INVALID.INSTANCE;
        FontName.FONT_NAME_INVALID font_name_invalid2 = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        FontName fontNameDecode = font_name_invalid2;
        FontName fontNameDecode2 = fontNameDecode;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        Label.FontName fontNameDecode3 = font_name_invalid;
        Label.FontName fontNameDecode4 = fontNameDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ToolBar.Sla(strDecode, strDecode2, strDecode3, strDecode4, fontNameDecode3, fontNameDecode4, fontNameDecode, fontNameDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    try {
                        fontNameDecode3 = Label.FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 6:
                    try {
                        fontNameDecode4 = Label.FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                    break;
                case 7:
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                    }
                    break;
                case 8:
                    try {
                        fontNameDecode2 = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e5) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e5.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ToolBar.Sla sla = (ToolBar.Sla) obj;
        if (!Intrinsics.e(sla.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, sla.getValue_());
        }
        if (!Intrinsics.e(sla.getUnit(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, sla.getUnit());
        }
        if (!Intrinsics.e(sla.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, sla.getBackground_color());
        }
        if (!Intrinsics.e(sla.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, sla.getText_color());
        }
        Label.FontName value_font_style = sla.getValue_font_style();
        Label.FontName.FONT_NAME_INVALID font_name_invalid = Label.FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(value_font_style, font_name_invalid)) {
            Label.FontName.ADAPTER.encodeWithTag(protoWriter, 5, sla.getValue_font_style());
        }
        if (!Intrinsics.e(sla.getUnit_font_style(), font_name_invalid)) {
            Label.FontName.ADAPTER.encodeWithTag(protoWriter, 6, sla.getUnit_font_style());
        }
        FontName value_font_name = sla.getValue_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid2 = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(value_font_name, font_name_invalid2)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 7, sla.getValue_font_name());
        }
        if (!Intrinsics.e(sla.getUnit_font_name(), font_name_invalid2)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 8, sla.getUnit_font_name());
        }
        protoWriter.writeBytes(sla.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ToolBar.Sla sla = (ToolBar.Sla) obj;
        int iE = sla.unknownFields().e();
        if (!Intrinsics.e(sla.getValue_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, sla.getValue_());
        }
        if (!Intrinsics.e(sla.getUnit(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, sla.getUnit());
        }
        if (!Intrinsics.e(sla.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, sla.getBackground_color());
        }
        if (!Intrinsics.e(sla.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, sla.getText_color());
        }
        Label.FontName value_font_style = sla.getValue_font_style();
        Label.FontName.FONT_NAME_INVALID font_name_invalid = Label.FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(value_font_style, font_name_invalid)) {
            iE += Label.FontName.ADAPTER.encodedSizeWithTag(5, sla.getValue_font_style());
        }
        if (!Intrinsics.e(sla.getUnit_font_style(), font_name_invalid)) {
            iE += Label.FontName.ADAPTER.encodedSizeWithTag(6, sla.getUnit_font_style());
        }
        FontName value_font_name = sla.getValue_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid2 = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(value_font_name, font_name_invalid2)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(7, sla.getValue_font_name());
        }
        return !Intrinsics.e(sla.getUnit_font_name(), font_name_invalid2) ? FontName.ADAPTER.encodedSizeWithTag(8, sla.getUnit_font_name()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ToolBar.Sla.a((ToolBar.Sla) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ToolBar.Sla sla = (ToolBar.Sla) obj;
        reverseProtoWriter.writeBytes(sla.unknownFields());
        FontName unit_font_name = sla.getUnit_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(unit_font_name, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 8, sla.getUnit_font_name());
        }
        if (!Intrinsics.e(sla.getValue_font_name(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 7, sla.getValue_font_name());
        }
        Label.FontName unit_font_style = sla.getUnit_font_style();
        Label.FontName.FONT_NAME_INVALID font_name_invalid2 = Label.FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(unit_font_style, font_name_invalid2)) {
            Label.FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 6, sla.getUnit_font_style());
        }
        if (!Intrinsics.e(sla.getValue_font_style(), font_name_invalid2)) {
            Label.FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 5, sla.getValue_font_style());
        }
        if (!Intrinsics.e(sla.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, sla.getText_color());
        }
        if (!Intrinsics.e(sla.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, sla.getBackground_color());
        }
        if (!Intrinsics.e(sla.getUnit(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, sla.getUnit());
        }
        if (Intrinsics.e(sla.getValue_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, sla.getValue_());
    }
}
