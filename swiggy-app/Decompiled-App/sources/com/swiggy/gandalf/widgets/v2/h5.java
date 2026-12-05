package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class h5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Cta.CtaMeta.CtaPresentation ctaPresentation;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        Cta.CtaMeta.CtaPresentation.CTA_PRESENTATION_INVALID cta_presentation_invalid = Cta.CtaMeta.CtaPresentation.CTA_PRESENTATION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        boolean zBooleanValue5 = false;
        long jLongValue = 0;
        Padding paddingDecode = null;
        LinearGradient linearGradientDecode = null;
        CornerRadius cornerRadiusDecode = null;
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        BorderStyle borderStyleDecode = null;
        StrokeStyle strokeStyleDecode = null;
        CtaIconStyle ctaIconStyleDecode = null;
        float fFloatValue = 0.0f;
        Cta.CtaMeta.CtaPresentation ctaPresentationDecode = cta_presentation_invalid;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        while (true) {
            FontName fontName = fontNameDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Cta.CtaMeta(strDecode7, strDecode8, strDecode9, zBooleanValue, zBooleanValue2, strDecode10, strDecode11, jLongValue, strDecode, paddingDecode, fFloatValue, strDecode2, strDecode3, strDecode4, zBooleanValue3, strDecode5, arrayList, zBooleanValue4, strDecode6, linearGradientDecode, cornerRadiusDecode, fontName, dimensionDecode, dimensionDecode2, borderStyleDecode, strokeStyleDecode, ctaIconStyleDecode, arrayList2, ctaPresentationDecode, zBooleanValue5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 2:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fontNameDecode = fontName;
                    break;
                case 4:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 5:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fontNameDecode = fontName;
                    break;
                case 6:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 7:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 8:
                    fontNameDecode = fontName;
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    ctaPresentationDecode = ctaPresentationDecode;
                    strDecode7 = strDecode7;
                    break;
                case 9:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 10:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 11:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    fontNameDecode = fontName;
                    break;
                case 12:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 13:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 14:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 15:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fontNameDecode = fontName;
                    break;
                case 16:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 17:
                    ctaPresentation = ctaPresentationDecode;
                    str = strDecode7;
                    str2 = strDecode8;
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    fontNameDecode = fontName;
                    ctaPresentationDecode = ctaPresentation;
                    strDecode7 = str;
                    strDecode8 = str2;
                    break;
                case 18:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fontNameDecode = fontName;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 20:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 21:
                    cornerRadiusDecode = CornerRadius.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 22:
                    ctaPresentation = ctaPresentationDecode;
                    str = strDecode7;
                    str2 = strDecode8;
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        fontNameDecode = fontName;
                    }
                    ctaPresentationDecode = ctaPresentation;
                    strDecode7 = str;
                    strDecode8 = str2;
                    break;
                case 23:
                    dimensionDecode = Dimension.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 24:
                    dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 25:
                    borderStyleDecode = BorderStyle.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 26:
                    strokeStyleDecode = StrokeStyle.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    ctaIconStyleDecode = CtaIconStyle.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 28:
                    ctaPresentation = ctaPresentationDecode;
                    str = strDecode7;
                    str2 = strDecode8;
                    arrayList2.add(ProtoAdapter.STRING.decode(protoReader));
                    fontNameDecode = fontName;
                    ctaPresentationDecode = ctaPresentation;
                    strDecode7 = str;
                    strDecode8 = str2;
                    break;
                case 29:
                    try {
                        ctaPresentationDecode = Cta.CtaMeta.CtaPresentation.ADAPTER.decode(protoReader);
                        fontNameDecode = fontName;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        ctaPresentation = ctaPresentationDecode;
                        str = strDecode7;
                        str2 = strDecode8;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        fontNameDecode = fontName;
                        ctaPresentationDecode = ctaPresentation;
                        strDecode7 = str;
                        strDecode8 = str2;
                    }
                    break;
                case 30:
                    zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fontNameDecode = fontName;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    ctaPresentation = ctaPresentationDecode;
                    str = strDecode7;
                    str2 = strDecode8;
                    fontNameDecode = fontName;
                    ctaPresentationDecode = ctaPresentation;
                    strDecode7 = str;
                    strDecode8 = str2;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Cta.CtaMeta ctaMeta = (Cta.CtaMeta) obj;
        if (!Intrinsics.e(ctaMeta.getCta_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, ctaMeta.getCta_bg_color());
        }
        if (!Intrinsics.e(ctaMeta.getCta_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, ctaMeta.getCta_text_color());
        }
        if (!Intrinsics.e(ctaMeta.getCta_sub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, ctaMeta.getCta_sub_text_color());
        }
        if (ctaMeta.getIs_floating()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(ctaMeta.getIs_floating()));
        }
        if (ctaMeta.getUnderlined()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(ctaMeta.getUnderlined()));
        }
        if (!Intrinsics.e(ctaMeta.getCta_bg_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, ctaMeta.getCta_bg_image());
        }
        if (!Intrinsics.e(ctaMeta.getCta_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, ctaMeta.getCta_image());
        }
        if (ctaMeta.getLoader_timer() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 8, Long.valueOf(ctaMeta.getLoader_timer()));
        }
        if (!Intrinsics.e(ctaMeta.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, ctaMeta.getLottie_url());
        }
        if (ctaMeta.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 10, ctaMeta.getPadding());
        }
        if (!Float.valueOf(ctaMeta.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 11, Float.valueOf(ctaMeta.getAspect_ratio()));
        }
        if (!Intrinsics.e(ctaMeta.getShare_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, ctaMeta.getShare_text());
        }
        if (!Intrinsics.e(ctaMeta.getShare_asset_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, ctaMeta.getShare_asset_url());
        }
        if (!Intrinsics.e(ctaMeta.getShare_asset_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, ctaMeta.getShare_asset_type());
        }
        if (ctaMeta.getClose_current_screen()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, Boolean.valueOf(ctaMeta.getClose_current_screen()));
        }
        if (!Intrinsics.e(ctaMeta.getShare_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, ctaMeta.getShare_image());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 17, ctaMeta.getLeading_creative_ids());
        if (ctaMeta.getFull_width()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 18, Boolean.valueOf(ctaMeta.getFull_width()));
        }
        if (!Intrinsics.e(ctaMeta.getBorder_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 19, ctaMeta.getBorder_color());
        }
        if (ctaMeta.getLinear_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 20, ctaMeta.getLinear_gradient());
        }
        if (ctaMeta.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(protoWriter, 21, ctaMeta.getCorner_radius());
        }
        if (!Intrinsics.e(ctaMeta.getCta_text_font_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 22, ctaMeta.getCta_text_font_name());
        }
        if (ctaMeta.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 23, ctaMeta.getHeight());
        }
        if (ctaMeta.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 24, ctaMeta.getWidth());
        }
        if (ctaMeta.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 25, ctaMeta.getBorder_style());
        }
        if (ctaMeta.getStroke_style() != null) {
            StrokeStyle.ADAPTER.encodeWithTag(protoWriter, 26, ctaMeta.getStroke_style());
        }
        if (ctaMeta.getIcon_style() != null) {
            CtaIconStyle.ADAPTER.encodeWithTag(protoWriter, 27, ctaMeta.getIcon_style());
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 28, ctaMeta.getRequest_context());
        if (!Intrinsics.e(ctaMeta.getCta_presentation(), Cta.CtaMeta.CtaPresentation.CTA_PRESENTATION_INVALID.INSTANCE)) {
            Cta.CtaMeta.CtaPresentation.ADAPTER.encodeWithTag(protoWriter, 29, ctaMeta.getCta_presentation());
        }
        if (ctaMeta.getShow_line_below_cta()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 30, Boolean.valueOf(ctaMeta.getShow_line_below_cta()));
        }
        protoWriter.writeBytes(ctaMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Cta.CtaMeta ctaMeta = (Cta.CtaMeta) obj;
        int iE = ctaMeta.unknownFields().e();
        if (!Intrinsics.e(ctaMeta.getCta_bg_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, ctaMeta.getCta_bg_color());
        }
        if (!Intrinsics.e(ctaMeta.getCta_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, ctaMeta.getCta_text_color());
        }
        if (!Intrinsics.e(ctaMeta.getCta_sub_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, ctaMeta.getCta_sub_text_color());
        }
        if (ctaMeta.getIs_floating()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(ctaMeta.getIs_floating()));
        }
        if (ctaMeta.getUnderlined()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(ctaMeta.getUnderlined()));
        }
        if (!Intrinsics.e(ctaMeta.getCta_bg_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, ctaMeta.getCta_bg_image());
        }
        if (!Intrinsics.e(ctaMeta.getCta_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, ctaMeta.getCta_image());
        }
        if (ctaMeta.getLoader_timer() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(8, Long.valueOf(ctaMeta.getLoader_timer()));
        }
        if (!Intrinsics.e(ctaMeta.getLottie_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, ctaMeta.getLottie_url());
        }
        if (ctaMeta.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(10, ctaMeta.getPadding());
        }
        if (!Float.valueOf(ctaMeta.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(11, Float.valueOf(ctaMeta.getAspect_ratio()));
        }
        if (!Intrinsics.e(ctaMeta.getShare_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, ctaMeta.getShare_text());
        }
        if (!Intrinsics.e(ctaMeta.getShare_asset_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, ctaMeta.getShare_asset_url());
        }
        if (!Intrinsics.e(ctaMeta.getShare_asset_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(14, ctaMeta.getShare_asset_type());
        }
        if (ctaMeta.getClose_current_screen()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(15, Boolean.valueOf(ctaMeta.getClose_current_screen()));
        }
        if (!Intrinsics.e(ctaMeta.getShare_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(16, ctaMeta.getShare_image());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(17, ctaMeta.getLeading_creative_ids()) + iE;
        if (ctaMeta.getFull_width()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(18, Boolean.valueOf(ctaMeta.getFull_width()));
        }
        if (!Intrinsics.e(ctaMeta.getBorder_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(19, ctaMeta.getBorder_color());
        }
        if (ctaMeta.getLinear_gradient() != null) {
            iEncodedSizeWithTag += LinearGradient.ADAPTER.encodedSizeWithTag(20, ctaMeta.getLinear_gradient());
        }
        if (ctaMeta.getCorner_radius() != null) {
            iEncodedSizeWithTag += CornerRadius.ADAPTER.encodedSizeWithTag(21, ctaMeta.getCorner_radius());
        }
        if (!Intrinsics.e(ctaMeta.getCta_text_font_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += FontName.ADAPTER.encodedSizeWithTag(22, ctaMeta.getCta_text_font_name());
        }
        if (ctaMeta.getHeight() != null) {
            iEncodedSizeWithTag += Dimension.ADAPTER.encodedSizeWithTag(23, ctaMeta.getHeight());
        }
        if (ctaMeta.getWidth() != null) {
            iEncodedSizeWithTag += Dimension.ADAPTER.encodedSizeWithTag(24, ctaMeta.getWidth());
        }
        if (ctaMeta.getBorder_style() != null) {
            iEncodedSizeWithTag += BorderStyle.ADAPTER.encodedSizeWithTag(25, ctaMeta.getBorder_style());
        }
        if (ctaMeta.getStroke_style() != null) {
            iEncodedSizeWithTag += StrokeStyle.ADAPTER.encodedSizeWithTag(26, ctaMeta.getStroke_style());
        }
        if (ctaMeta.getIcon_style() != null) {
            iEncodedSizeWithTag += CtaIconStyle.ADAPTER.encodedSizeWithTag(27, ctaMeta.getIcon_style());
        }
        int iEncodedSizeWithTag2 = protoAdapter.asRepeated().encodedSizeWithTag(28, ctaMeta.getRequest_context()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(ctaMeta.getCta_presentation(), Cta.CtaMeta.CtaPresentation.CTA_PRESENTATION_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += Cta.CtaMeta.CtaPresentation.ADAPTER.encodedSizeWithTag(29, ctaMeta.getCta_presentation());
        }
        return ctaMeta.getShow_line_below_cta() ? ProtoAdapter.BOOL.encodedSizeWithTag(30, Boolean.valueOf(ctaMeta.getShow_line_below_cta())) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Cta.CtaMeta ctaMeta = (Cta.CtaMeta) obj;
        Padding padding = ctaMeta.getPadding();
        Padding paddingRedact = padding != null ? Padding.ADAPTER.redact(padding) : null;
        LinearGradient linear_gradient = ctaMeta.getLinear_gradient();
        LinearGradient linearGradientRedact = linear_gradient != null ? LinearGradient.ADAPTER.redact(linear_gradient) : null;
        CornerRadius corner_radius = ctaMeta.getCorner_radius();
        CornerRadius cornerRadiusRedact = corner_radius != null ? CornerRadius.ADAPTER.redact(corner_radius) : null;
        Dimension height = ctaMeta.getHeight();
        Dimension dimensionRedact = height != null ? Dimension.ADAPTER.redact(height) : null;
        Dimension width = ctaMeta.getWidth();
        Dimension dimensionRedact2 = width != null ? Dimension.ADAPTER.redact(width) : null;
        BorderStyle border_style = ctaMeta.getBorder_style();
        BorderStyle borderStyleRedact = border_style != null ? BorderStyle.ADAPTER.redact(border_style) : null;
        StrokeStyle stroke_style = ctaMeta.getStroke_style();
        StrokeStyle strokeStyleRedact = stroke_style != null ? StrokeStyle.ADAPTER.redact(stroke_style) : null;
        CtaIconStyle icon_style = ctaMeta.getIcon_style();
        return Cta.CtaMeta.a(ctaMeta, paddingRedact, linearGradientRedact, cornerRadiusRedact, dimensionRedact, dimensionRedact2, borderStyleRedact, strokeStyleRedact, icon_style != null ? CtaIconStyle.ADAPTER.redact(icon_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Cta.CtaMeta ctaMeta = (Cta.CtaMeta) obj;
        reverseProtoWriter.writeBytes(ctaMeta.unknownFields());
        if (ctaMeta.getShow_line_below_cta()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 30, Boolean.valueOf(ctaMeta.getShow_line_below_cta()));
        }
        if (!Intrinsics.e(ctaMeta.getCta_presentation(), Cta.CtaMeta.CtaPresentation.CTA_PRESENTATION_INVALID.INSTANCE)) {
            Cta.CtaMeta.CtaPresentation.ADAPTER.encodeWithTag(reverseProtoWriter, 29, ctaMeta.getCta_presentation());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 28, ctaMeta.getRequest_context());
        if (ctaMeta.getIcon_style() != null) {
            CtaIconStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 27, ctaMeta.getIcon_style());
        }
        if (ctaMeta.getStroke_style() != null) {
            StrokeStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 26, ctaMeta.getStroke_style());
        }
        if (ctaMeta.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 25, ctaMeta.getBorder_style());
        }
        if (ctaMeta.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 24, ctaMeta.getWidth());
        }
        if (ctaMeta.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 23, ctaMeta.getHeight());
        }
        if (!Intrinsics.e(ctaMeta.getCta_text_font_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 22, ctaMeta.getCta_text_font_name());
        }
        if (ctaMeta.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 21, ctaMeta.getCorner_radius());
        }
        if (ctaMeta.getLinear_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 20, ctaMeta.getLinear_gradient());
        }
        if (!Intrinsics.e(ctaMeta.getBorder_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 19, ctaMeta.getBorder_color());
        }
        if (ctaMeta.getFull_width()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 18, Boolean.valueOf(ctaMeta.getFull_width()));
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 17, ctaMeta.getLeading_creative_ids());
        if (!Intrinsics.e(ctaMeta.getShare_image(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 16, ctaMeta.getShare_image());
        }
        if (ctaMeta.getClose_current_screen()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 15, Boolean.valueOf(ctaMeta.getClose_current_screen()));
        }
        if (!Intrinsics.e(ctaMeta.getShare_asset_type(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 14, ctaMeta.getShare_asset_type());
        }
        if (!Intrinsics.e(ctaMeta.getShare_asset_url(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 13, ctaMeta.getShare_asset_url());
        }
        if (!Intrinsics.e(ctaMeta.getShare_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 12, ctaMeta.getShare_text());
        }
        if (!Float.valueOf(ctaMeta.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 11, Float.valueOf(ctaMeta.getAspect_ratio()));
        }
        if (ctaMeta.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 10, ctaMeta.getPadding());
        }
        if (!Intrinsics.e(ctaMeta.getLottie_url(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 9, ctaMeta.getLottie_url());
        }
        if (ctaMeta.getLoader_timer() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 8, Long.valueOf(ctaMeta.getLoader_timer()));
        }
        if (!Intrinsics.e(ctaMeta.getCta_image(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 7, ctaMeta.getCta_image());
        }
        if (!Intrinsics.e(ctaMeta.getCta_bg_image(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, ctaMeta.getCta_bg_image());
        }
        if (ctaMeta.getUnderlined()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(ctaMeta.getUnderlined()));
        }
        if (ctaMeta.getIs_floating()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(ctaMeta.getIs_floating()));
        }
        if (!Intrinsics.e(ctaMeta.getCta_sub_text_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, ctaMeta.getCta_sub_text_color());
        }
        if (!Intrinsics.e(ctaMeta.getCta_text_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, ctaMeta.getCta_text_color());
        }
        if (Intrinsics.e(ctaMeta.getCta_bg_color(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, ctaMeta.getCta_bg_color());
    }
}
