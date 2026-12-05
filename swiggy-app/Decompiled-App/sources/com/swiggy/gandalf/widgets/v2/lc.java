package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class lc extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0044. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Label.FontName fontName;
        Label.Alignment alignment;
        String str;
        Label.FontName fontNameDecode;
        Label.FontName.FONT_NAME_INVALID font_name_invalid = Label.FontName.FONT_NAME_INVALID.INSTANCE;
        Label.Alignment.ALIGNMENT_INVALID alignment_invalid = Label.Alignment.ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Label.FontName fontName2 = font_name_invalid;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        int iIntValue5 = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        Padding paddingDecode = null;
        Padding paddingDecode2 = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        Label.FontName fontNameDecode2 = fontName2;
        Label.Alignment alignmentDecode = alignment_invalid;
        String strDecode12 = strDecode11;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Label(strDecode12, strDecode, iIntValue, fontName2, alignmentDecode, iIntValue2, strDecode2, iIntValue3, iIntValue4, paddingDecode, paddingDecode2, strDecode3, strDecode4, ctaDecode, iIntValue5, analyticsDecode, strDecode5, strDecode6, fontNameDecode2, zBooleanValue, strDecode7, strDecode8, zBooleanValue2, strDecode9, strDecode10, zBooleanValue3, strDecode11, zBooleanValue4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 3:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    fontNameDecode = fontName2;
                    break;
                case 4:
                    fontName = fontNameDecode2;
                    alignment = alignmentDecode;
                    str = strDecode12;
                    try {
                        fontNameDecode = Label.FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        fontNameDecode = fontName2;
                    }
                    fontNameDecode2 = fontName;
                    alignmentDecode = alignment;
                    strDecode12 = str;
                    break;
                case 5:
                    fontName = fontNameDecode2;
                    alignment = alignmentDecode;
                    str = strDecode12;
                    try {
                        alignmentDecode = Label.Alignment.ADAPTER.decode(protoReader);
                        fontNameDecode2 = fontName;
                        strDecode12 = str;
                        fontNameDecode = fontName2;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        fontNameDecode = fontName2;
                        fontNameDecode2 = fontName;
                        alignmentDecode = alignment;
                        strDecode12 = str;
                    }
                    break;
                case 6:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    fontNameDecode = fontName2;
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 8:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    fontNameDecode = fontName2;
                    break;
                case 9:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    fontNameDecode = fontName2;
                    break;
                case 10:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 11:
                    paddingDecode2 = Padding.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 12:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 13:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 14:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 15:
                    iIntValue5 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    fontNameDecode = fontName2;
                    break;
                case 16:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 17:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 18:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    try {
                        fontNameDecode2 = Label.FontName.ADAPTER.decode(protoReader);
                        fontNameDecode = fontName2;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        fontName = fontNameDecode2;
                        alignment = alignmentDecode;
                        str = strDecode12;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        fontNameDecode = fontName2;
                        fontNameDecode2 = fontName;
                        alignmentDecode = alignment;
                        strDecode12 = str;
                    }
                    break;
                case 20:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fontNameDecode = fontName2;
                    break;
                case 21:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 22:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 23:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fontNameDecode = fontName2;
                    break;
                case 24:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 25:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 26:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fontNameDecode = fontName2;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 28:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fontNameDecode = fontName2;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    fontName = fontNameDecode2;
                    alignment = alignmentDecode;
                    str = strDecode12;
                    fontNameDecode = fontName2;
                    fontNameDecode2 = fontName;
                    alignmentDecode = alignment;
                    strDecode12 = str;
                    break;
            }
            fontName2 = fontNameDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Label label = (Label) obj;
        if (!Intrinsics.e(label.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, label.getText());
        }
        if (!Intrinsics.e(label.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, label.getText_color());
        }
        if (label.getFont_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(label.getFont_size()));
        }
        Label.FontName font_name = label.getFont_name();
        Label.FontName.FONT_NAME_INVALID font_name_invalid = Label.FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(font_name, font_name_invalid)) {
            Label.FontName.ADAPTER.encodeWithTag(protoWriter, 4, label.getFont_name());
        }
        if (!Intrinsics.e(label.getAlignment(), Label.Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Label.Alignment.ADAPTER.encodeWithTag(protoWriter, 5, label.getAlignment());
        }
        if (label.getLine_spacing() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(label.getLine_spacing()));
        }
        if (!Intrinsics.e(label.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, label.getBorder_color());
        }
        if (label.getBorder_radius() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(label.getBorder_radius()));
        }
        if (label.getBorder_width() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 9, Integer.valueOf(label.getBorder_width()));
        }
        if (label.getMargin() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 10, label.getMargin());
        }
        if (label.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 11, label.getPadding());
        }
        if (!Intrinsics.e(label.getContainer_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, label.getContainer_background_color());
        }
        if (!Intrinsics.e(label.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, label.getBackground_color());
        }
        if (label.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 14, label.getCta());
        }
        if (label.getMax_lines() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 15, Integer.valueOf(label.getMax_lines()));
        }
        if (label.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 16, label.getAnalytics());
        }
        if (!Intrinsics.e(label.getHighlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, label.getHighlight_pre_string());
        }
        if (!Intrinsics.e(label.getHighlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 18, label.getHighlight_post_string());
        }
        if (!Intrinsics.e(label.getHighlighted_font_name(), font_name_invalid)) {
            Label.FontName.ADAPTER.encodeWithTag(protoWriter, 19, label.getHighlighted_font_name());
        }
        if (label.getShow_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 20, Boolean.valueOf(label.getShow_divider()));
        }
        if (!Intrinsics.e(label.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 21, label.getWidget_id());
        }
        if (!Intrinsics.e(label.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 22, label.getIcon_url());
        }
        if (label.getHighlighted_text_underlined()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 23, Boolean.valueOf(label.getHighlighted_text_underlined()));
        }
        if (!Intrinsics.e(label.getHighlighted_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 24, label.getHighlighted_color());
        }
        if (!Intrinsics.e(label.getIcon_size(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 25, label.getIcon_size());
        }
        if (label.getShow_leading_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 26, Boolean.valueOf(label.getShow_leading_divider()));
        }
        if (!Intrinsics.e(label.getLeading_divider_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 27, label.getLeading_divider_color());
        }
        if (label.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 28, Boolean.valueOf(label.getShow_separator()));
        }
        protoWriter.writeBytes(label.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Label label = (Label) obj;
        int iE = label.unknownFields().e();
        if (!Intrinsics.e(label.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, label.getText());
        }
        if (!Intrinsics.e(label.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, label.getText_color());
        }
        if (label.getFont_size() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(label.getFont_size()));
        }
        Label.FontName font_name = label.getFont_name();
        Label.FontName.FONT_NAME_INVALID font_name_invalid = Label.FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(font_name, font_name_invalid)) {
            iE += Label.FontName.ADAPTER.encodedSizeWithTag(4, label.getFont_name());
        }
        if (!Intrinsics.e(label.getAlignment(), Label.Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            iE += Label.Alignment.ADAPTER.encodedSizeWithTag(5, label.getAlignment());
        }
        if (label.getLine_spacing() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(label.getLine_spacing()));
        }
        if (!Intrinsics.e(label.getBorder_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, label.getBorder_color());
        }
        if (label.getBorder_radius() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(label.getBorder_radius()));
        }
        if (label.getBorder_width() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(9, Integer.valueOf(label.getBorder_width()));
        }
        if (label.getMargin() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(10, label.getMargin());
        }
        if (label.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(11, label.getPadding());
        }
        if (!Intrinsics.e(label.getContainer_background_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, label.getContainer_background_color());
        }
        if (!Intrinsics.e(label.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, label.getBackground_color());
        }
        if (label.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(14, label.getCta());
        }
        if (label.getMax_lines() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(15, Integer.valueOf(label.getMax_lines()));
        }
        if (label.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(16, label.getAnalytics());
        }
        if (!Intrinsics.e(label.getHighlight_pre_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(17, label.getHighlight_pre_string());
        }
        if (!Intrinsics.e(label.getHighlight_post_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(18, label.getHighlight_post_string());
        }
        if (!Intrinsics.e(label.getHighlighted_font_name(), font_name_invalid)) {
            iE += Label.FontName.ADAPTER.encodedSizeWithTag(19, label.getHighlighted_font_name());
        }
        if (label.getShow_divider()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(20, Boolean.valueOf(label.getShow_divider()));
        }
        if (!Intrinsics.e(label.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(21, label.getWidget_id());
        }
        if (!Intrinsics.e(label.getIcon_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(22, label.getIcon_url());
        }
        if (label.getHighlighted_text_underlined()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(23, Boolean.valueOf(label.getHighlighted_text_underlined()));
        }
        if (!Intrinsics.e(label.getHighlighted_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(24, label.getHighlighted_color());
        }
        if (!Intrinsics.e(label.getIcon_size(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(25, label.getIcon_size());
        }
        if (label.getShow_leading_divider()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(26, Boolean.valueOf(label.getShow_leading_divider()));
        }
        if (!Intrinsics.e(label.getLeading_divider_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(27, label.getLeading_divider_color());
        }
        return label.getShow_separator() ? ProtoAdapter.BOOL.encodedSizeWithTag(28, Boolean.valueOf(label.getShow_separator())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Label label = (Label) obj;
        Padding margin = label.getMargin();
        Padding paddingRedact = margin != null ? Padding.ADAPTER.redact(margin) : null;
        Padding padding = label.getPadding();
        Padding paddingRedact2 = padding != null ? Padding.ADAPTER.redact(padding) : null;
        Cta cta = label.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = label.getAnalytics();
        return Label.a(label, paddingRedact, paddingRedact2, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Label label = (Label) obj;
        reverseProtoWriter.writeBytes(label.unknownFields());
        if (label.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 28, Boolean.valueOf(label.getShow_separator()));
        }
        if (!Intrinsics.e(label.getLeading_divider_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 27, label.getLeading_divider_color());
        }
        if (label.getShow_leading_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 26, Boolean.valueOf(label.getShow_leading_divider()));
        }
        if (!Intrinsics.e(label.getIcon_size(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 25, label.getIcon_size());
        }
        if (!Intrinsics.e(label.getHighlighted_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 24, label.getHighlighted_color());
        }
        if (label.getHighlighted_text_underlined()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 23, Boolean.valueOf(label.getHighlighted_text_underlined()));
        }
        if (!Intrinsics.e(label.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 22, label.getIcon_url());
        }
        if (!Intrinsics.e(label.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 21, label.getWidget_id());
        }
        if (label.getShow_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 20, Boolean.valueOf(label.getShow_divider()));
        }
        Label.FontName highlighted_font_name = label.getHighlighted_font_name();
        Label.FontName.FONT_NAME_INVALID font_name_invalid = Label.FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(highlighted_font_name, font_name_invalid)) {
            Label.FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 19, label.getHighlighted_font_name());
        }
        if (!Intrinsics.e(label.getHighlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, label.getHighlight_post_string());
        }
        if (!Intrinsics.e(label.getHighlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, label.getHighlight_pre_string());
        }
        if (label.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 16, label.getAnalytics());
        }
        if (label.getMax_lines() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 15, Integer.valueOf(label.getMax_lines()));
        }
        if (label.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 14, label.getCta());
        }
        if (!Intrinsics.e(label.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, label.getBackground_color());
        }
        if (!Intrinsics.e(label.getContainer_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, label.getContainer_background_color());
        }
        if (label.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 11, label.getPadding());
        }
        if (label.getMargin() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 10, label.getMargin());
        }
        if (label.getBorder_width() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 9, Integer.valueOf(label.getBorder_width()));
        }
        if (label.getBorder_radius() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(label.getBorder_radius()));
        }
        if (!Intrinsics.e(label.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, label.getBorder_color());
        }
        if (label.getLine_spacing() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(label.getLine_spacing()));
        }
        if (!Intrinsics.e(label.getAlignment(), Label.Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Label.Alignment.ADAPTER.encodeWithTag(reverseProtoWriter, 5, label.getAlignment());
        }
        if (!Intrinsics.e(label.getFont_name(), font_name_invalid)) {
            Label.FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 4, label.getFont_name());
        }
        if (label.getFont_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(label.getFont_size()));
        }
        if (!Intrinsics.e(label.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, label.getText_color());
        }
        if (Intrinsics.e(label.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, label.getText());
    }
}
