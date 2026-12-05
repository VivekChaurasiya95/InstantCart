package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TooltipV2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class k0 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0040. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontName;
        Header header;
        TermsAndConditions termsAndConditions;
        FontName fontNameDecode;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        FontName fontName2 = font_name_invalid;
        TermsAndConditions termsAndConditionsDecode = null;
        DineoutOfferCoupon dineoutOfferCouponDecode = null;
        Cta ctaDecode = null;
        StyleInfo styleInfoDecode = null;
        RichText richTextDecode = null;
        LogoCtx logoCtxDecode = null;
        Analytics analyticsDecode = null;
        TextInfo textInfoDecode = null;
        LogoCtx logoCtxDecode2 = null;
        TooltipV2 tooltipV2Decode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        boolean zBooleanValue = false;
        FontName fontNameDecode2 = fontName2;
        Header headerDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutOffer(headerDecode, strDecode, strDecode2, strDecode3, termsAndConditionsDecode, dineoutOfferCouponDecode, ctaDecode, strDecode4, strDecode5, strDecode6, zBooleanValue, styleInfoDecode, richTextDecode, logoCtxDecode, strDecode7, analyticsDecode, textInfoDecode, logoCtxDecode2, arrayList, arrayList2, tooltipV2Decode, fontName2, fontNameDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    headerDecode = Header.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 5:
                    termsAndConditionsDecode = TermsAndConditions.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 6:
                    dineoutOfferCouponDecode = DineoutOfferCoupon.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 7:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 9:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 10:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 11:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fontNameDecode = fontName2;
                    break;
                case 12:
                    styleInfoDecode = StyleInfo.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 13:
                    richTextDecode = RichText.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 14:
                    logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 15:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 16:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 17:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 18:
                    logoCtxDecode2 = LogoCtx.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    fontName = fontNameDecode2;
                    header = headerDecode;
                    termsAndConditions = termsAndConditionsDecode;
                    arrayList.add(LogoCtx.ADAPTER.decode(protoReader));
                    fontNameDecode = fontName2;
                    fontNameDecode2 = fontName;
                    headerDecode = header;
                    termsAndConditionsDecode = termsAndConditions;
                    break;
                case 20:
                    fontName = fontNameDecode2;
                    header = headerDecode;
                    termsAndConditions = termsAndConditionsDecode;
                    arrayList2.add(ProtoAdapter.STRING.decode(protoReader));
                    fontNameDecode = fontName2;
                    fontNameDecode2 = fontName;
                    headerDecode = header;
                    termsAndConditionsDecode = termsAndConditions;
                    break;
                case 21:
                    tooltipV2Decode = TooltipV2.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName2;
                    break;
                case 22:
                    fontName = fontNameDecode2;
                    header = headerDecode;
                    termsAndConditions = termsAndConditionsDecode;
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        fontNameDecode = fontName2;
                    }
                    fontNameDecode2 = fontName;
                    headerDecode = header;
                    termsAndConditionsDecode = termsAndConditions;
                    break;
                case 23:
                    try {
                        fontNameDecode2 = FontName.ADAPTER.decode(protoReader);
                        fontNameDecode = fontName2;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        fontName = fontNameDecode2;
                        header = headerDecode;
                        termsAndConditions = termsAndConditionsDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        fontNameDecode = fontName2;
                        fontNameDecode2 = fontName;
                        headerDecode = header;
                        termsAndConditionsDecode = termsAndConditions;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    fontName = fontNameDecode2;
                    header = headerDecode;
                    termsAndConditions = termsAndConditionsDecode;
                    fontNameDecode = fontName2;
                    fontNameDecode2 = fontName;
                    headerDecode = header;
                    termsAndConditionsDecode = termsAndConditions;
                    break;
            }
            fontName2 = fontNameDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutOffer dineoutOffer = (DineoutOffer) obj;
        if (dineoutOffer.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 1, dineoutOffer.getHeader_());
        }
        if (!Intrinsics.e(dineoutOffer.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dineoutOffer.getType());
        }
        if (!Intrinsics.e(dineoutOffer.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dineoutOffer.getTitle());
        }
        if (!Intrinsics.e(dineoutOffer.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dineoutOffer.getSubtitle());
        }
        if (dineoutOffer.getTnc() != null) {
            TermsAndConditions.ADAPTER.encodeWithTag(protoWriter, 5, dineoutOffer.getTnc());
        }
        if (dineoutOffer.getCoupon() != null) {
            DineoutOfferCoupon.ADAPTER.encodeWithTag(protoWriter, 6, dineoutOffer.getCoupon());
        }
        if (dineoutOffer.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 7, dineoutOffer.getCta());
        }
        if (!Intrinsics.e(dineoutOffer.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, dineoutOffer.getDescription());
        }
        if (!Intrinsics.e(dineoutOffer.getAdjoining_subtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, dineoutOffer.getAdjoining_subtext());
        }
        if (!Intrinsics.e(dineoutOffer.getSubtext_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, dineoutOffer.getSubtext_color());
        }
        if (dineoutOffer.getIs_available()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(dineoutOffer.getIs_available()));
        }
        if (dineoutOffer.getStyle_info() != null) {
            StyleInfo.ADAPTER.encodeWithTag(protoWriter, 12, dineoutOffer.getStyle_info());
        }
        if (dineoutOffer.getSecondary_subtext() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 13, dineoutOffer.getSecondary_subtext());
        }
        if (dineoutOffer.getOffer_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 14, dineoutOffer.getOffer_logo());
        }
        if (!Intrinsics.e(dineoutOffer.getTiming_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, dineoutOffer.getTiming_description());
        }
        if (dineoutOffer.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 16, dineoutOffer.getAnalytics());
        }
        if (dineoutOffer.getText_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 17, dineoutOffer.getText_info());
        }
        if (dineoutOffer.getOffer_theme() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 18, dineoutOffer.getOffer_theme());
        }
        LogoCtx.ADAPTER.asRepeated().encodeWithTag(protoWriter, 19, dineoutOffer.getOffer_callout());
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 20, dineoutOffer.getOffer_ids());
        if (dineoutOffer.getOffer_tooltip() != null) {
            TooltipV2.ADAPTER.encodeWithTag(protoWriter, 21, dineoutOffer.getOffer_tooltip());
        }
        FontName title_font = dineoutOffer.getTitle_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(title_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 22, dineoutOffer.getTitle_font());
        }
        if (!Intrinsics.e(dineoutOffer.getSubtitle_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 23, dineoutOffer.getSubtitle_font());
        }
        protoWriter.writeBytes(dineoutOffer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutOffer dineoutOffer = (DineoutOffer) obj;
        int iE = dineoutOffer.unknownFields().e();
        if (dineoutOffer.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(1, dineoutOffer.getHeader_());
        }
        if (!Intrinsics.e(dineoutOffer.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dineoutOffer.getType());
        }
        if (!Intrinsics.e(dineoutOffer.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, dineoutOffer.getTitle());
        }
        if (!Intrinsics.e(dineoutOffer.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, dineoutOffer.getSubtitle());
        }
        if (dineoutOffer.getTnc() != null) {
            iE += TermsAndConditions.ADAPTER.encodedSizeWithTag(5, dineoutOffer.getTnc());
        }
        if (dineoutOffer.getCoupon() != null) {
            iE += DineoutOfferCoupon.ADAPTER.encodedSizeWithTag(6, dineoutOffer.getCoupon());
        }
        if (dineoutOffer.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(7, dineoutOffer.getCta());
        }
        if (!Intrinsics.e(dineoutOffer.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, dineoutOffer.getDescription());
        }
        if (!Intrinsics.e(dineoutOffer.getAdjoining_subtext(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, dineoutOffer.getAdjoining_subtext());
        }
        if (!Intrinsics.e(dineoutOffer.getSubtext_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, dineoutOffer.getSubtext_color());
        }
        if (dineoutOffer.getIs_available()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(dineoutOffer.getIs_available()));
        }
        if (dineoutOffer.getStyle_info() != null) {
            iE += StyleInfo.ADAPTER.encodedSizeWithTag(12, dineoutOffer.getStyle_info());
        }
        if (dineoutOffer.getSecondary_subtext() != null) {
            iE += RichText.ADAPTER.encodedSizeWithTag(13, dineoutOffer.getSecondary_subtext());
        }
        if (dineoutOffer.getOffer_logo() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(14, dineoutOffer.getOffer_logo());
        }
        if (!Intrinsics.e(dineoutOffer.getTiming_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(15, dineoutOffer.getTiming_description());
        }
        if (dineoutOffer.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(16, dineoutOffer.getAnalytics());
        }
        if (dineoutOffer.getText_info() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(17, dineoutOffer.getText_info());
        }
        if (dineoutOffer.getOffer_theme() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(18, dineoutOffer.getOffer_theme());
        }
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(20, dineoutOffer.getOffer_ids()) + LogoCtx.ADAPTER.asRepeated().encodedSizeWithTag(19, dineoutOffer.getOffer_callout()) + iE;
        if (dineoutOffer.getOffer_tooltip() != null) {
            iEncodedSizeWithTag += TooltipV2.ADAPTER.encodedSizeWithTag(21, dineoutOffer.getOffer_tooltip());
        }
        FontName title_font = dineoutOffer.getTitle_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(title_font, font_name_invalid)) {
            iEncodedSizeWithTag += FontName.ADAPTER.encodedSizeWithTag(22, dineoutOffer.getTitle_font());
        }
        return !Intrinsics.e(dineoutOffer.getSubtitle_font(), font_name_invalid) ? FontName.ADAPTER.encodedSizeWithTag(23, dineoutOffer.getSubtitle_font()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DineoutOffer dineoutOffer = (DineoutOffer) obj;
        Header header_ = dineoutOffer.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        TermsAndConditions tnc = dineoutOffer.getTnc();
        TermsAndConditions termsAndConditionsRedact = tnc != null ? TermsAndConditions.ADAPTER.redact(tnc) : null;
        DineoutOfferCoupon coupon = dineoutOffer.getCoupon();
        DineoutOfferCoupon dineoutOfferCouponRedact = coupon != null ? DineoutOfferCoupon.ADAPTER.redact(coupon) : null;
        Cta cta = dineoutOffer.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        StyleInfo style_info = dineoutOffer.getStyle_info();
        StyleInfo styleInfoRedact = style_info != null ? StyleInfo.ADAPTER.redact(style_info) : null;
        RichText secondary_subtext = dineoutOffer.getSecondary_subtext();
        RichText richTextRedact = secondary_subtext != null ? RichText.ADAPTER.redact(secondary_subtext) : null;
        LogoCtx offer_logo = dineoutOffer.getOffer_logo();
        LogoCtx logoCtxRedact = offer_logo != null ? LogoCtx.ADAPTER.redact(offer_logo) : null;
        Analytics analytics = dineoutOffer.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        TextInfo text_info = dineoutOffer.getText_info();
        TextInfo textInfoRedact = text_info != null ? TextInfo.ADAPTER.redact(text_info) : null;
        LogoCtx offer_theme = dineoutOffer.getOffer_theme();
        LogoCtx logoCtxRedact2 = offer_theme != null ? LogoCtx.ADAPTER.redact(offer_theme) : null;
        List listM256redactElements = Internal.m256redactElements(dineoutOffer.getOffer_callout(), LogoCtx.ADAPTER);
        TooltipV2 offer_tooltip = dineoutOffer.getOffer_tooltip();
        return DineoutOffer.a(dineoutOffer, headerRedact, termsAndConditionsRedact, dineoutOfferCouponRedact, ctaRedact, styleInfoRedact, richTextRedact, logoCtxRedact, analyticsRedact, textInfoRedact, logoCtxRedact2, listM256redactElements, offer_tooltip != null ? TooltipV2.ADAPTER.redact(offer_tooltip) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutOffer dineoutOffer = (DineoutOffer) obj;
        reverseProtoWriter.writeBytes(dineoutOffer.unknownFields());
        FontName subtitle_font = dineoutOffer.getSubtitle_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(subtitle_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 23, dineoutOffer.getSubtitle_font());
        }
        if (!Intrinsics.e(dineoutOffer.getTitle_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 22, dineoutOffer.getTitle_font());
        }
        if (dineoutOffer.getOffer_tooltip() != null) {
            TooltipV2.ADAPTER.encodeWithTag(reverseProtoWriter, 21, dineoutOffer.getOffer_tooltip());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 20, dineoutOffer.getOffer_ids());
        ProtoAdapter<LogoCtx> protoAdapter2 = LogoCtx.ADAPTER;
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 19, dineoutOffer.getOffer_callout());
        if (dineoutOffer.getOffer_theme() != null) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 18, dineoutOffer.getOffer_theme());
        }
        if (dineoutOffer.getText_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 17, dineoutOffer.getText_info());
        }
        if (dineoutOffer.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 16, dineoutOffer.getAnalytics());
        }
        if (!Intrinsics.e(dineoutOffer.getTiming_description(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 15, dineoutOffer.getTiming_description());
        }
        if (dineoutOffer.getOffer_logo() != null) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 14, dineoutOffer.getOffer_logo());
        }
        if (dineoutOffer.getSecondary_subtext() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 13, dineoutOffer.getSecondary_subtext());
        }
        if (dineoutOffer.getStyle_info() != null) {
            StyleInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 12, dineoutOffer.getStyle_info());
        }
        if (dineoutOffer.getIs_available()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(dineoutOffer.getIs_available()));
        }
        if (!Intrinsics.e(dineoutOffer.getSubtext_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 10, dineoutOffer.getSubtext_color());
        }
        if (!Intrinsics.e(dineoutOffer.getAdjoining_subtext(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 9, dineoutOffer.getAdjoining_subtext());
        }
        if (!Intrinsics.e(dineoutOffer.getDescription(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 8, dineoutOffer.getDescription());
        }
        if (dineoutOffer.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 7, dineoutOffer.getCta());
        }
        if (dineoutOffer.getCoupon() != null) {
            DineoutOfferCoupon.ADAPTER.encodeWithTag(reverseProtoWriter, 6, dineoutOffer.getCoupon());
        }
        if (dineoutOffer.getTnc() != null) {
            TermsAndConditions.ADAPTER.encodeWithTag(reverseProtoWriter, 5, dineoutOffer.getTnc());
        }
        if (!Intrinsics.e(dineoutOffer.getSubtitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, dineoutOffer.getSubtitle());
        }
        if (!Intrinsics.e(dineoutOffer.getTitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, dineoutOffer.getTitle());
        }
        if (!Intrinsics.e(dineoutOffer.getType(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, dineoutOffer.getType());
        }
        if (dineoutOffer.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dineoutOffer.getHeader_());
        }
    }
}
