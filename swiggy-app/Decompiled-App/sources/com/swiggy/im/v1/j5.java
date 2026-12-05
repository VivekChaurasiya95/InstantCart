package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.FontName;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        FontName fontNameDecode = font_name_invalid;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        FontName fontNameDecode2 = fontNameDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TabStyle(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, strDecode7, strDecode8, fontNameDecode2, fontNameDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    fontNameDecode2 = fontNameDecode2;
                    fontNameDecode = fontNameDecode;
                    try {
                        fontNameDecode2 = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        fontNameDecode2 = fontNameDecode2;
                        strDecode = strDecode;
                    }
                    fontNameDecode = fontNameDecode;
                    break;
                case 10:
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        fontNameDecode2 = fontNameDecode2;
                        strDecode = strDecode;
                        fontNameDecode = fontNameDecode;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    fontNameDecode2 = fontNameDecode2;
                    strDecode = strDecode;
                    fontNameDecode = fontNameDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TabStyle tabStyle = (TabStyle) obj;
        if (!Intrinsics.e(tabStyle.getSelected_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tabStyle.getSelected_image());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tabStyle.getUnselected_image());
        }
        if (!Intrinsics.e(tabStyle.getSelected_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tabStyle.getSelected_bg_color());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, tabStyle.getUnselected_bg_color());
        }
        if (!Intrinsics.e(tabStyle.getSelected_title_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, tabStyle.getSelected_title_color());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_title_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, tabStyle.getUnselected_title_color());
        }
        if (!Intrinsics.e(tabStyle.getSelected_border_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, tabStyle.getSelected_border_color());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_border_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, tabStyle.getUnselected_border_color());
        }
        FontName selected_title_font = tabStyle.getSelected_title_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(selected_title_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 9, tabStyle.getSelected_title_font());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 10, tabStyle.getUnselected_title_font());
        }
        protoWriter.writeBytes(tabStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TabStyle tabStyle = (TabStyle) obj;
        int iE = tabStyle.unknownFields().e();
        if (!Intrinsics.e(tabStyle.getSelected_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tabStyle.getSelected_image());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tabStyle.getUnselected_image());
        }
        if (!Intrinsics.e(tabStyle.getSelected_bg_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tabStyle.getSelected_bg_color());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_bg_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, tabStyle.getUnselected_bg_color());
        }
        if (!Intrinsics.e(tabStyle.getSelected_title_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, tabStyle.getSelected_title_color());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_title_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, tabStyle.getUnselected_title_color());
        }
        if (!Intrinsics.e(tabStyle.getSelected_border_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, tabStyle.getSelected_border_color());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_border_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, tabStyle.getUnselected_border_color());
        }
        FontName selected_title_font = tabStyle.getSelected_title_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(selected_title_font, font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(9, tabStyle.getSelected_title_font());
        }
        return !Intrinsics.e(tabStyle.getUnselected_title_font(), font_name_invalid) ? FontName.ADAPTER.encodedSizeWithTag(10, tabStyle.getUnselected_title_font()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TabStyle.a((TabStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TabStyle tabStyle = (TabStyle) obj;
        reverseProtoWriter.writeBytes(tabStyle.unknownFields());
        FontName unselected_title_font = tabStyle.getUnselected_title_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(unselected_title_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 10, tabStyle.getUnselected_title_font());
        }
        if (!Intrinsics.e(tabStyle.getSelected_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 9, tabStyle.getSelected_title_font());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_border_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, tabStyle.getUnselected_border_color());
        }
        if (!Intrinsics.e(tabStyle.getSelected_border_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, tabStyle.getSelected_border_color());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_title_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, tabStyle.getUnselected_title_color());
        }
        if (!Intrinsics.e(tabStyle.getSelected_title_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, tabStyle.getSelected_title_color());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, tabStyle.getUnselected_bg_color());
        }
        if (!Intrinsics.e(tabStyle.getSelected_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tabStyle.getSelected_bg_color());
        }
        if (!Intrinsics.e(tabStyle.getUnselected_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tabStyle.getUnselected_image());
        }
        if (Intrinsics.e(tabStyle.getSelected_image(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tabStyle.getSelected_image());
    }
}
