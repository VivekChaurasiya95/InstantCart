package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class ya extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x005b. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        AdProviderType adProviderType;
        ScaleType scaleType;
        String str;
        ThemeType themeTypeDecode = ThemeType.THEME_TYPE_INVALID.INSTANCE;
        AdProviderType.AD_PROVIDER_TYPE_INVALID ad_provider_type_invalid = AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        ScaleType.SCALE_TYPE_INVALID scale_type_invalid = ScaleType.SCALE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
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
        String strDecode12 = strDecode11;
        String strDecode13 = strDecode12;
        String strDecode14 = strDecode13;
        String strDecode15 = strDecode14;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        ImageInfoLayoutCard.SlaDetails slaDetailsDecode = null;
        FrequencyCapping frequencyCappingDecode = null;
        ExternalMarketing externalMarketingDecode = null;
        ImageInfoLayoutCard.TextStyle textStyleDecode = null;
        ImageInfoLayoutCard.OverlayIcon overlayIconDecode = null;
        MediaInfoOverlay mediaInfoOverlayDecode = null;
        FooterOverlay footerOverlayDecode = null;
        BorderStyle borderStyleDecode = null;
        boolean zBooleanValue = false;
        int iIntValue = 0;
        boolean zBooleanValue2 = false;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        ScaleType scaleTypeDecode = scale_type_invalid;
        String strDecode16 = strDecode15;
        String strDecode17 = strDecode16;
        AdProviderType adProviderTypeDecode = ad_provider_type_invalid;
        while (true) {
            ThemeType themeType = themeTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ImageInfoLayoutCard.ImageCardInfo(strDecode16, strDecode17, ctaDecode, strDecode, zBooleanValue, analyticsDecode, strDecode2, accessibilityDecode, iIntValue, strDecode3, slaDetailsDecode, strDecode4, frequencyCappingDecode, zBooleanValue2, externalMarketingDecode, strDecode5, textStyleDecode, themeType, adProviderTypeDecode, strDecode6, strDecode7, strDecode8, strDecode9, strDecode10, strDecode11, strDecode12, iIntValue2, overlayIconDecode, mediaInfoOverlayDecode, arrayList, scaleTypeDecode, strDecode13, strDecode14, strDecode15, iIntValue3, footerOverlayDecode, borderStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode16 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 2:
                    strDecode17 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    themeTypeDecode = themeType;
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 8:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 9:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    themeTypeDecode = themeType;
                    break;
                case 10:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 11:
                    slaDetailsDecode = ImageInfoLayoutCard.SlaDetails.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 12:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 13:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 14:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    themeTypeDecode = themeType;
                    break;
                case 15:
                    externalMarketingDecode = ExternalMarketing.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 16:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 17:
                    textStyleDecode = ImageInfoLayoutCard.TextStyle.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 18:
                    adProviderType = adProviderTypeDecode;
                    scaleType = scaleTypeDecode;
                    str = strDecode16;
                    try {
                        themeTypeDecode = ThemeType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        themeTypeDecode = themeType;
                    }
                    adProviderTypeDecode = adProviderType;
                    strDecode16 = str;
                    scaleTypeDecode = scaleType;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    adProviderType = adProviderTypeDecode;
                    scaleType = scaleTypeDecode;
                    str = strDecode16;
                    try {
                        adProviderTypeDecode = AdProviderType.ADAPTER.decode(protoReader);
                        strDecode16 = str;
                        scaleTypeDecode = scaleType;
                        themeTypeDecode = themeType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        themeTypeDecode = themeType;
                        adProviderTypeDecode = adProviderType;
                        strDecode16 = str;
                        scaleTypeDecode = scaleType;
                    }
                    break;
                case 20:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 21:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 22:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 23:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 24:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 25:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 26:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    themeTypeDecode = themeType;
                    break;
                case 28:
                    overlayIconDecode = ImageInfoLayoutCard.OverlayIcon.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 29:
                    mediaInfoOverlayDecode = MediaInfoOverlay.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 30:
                    adProviderType = adProviderTypeDecode;
                    scaleType = scaleTypeDecode;
                    str = strDecode16;
                    arrayList.add(GradientStyle.ADAPTER.decode(protoReader));
                    themeTypeDecode = themeType;
                    adProviderTypeDecode = adProviderType;
                    strDecode16 = str;
                    scaleTypeDecode = scaleType;
                    break;
                case 31:
                    try {
                        scaleTypeDecode = ScaleType.ADAPTER.decode(protoReader);
                        themeTypeDecode = themeType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        adProviderType = adProviderTypeDecode;
                        scaleType = scaleTypeDecode;
                        str = strDecode16;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        themeTypeDecode = themeType;
                        adProviderTypeDecode = adProviderType;
                        strDecode16 = str;
                        scaleTypeDecode = scaleType;
                    }
                    break;
                case 32:
                    strDecode13 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 33:
                    strDecode14 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 34:
                    strDecode15 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    themeTypeDecode = themeType;
                    break;
                case 36:
                    footerOverlayDecode = FooterOverlay.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 37:
                    borderStyleDecode = BorderStyle.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    adProviderType = adProviderTypeDecode;
                    scaleType = scaleTypeDecode;
                    str = strDecode16;
                    themeTypeDecode = themeType;
                    adProviderTypeDecode = adProviderType;
                    strDecode16 = str;
                    scaleTypeDecode = scaleType;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ImageInfoLayoutCard.ImageCardInfo imageCardInfo = (ImageInfoLayoutCard.ImageCardInfo) obj;
        if (!Intrinsics.e(imageCardInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, imageCardInfo.getId());
        }
        if (!Intrinsics.e(imageCardInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, imageCardInfo.getImage_id());
        }
        if (imageCardInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, imageCardInfo.getAction());
        }
        if (!Intrinsics.e(imageCardInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, imageCardInfo.getEntity_type());
        }
        if (imageCardInfo.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(imageCardInfo.getIs_frequency_capping_enabled()));
        }
        if (imageCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, imageCardInfo.getAnalytics());
        }
        if (!Intrinsics.e(imageCardInfo.getAlt_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, imageCardInfo.getAlt_text());
        }
        if (imageCardInfo.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 8, imageCardInfo.getAccessibility());
        }
        if (imageCardInfo.getEntity_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 9, Integer.valueOf(imageCardInfo.getEntity_count()));
        }
        if (!Intrinsics.e(imageCardInfo.getEntity_count_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, imageCardInfo.getEntity_count_description());
        }
        if (imageCardInfo.getSla_details() != null) {
            ImageInfoLayoutCard.SlaDetails.ADAPTER.encodeWithTag(protoWriter, 11, imageCardInfo.getSla_details());
        }
        if (!Intrinsics.e(imageCardInfo.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, imageCardInfo.getEntity_id());
        }
        if (imageCardInfo.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 13, imageCardInfo.getFrequency_capping());
        }
        if (imageCardInfo.getIs_manual_ads()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(imageCardInfo.getIs_manual_ads()));
        }
        if (imageCardInfo.getExternal_marketing() != null) {
            ExternalMarketing.ADAPTER.encodeWithTag(protoWriter, 15, imageCardInfo.getExternal_marketing());
        }
        if (!Intrinsics.e(imageCardInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, imageCardInfo.getDescription());
        }
        if (imageCardInfo.getDescription_style() != null) {
            ImageInfoLayoutCard.TextStyle.ADAPTER.encodeWithTag(protoWriter, 17, imageCardInfo.getDescription_style());
        }
        if (!Intrinsics.e(imageCardInfo.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(protoWriter, 18, imageCardInfo.getTheme_type());
        }
        if (!Intrinsics.e(imageCardInfo.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE)) {
            AdProviderType.ADAPTER.encodeWithTag(protoWriter, 19, imageCardInfo.getAd_provider_type());
        }
        if (!Intrinsics.e(imageCardInfo.getTag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 20, imageCardInfo.getTag());
        }
        if (!Intrinsics.e(imageCardInfo.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 21, imageCardInfo.getThumbnail());
        }
        if (!Intrinsics.e(imageCardInfo.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 22, imageCardInfo.getBackground_image());
        }
        if (!Intrinsics.e(imageCardInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 23, imageCardInfo.getTitle());
        }
        if (!Intrinsics.e(imageCardInfo.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 24, imageCardInfo.getSub_title());
        }
        if (!Intrinsics.e(imageCardInfo.getTitle_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 25, imageCardInfo.getTitle_icon());
        }
        if (!Intrinsics.e(imageCardInfo.getAspect_ratio(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 26, imageCardInfo.getAspect_ratio());
        }
        if (imageCardInfo.getAuto_scroll_timer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 27, Integer.valueOf(imageCardInfo.getAuto_scroll_timer()));
        }
        if (imageCardInfo.getOverlay_icon() != null) {
            ImageInfoLayoutCard.OverlayIcon.ADAPTER.encodeWithTag(protoWriter, 28, imageCardInfo.getOverlay_icon());
        }
        if (imageCardInfo.getOverlay() != null) {
            MediaInfoOverlay.ADAPTER.encodeWithTag(protoWriter, 29, imageCardInfo.getOverlay());
        }
        GradientStyle.ADAPTER.asRepeated().encodeWithTag(protoWriter, 30, imageCardInfo.getGradient_config());
        if (!Intrinsics.e(imageCardInfo.getScale_type(), ScaleType.SCALE_TYPE_INVALID.INSTANCE)) {
            ScaleType.ADAPTER.encodeWithTag(protoWriter, 31, imageCardInfo.getScale_type());
        }
        if (!Intrinsics.e(imageCardInfo.getAd_unit_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 32, imageCardInfo.getAd_unit_id());
        }
        if (!Intrinsics.e(imageCardInfo.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 33, imageCardInfo.getTitle_color());
        }
        if (!Intrinsics.e(imageCardInfo.getSub_title_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 34, imageCardInfo.getSub_title_color());
        }
        if (imageCardInfo.getMax_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 35, Integer.valueOf(imageCardInfo.getMax_count()));
        }
        if (imageCardInfo.getFooter_overlay() != null) {
            FooterOverlay.ADAPTER.encodeWithTag(protoWriter, 36, imageCardInfo.getFooter_overlay());
        }
        if (imageCardInfo.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 37, imageCardInfo.getBorder_style());
        }
        protoWriter.writeBytes(imageCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ImageInfoLayoutCard.ImageCardInfo imageCardInfo = (ImageInfoLayoutCard.ImageCardInfo) obj;
        int iE = imageCardInfo.unknownFields().e();
        if (!Intrinsics.e(imageCardInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, imageCardInfo.getId());
        }
        if (!Intrinsics.e(imageCardInfo.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, imageCardInfo.getImage_id());
        }
        if (imageCardInfo.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, imageCardInfo.getAction());
        }
        if (!Intrinsics.e(imageCardInfo.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, imageCardInfo.getEntity_type());
        }
        if (imageCardInfo.getIs_frequency_capping_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(imageCardInfo.getIs_frequency_capping_enabled()));
        }
        if (imageCardInfo.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(6, imageCardInfo.getAnalytics());
        }
        if (!Intrinsics.e(imageCardInfo.getAlt_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, imageCardInfo.getAlt_text());
        }
        if (imageCardInfo.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(8, imageCardInfo.getAccessibility());
        }
        if (imageCardInfo.getEntity_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(9, Integer.valueOf(imageCardInfo.getEntity_count()));
        }
        if (!Intrinsics.e(imageCardInfo.getEntity_count_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, imageCardInfo.getEntity_count_description());
        }
        if (imageCardInfo.getSla_details() != null) {
            iE += ImageInfoLayoutCard.SlaDetails.ADAPTER.encodedSizeWithTag(11, imageCardInfo.getSla_details());
        }
        if (!Intrinsics.e(imageCardInfo.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, imageCardInfo.getEntity_id());
        }
        if (imageCardInfo.getFrequency_capping() != null) {
            iE += FrequencyCapping.ADAPTER.encodedSizeWithTag(13, imageCardInfo.getFrequency_capping());
        }
        if (imageCardInfo.getIs_manual_ads()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(imageCardInfo.getIs_manual_ads()));
        }
        if (imageCardInfo.getExternal_marketing() != null) {
            iE += ExternalMarketing.ADAPTER.encodedSizeWithTag(15, imageCardInfo.getExternal_marketing());
        }
        if (!Intrinsics.e(imageCardInfo.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(16, imageCardInfo.getDescription());
        }
        if (imageCardInfo.getDescription_style() != null) {
            iE += ImageInfoLayoutCard.TextStyle.ADAPTER.encodedSizeWithTag(17, imageCardInfo.getDescription_style());
        }
        if (!Intrinsics.e(imageCardInfo.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            iE += ThemeType.ADAPTER.encodedSizeWithTag(18, imageCardInfo.getTheme_type());
        }
        if (!Intrinsics.e(imageCardInfo.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE)) {
            iE += AdProviderType.ADAPTER.encodedSizeWithTag(19, imageCardInfo.getAd_provider_type());
        }
        if (!Intrinsics.e(imageCardInfo.getTag(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(20, imageCardInfo.getTag());
        }
        if (!Intrinsics.e(imageCardInfo.getThumbnail(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(21, imageCardInfo.getThumbnail());
        }
        if (!Intrinsics.e(imageCardInfo.getBackground_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(22, imageCardInfo.getBackground_image());
        }
        if (!Intrinsics.e(imageCardInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(23, imageCardInfo.getTitle());
        }
        if (!Intrinsics.e(imageCardInfo.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(24, imageCardInfo.getSub_title());
        }
        if (!Intrinsics.e(imageCardInfo.getTitle_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(25, imageCardInfo.getTitle_icon());
        }
        if (!Intrinsics.e(imageCardInfo.getAspect_ratio(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(26, imageCardInfo.getAspect_ratio());
        }
        if (imageCardInfo.getAuto_scroll_timer() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(27, Integer.valueOf(imageCardInfo.getAuto_scroll_timer()));
        }
        if (imageCardInfo.getOverlay_icon() != null) {
            iE += ImageInfoLayoutCard.OverlayIcon.ADAPTER.encodedSizeWithTag(28, imageCardInfo.getOverlay_icon());
        }
        if (imageCardInfo.getOverlay() != null) {
            iE += MediaInfoOverlay.ADAPTER.encodedSizeWithTag(29, imageCardInfo.getOverlay());
        }
        int iEncodedSizeWithTag = GradientStyle.ADAPTER.asRepeated().encodedSizeWithTag(30, imageCardInfo.getGradient_config()) + iE;
        if (!Intrinsics.e(imageCardInfo.getScale_type(), ScaleType.SCALE_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += ScaleType.ADAPTER.encodedSizeWithTag(31, imageCardInfo.getScale_type());
        }
        if (!Intrinsics.e(imageCardInfo.getAd_unit_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(32, imageCardInfo.getAd_unit_id());
        }
        if (!Intrinsics.e(imageCardInfo.getTitle_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(33, imageCardInfo.getTitle_color());
        }
        if (!Intrinsics.e(imageCardInfo.getSub_title_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(34, imageCardInfo.getSub_title_color());
        }
        if (imageCardInfo.getMax_count() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(35, Integer.valueOf(imageCardInfo.getMax_count()));
        }
        if (imageCardInfo.getFooter_overlay() != null) {
            iEncodedSizeWithTag += FooterOverlay.ADAPTER.encodedSizeWithTag(36, imageCardInfo.getFooter_overlay());
        }
        return imageCardInfo.getBorder_style() != null ? BorderStyle.ADAPTER.encodedSizeWithTag(37, imageCardInfo.getBorder_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ImageInfoLayoutCard.ImageCardInfo imageCardInfo = (ImageInfoLayoutCard.ImageCardInfo) obj;
        Cta action = imageCardInfo.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        Analytics analytics = imageCardInfo.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ImageInfoLayoutCard.Accessibility accessibility = imageCardInfo.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        ImageInfoLayoutCard.SlaDetails sla_details = imageCardInfo.getSla_details();
        ImageInfoLayoutCard.SlaDetails slaDetailsRedact = sla_details != null ? ImageInfoLayoutCard.SlaDetails.ADAPTER.redact(sla_details) : null;
        FrequencyCapping frequency_capping = imageCardInfo.getFrequency_capping();
        FrequencyCapping frequencyCappingRedact = frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null;
        ExternalMarketing external_marketing = imageCardInfo.getExternal_marketing();
        ExternalMarketing externalMarketingRedact = external_marketing != null ? ExternalMarketing.ADAPTER.redact(external_marketing) : null;
        ImageInfoLayoutCard.TextStyle description_style = imageCardInfo.getDescription_style();
        ImageInfoLayoutCard.TextStyle textStyleRedact = description_style != null ? ImageInfoLayoutCard.TextStyle.ADAPTER.redact(description_style) : null;
        ImageInfoLayoutCard.OverlayIcon overlay_icon = imageCardInfo.getOverlay_icon();
        ImageInfoLayoutCard.OverlayIcon overlayIconRedact = overlay_icon != null ? ImageInfoLayoutCard.OverlayIcon.ADAPTER.redact(overlay_icon) : null;
        MediaInfoOverlay overlay = imageCardInfo.getOverlay();
        MediaInfoOverlay mediaInfoOverlayRedact = overlay != null ? MediaInfoOverlay.ADAPTER.redact(overlay) : null;
        List listM256redactElements = Internal.m256redactElements(imageCardInfo.getGradient_config(), GradientStyle.ADAPTER);
        FooterOverlay footer_overlay = imageCardInfo.getFooter_overlay();
        FooterOverlay footerOverlayRedact = footer_overlay != null ? FooterOverlay.ADAPTER.redact(footer_overlay) : null;
        BorderStyle border_style = imageCardInfo.getBorder_style();
        return ImageInfoLayoutCard.ImageCardInfo.a(imageCardInfo, ctaRedact, analyticsRedact, accessibilityRedact, slaDetailsRedact, frequencyCappingRedact, externalMarketingRedact, textStyleRedact, overlayIconRedact, mediaInfoOverlayRedact, listM256redactElements, footerOverlayRedact, border_style != null ? BorderStyle.ADAPTER.redact(border_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ImageInfoLayoutCard.ImageCardInfo imageCardInfo = (ImageInfoLayoutCard.ImageCardInfo) obj;
        reverseProtoWriter.writeBytes(imageCardInfo.unknownFields());
        if (imageCardInfo.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 37, imageCardInfo.getBorder_style());
        }
        if (imageCardInfo.getFooter_overlay() != null) {
            FooterOverlay.ADAPTER.encodeWithTag(reverseProtoWriter, 36, imageCardInfo.getFooter_overlay());
        }
        if (imageCardInfo.getMax_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 35, Integer.valueOf(imageCardInfo.getMax_count()));
        }
        if (!Intrinsics.e(imageCardInfo.getSub_title_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 34, imageCardInfo.getSub_title_color());
        }
        if (!Intrinsics.e(imageCardInfo.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 33, imageCardInfo.getTitle_color());
        }
        if (!Intrinsics.e(imageCardInfo.getAd_unit_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 32, imageCardInfo.getAd_unit_id());
        }
        if (!Intrinsics.e(imageCardInfo.getScale_type(), ScaleType.SCALE_TYPE_INVALID.INSTANCE)) {
            ScaleType.ADAPTER.encodeWithTag(reverseProtoWriter, 31, imageCardInfo.getScale_type());
        }
        GradientStyle.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 30, imageCardInfo.getGradient_config());
        if (imageCardInfo.getOverlay() != null) {
            MediaInfoOverlay.ADAPTER.encodeWithTag(reverseProtoWriter, 29, imageCardInfo.getOverlay());
        }
        if (imageCardInfo.getOverlay_icon() != null) {
            ImageInfoLayoutCard.OverlayIcon.ADAPTER.encodeWithTag(reverseProtoWriter, 28, imageCardInfo.getOverlay_icon());
        }
        if (imageCardInfo.getAuto_scroll_timer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 27, Integer.valueOf(imageCardInfo.getAuto_scroll_timer()));
        }
        if (!Intrinsics.e(imageCardInfo.getAspect_ratio(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 26, imageCardInfo.getAspect_ratio());
        }
        if (!Intrinsics.e(imageCardInfo.getTitle_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 25, imageCardInfo.getTitle_icon());
        }
        if (!Intrinsics.e(imageCardInfo.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 24, imageCardInfo.getSub_title());
        }
        if (!Intrinsics.e(imageCardInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 23, imageCardInfo.getTitle());
        }
        if (!Intrinsics.e(imageCardInfo.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 22, imageCardInfo.getBackground_image());
        }
        if (!Intrinsics.e(imageCardInfo.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 21, imageCardInfo.getThumbnail());
        }
        if (!Intrinsics.e(imageCardInfo.getTag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 20, imageCardInfo.getTag());
        }
        if (!Intrinsics.e(imageCardInfo.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE)) {
            AdProviderType.ADAPTER.encodeWithTag(reverseProtoWriter, 19, imageCardInfo.getAd_provider_type());
        }
        if (!Intrinsics.e(imageCardInfo.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(reverseProtoWriter, 18, imageCardInfo.getTheme_type());
        }
        if (imageCardInfo.getDescription_style() != null) {
            ImageInfoLayoutCard.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 17, imageCardInfo.getDescription_style());
        }
        if (!Intrinsics.e(imageCardInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, imageCardInfo.getDescription());
        }
        if (imageCardInfo.getExternal_marketing() != null) {
            ExternalMarketing.ADAPTER.encodeWithTag(reverseProtoWriter, 15, imageCardInfo.getExternal_marketing());
        }
        if (imageCardInfo.getIs_manual_ads()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(imageCardInfo.getIs_manual_ads()));
        }
        if (imageCardInfo.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 13, imageCardInfo.getFrequency_capping());
        }
        if (!Intrinsics.e(imageCardInfo.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, imageCardInfo.getEntity_id());
        }
        if (imageCardInfo.getSla_details() != null) {
            ImageInfoLayoutCard.SlaDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 11, imageCardInfo.getSla_details());
        }
        if (!Intrinsics.e(imageCardInfo.getEntity_count_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, imageCardInfo.getEntity_count_description());
        }
        if (imageCardInfo.getEntity_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 9, Integer.valueOf(imageCardInfo.getEntity_count()));
        }
        if (imageCardInfo.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 8, imageCardInfo.getAccessibility());
        }
        if (!Intrinsics.e(imageCardInfo.getAlt_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, imageCardInfo.getAlt_text());
        }
        if (imageCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, imageCardInfo.getAnalytics());
        }
        if (imageCardInfo.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(imageCardInfo.getIs_frequency_capping_enabled()));
        }
        if (!Intrinsics.e(imageCardInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, imageCardInfo.getEntity_type());
        }
        if (imageCardInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, imageCardInfo.getAction());
        }
        if (!Intrinsics.e(imageCardInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, imageCardInfo.getImage_id());
        }
        if (Intrinsics.e(imageCardInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, imageCardInfo.getId());
    }
}
