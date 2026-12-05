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
public final class yl extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0024. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontName;
        FontName fontName2;
        String str;
        FontName fontNameDecode;
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        FontName fontName3 = font_name_invalid;
        FontName fontNameDecode2 = fontName3;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        FontName fontNameDecode3 = fontNameDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SpellCorrection(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, ctaDecode, analyticsDecode, strDecode7, fontName3, strDecode8, fontNameDecode3, strDecode9, fontNameDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName3;
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName3;
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName3;
                    break;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName3;
                    break;
                case 5:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName3;
                    break;
                case 6:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName3;
                    break;
                case 7:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName3;
                    break;
                case 8:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName3;
                    break;
                case 9:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName3;
                    break;
                case 10:
                    fontName = fontNameDecode3;
                    fontName2 = fontNameDecode2;
                    str = strDecode;
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        fontNameDecode = fontName3;
                    }
                    fontNameDecode3 = fontName;
                    strDecode = str;
                    fontNameDecode2 = fontName2;
                    break;
                case 11:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName3;
                    break;
                case 12:
                    fontName = fontNameDecode3;
                    fontName2 = fontNameDecode2;
                    str = strDecode;
                    try {
                        fontNameDecode3 = FontName.ADAPTER.decode(protoReader);
                        strDecode = str;
                        fontNameDecode2 = fontName2;
                        fontNameDecode = fontName3;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        fontNameDecode = fontName3;
                        fontNameDecode3 = fontName;
                        strDecode = str;
                        fontNameDecode2 = fontName2;
                    }
                    break;
                case 13:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName3;
                    break;
                case 14:
                    try {
                        fontNameDecode2 = FontName.ADAPTER.decode(protoReader);
                        fontNameDecode = fontName3;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        fontName = fontNameDecode3;
                        fontName2 = fontNameDecode2;
                        str = strDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        fontNameDecode = fontName3;
                        fontNameDecode3 = fontName;
                        strDecode = str;
                        fontNameDecode2 = fontName2;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    fontName = fontNameDecode3;
                    fontName2 = fontNameDecode2;
                    str = strDecode;
                    fontNameDecode = fontName3;
                    fontNameDecode3 = fontName;
                    strDecode = str;
                    fontNameDecode2 = fontName2;
                    break;
            }
            fontName3 = fontNameDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SpellCorrection spellCorrection = (SpellCorrection) obj;
        if (!Intrinsics.e(spellCorrection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, spellCorrection.getTitle());
        }
        if (!Intrinsics.e(spellCorrection.getTitle_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, spellCorrection.getTitle_pre_string());
        }
        if (!Intrinsics.e(spellCorrection.getTitle_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, spellCorrection.getTitle_post_string());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, spellCorrection.getSub_title());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, spellCorrection.getSub_title_pre_string());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, spellCorrection.getSub_title_post_string());
        }
        if (spellCorrection.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 7, spellCorrection.getCta());
        }
        if (spellCorrection.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, spellCorrection.getAnalytics());
        }
        if (!Intrinsics.e(spellCorrection.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, spellCorrection.getTitle_color());
        }
        FontName title_font = spellCorrection.getTitle_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(title_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 10, spellCorrection.getTitle_font());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, spellCorrection.getSub_title_color());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 12, spellCorrection.getSub_title_font());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_highlight_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, spellCorrection.getSub_title_highlight_color());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_highlight_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 14, spellCorrection.getSub_title_highlight_font());
        }
        protoWriter.writeBytes(spellCorrection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SpellCorrection spellCorrection = (SpellCorrection) obj;
        int iE = spellCorrection.unknownFields().e();
        if (!Intrinsics.e(spellCorrection.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, spellCorrection.getTitle());
        }
        if (!Intrinsics.e(spellCorrection.getTitle_pre_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, spellCorrection.getTitle_pre_string());
        }
        if (!Intrinsics.e(spellCorrection.getTitle_post_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, spellCorrection.getTitle_post_string());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, spellCorrection.getSub_title());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_pre_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, spellCorrection.getSub_title_pre_string());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_post_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, spellCorrection.getSub_title_post_string());
        }
        if (spellCorrection.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(7, spellCorrection.getCta());
        }
        if (spellCorrection.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(8, spellCorrection.getAnalytics());
        }
        if (!Intrinsics.e(spellCorrection.getTitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, spellCorrection.getTitle_color());
        }
        FontName title_font = spellCorrection.getTitle_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(title_font, font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(10, spellCorrection.getTitle_font());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, spellCorrection.getSub_title_color());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_font(), font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(12, spellCorrection.getSub_title_font());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_highlight_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, spellCorrection.getSub_title_highlight_color());
        }
        return !Intrinsics.e(spellCorrection.getSub_title_highlight_font(), font_name_invalid) ? FontName.ADAPTER.encodedSizeWithTag(14, spellCorrection.getSub_title_highlight_font()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SpellCorrection spellCorrection = (SpellCorrection) obj;
        Cta cta = spellCorrection.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = spellCorrection.getAnalytics();
        return SpellCorrection.a(spellCorrection, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SpellCorrection spellCorrection = (SpellCorrection) obj;
        reverseProtoWriter.writeBytes(spellCorrection.unknownFields());
        FontName sub_title_highlight_font = spellCorrection.getSub_title_highlight_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(sub_title_highlight_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 14, spellCorrection.getSub_title_highlight_font());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_highlight_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, spellCorrection.getSub_title_highlight_color());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 12, spellCorrection.getSub_title_font());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, spellCorrection.getSub_title_color());
        }
        if (!Intrinsics.e(spellCorrection.getTitle_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 10, spellCorrection.getTitle_font());
        }
        if (!Intrinsics.e(spellCorrection.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, spellCorrection.getTitle_color());
        }
        if (spellCorrection.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, spellCorrection.getAnalytics());
        }
        if (spellCorrection.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 7, spellCorrection.getCta());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, spellCorrection.getSub_title_post_string());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, spellCorrection.getSub_title_pre_string());
        }
        if (!Intrinsics.e(spellCorrection.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, spellCorrection.getSub_title());
        }
        if (!Intrinsics.e(spellCorrection.getTitle_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, spellCorrection.getTitle_post_string());
        }
        if (!Intrinsics.e(spellCorrection.getTitle_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, spellCorrection.getTitle_pre_string());
        }
        if (Intrinsics.e(spellCorrection.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, spellCorrection.getTitle());
    }
}
