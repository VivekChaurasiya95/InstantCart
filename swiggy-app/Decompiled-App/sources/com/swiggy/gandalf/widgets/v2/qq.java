package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.genai.common.GenAiException;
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
public final class qq extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x004a. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ThemeType themeType;
        String str;
        String str2;
        AdProviderType adProviderTypeDecode = AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        ThemeType.THEME_TYPE_INVALID theme_type_invalid = ThemeType.THEME_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        MediaInfoOverlay mediaInfoOverlayDecode = null;
        IconStyle iconStyleDecode = null;
        MuteIcon muteIconDecode = null;
        ExternalMarketing externalMarketingDecode = null;
        FooterOverlay footerOverlayDecode = null;
        ImageInfoLayoutCard.OverlayIcon overlayIconDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        boolean zBooleanValue5 = false;
        boolean zBooleanValue6 = false;
        int iIntValue = 0;
        boolean zBooleanValue7 = false;
        int iIntValue2 = 0;
        ThemeType themeTypeDecode = theme_type_invalid;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        while (true) {
            AdProviderType adProviderType = adProviderTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VideoCardInfo(strDecode8, strDecode9, strDecode, ctaDecode, zBooleanValue, zBooleanValue2, zBooleanValue3, analyticsDecode, strDecode2, zBooleanValue4, accessibilityDecode, strDecode3, zBooleanValue5, zBooleanValue6, iIntValue, zBooleanValue7, adProviderType, strDecode4, strDecode5, strDecode6, strDecode7, iIntValue2, mediaInfoOverlayDecode, iconStyleDecode, muteIconDecode, arrayList, externalMarketingDecode, footerOverlayDecode, overlayIconDecode, themeTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 2:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 4:
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                default:
                    protoReader.readUnknownField(iNextTag);
                    themeType = themeTypeDecode;
                    str = strDecode8;
                    str2 = strDecode9;
                    adProviderTypeDecode = adProviderType;
                    themeTypeDecode = themeType;
                    strDecode8 = str;
                    strDecode9 = str2;
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    adProviderTypeDecode = adProviderType;
                    break;
                case 7:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    adProviderTypeDecode = adProviderType;
                    break;
                case 8:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    adProviderTypeDecode = adProviderType;
                    break;
                case 9:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 10:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 11:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    adProviderTypeDecode = adProviderType;
                    break;
                case 12:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 13:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 14:
                    zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    adProviderTypeDecode = adProviderType;
                    break;
                case 15:
                    zBooleanValue6 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    adProviderTypeDecode = adProviderType;
                    break;
                case 16:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    adProviderTypeDecode = adProviderType;
                    break;
                case 17:
                    zBooleanValue7 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    adProviderTypeDecode = adProviderType;
                    break;
                case 18:
                    themeType = themeTypeDecode;
                    str = strDecode8;
                    str2 = strDecode9;
                    try {
                        adProviderTypeDecode = AdProviderType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        adProviderTypeDecode = adProviderType;
                    }
                    themeTypeDecode = themeType;
                    strDecode8 = str;
                    strDecode9 = str2;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 20:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 21:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 22:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 23:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    adProviderTypeDecode = adProviderType;
                    break;
                case 24:
                    mediaInfoOverlayDecode = MediaInfoOverlay.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 25:
                    iconStyleDecode = IconStyle.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 26:
                    muteIconDecode = MuteIcon.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 28:
                    themeType = themeTypeDecode;
                    str = strDecode8;
                    str2 = strDecode9;
                    arrayList.add(GradientStyle.ADAPTER.decode(protoReader));
                    adProviderTypeDecode = adProviderType;
                    themeTypeDecode = themeType;
                    strDecode8 = str;
                    strDecode9 = str2;
                    break;
                case 29:
                    externalMarketingDecode = ExternalMarketing.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 30:
                    footerOverlayDecode = FooterOverlay.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 31:
                    overlayIconDecode = ImageInfoLayoutCard.OverlayIcon.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 32:
                    try {
                        themeTypeDecode = ThemeType.ADAPTER.decode(protoReader);
                        adProviderTypeDecode = adProviderType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        themeType = themeTypeDecode;
                        str = strDecode8;
                        str2 = strDecode9;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        adProviderTypeDecode = adProviderType;
                        themeTypeDecode = themeType;
                        strDecode8 = str;
                        strDecode9 = str2;
                    }
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VideoCardInfo videoCardInfo = (VideoCardInfo) obj;
        if (!Intrinsics.e(videoCardInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, videoCardInfo.getId());
        }
        if (!Intrinsics.e(videoCardInfo.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, videoCardInfo.getThumbnail());
        }
        if (!Intrinsics.e(videoCardInfo.getVideo_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, videoCardInfo.getVideo_id());
        }
        if (videoCardInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, videoCardInfo.getCta());
        }
        if (videoCardInfo.getAuto_play()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(videoCardInfo.getAuto_play()));
        }
        if (videoCardInfo.getMute()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(videoCardInfo.getMute()));
        }
        if (videoCardInfo.getAuto_dismiss()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(videoCardInfo.getAuto_dismiss()));
        }
        if (videoCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 9, videoCardInfo.getAnalytics());
        }
        if (!Intrinsics.e(videoCardInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, videoCardInfo.getEntity_type());
        }
        if (videoCardInfo.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(videoCardInfo.getIs_frequency_capping_enabled()));
        }
        if (videoCardInfo.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 12, videoCardInfo.getAccessibility());
        }
        if (!Intrinsics.e(videoCardInfo.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, videoCardInfo.getEntity_id());
        }
        if (videoCardInfo.getShow_video_mute_button()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(videoCardInfo.getShow_video_mute_button()));
        }
        if (videoCardInfo.getIs_manual_ads()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, Boolean.valueOf(videoCardInfo.getIs_manual_ads()));
        }
        if (videoCardInfo.getPlayback_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 16, Integer.valueOf(videoCardInfo.getPlayback_time()));
        }
        if (videoCardInfo.getRepeat()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 17, Boolean.valueOf(videoCardInfo.getRepeat()));
        }
        if (!Intrinsics.e(videoCardInfo.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE)) {
            AdProviderType.ADAPTER.encodeWithTag(protoWriter, 18, videoCardInfo.getAd_provider_type());
        }
        if (!Intrinsics.e(videoCardInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 19, videoCardInfo.getTitle());
        }
        if (!Intrinsics.e(videoCardInfo.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 20, videoCardInfo.getSub_title());
        }
        if (!Intrinsics.e(videoCardInfo.getTitle_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 21, videoCardInfo.getTitle_icon());
        }
        if (!Intrinsics.e(videoCardInfo.getFallback_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 22, videoCardInfo.getFallback_image_id());
        }
        if (videoCardInfo.getAuto_scroll_timer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 23, Integer.valueOf(videoCardInfo.getAuto_scroll_timer()));
        }
        if (videoCardInfo.getOverlay() != null) {
            MediaInfoOverlay.ADAPTER.encodeWithTag(protoWriter, 24, videoCardInfo.getOverlay());
        }
        if (videoCardInfo.getMute_icon_style() != null) {
            IconStyle.ADAPTER.encodeWithTag(protoWriter, 25, videoCardInfo.getMute_icon_style());
        }
        if (videoCardInfo.getMute_icon() != null) {
            MuteIcon.ADAPTER.encodeWithTag(protoWriter, 26, videoCardInfo.getMute_icon());
        }
        GradientStyle.ADAPTER.asRepeated().encodeWithTag(protoWriter, 28, videoCardInfo.getGradient_config());
        if (videoCardInfo.getExternal_marketing() != null) {
            ExternalMarketing.ADAPTER.encodeWithTag(protoWriter, 29, videoCardInfo.getExternal_marketing());
        }
        if (videoCardInfo.getFooter_overlay() != null) {
            FooterOverlay.ADAPTER.encodeWithTag(protoWriter, 30, videoCardInfo.getFooter_overlay());
        }
        if (videoCardInfo.getOverlay_icon() != null) {
            ImageInfoLayoutCard.OverlayIcon.ADAPTER.encodeWithTag(protoWriter, 31, videoCardInfo.getOverlay_icon());
        }
        if (!Intrinsics.e(videoCardInfo.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(protoWriter, 32, videoCardInfo.getTheme_type());
        }
        protoWriter.writeBytes(videoCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VideoCardInfo videoCardInfo = (VideoCardInfo) obj;
        int iE = videoCardInfo.unknownFields().e();
        if (!Intrinsics.e(videoCardInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, videoCardInfo.getId());
        }
        if (!Intrinsics.e(videoCardInfo.getThumbnail(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, videoCardInfo.getThumbnail());
        }
        if (!Intrinsics.e(videoCardInfo.getVideo_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, videoCardInfo.getVideo_id());
        }
        if (videoCardInfo.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, videoCardInfo.getCta());
        }
        if (videoCardInfo.getAuto_play()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(videoCardInfo.getAuto_play()));
        }
        if (videoCardInfo.getMute()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(videoCardInfo.getMute()));
        }
        if (videoCardInfo.getAuto_dismiss()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(videoCardInfo.getAuto_dismiss()));
        }
        if (videoCardInfo.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(9, videoCardInfo.getAnalytics());
        }
        if (!Intrinsics.e(videoCardInfo.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, videoCardInfo.getEntity_type());
        }
        if (videoCardInfo.getIs_frequency_capping_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(videoCardInfo.getIs_frequency_capping_enabled()));
        }
        if (videoCardInfo.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(12, videoCardInfo.getAccessibility());
        }
        if (!Intrinsics.e(videoCardInfo.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, videoCardInfo.getEntity_id());
        }
        if (videoCardInfo.getShow_video_mute_button()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(videoCardInfo.getShow_video_mute_button()));
        }
        if (videoCardInfo.getIs_manual_ads()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(15, Boolean.valueOf(videoCardInfo.getIs_manual_ads()));
        }
        if (videoCardInfo.getPlayback_time() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(16, Integer.valueOf(videoCardInfo.getPlayback_time()));
        }
        if (videoCardInfo.getRepeat()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(17, Boolean.valueOf(videoCardInfo.getRepeat()));
        }
        if (!Intrinsics.e(videoCardInfo.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE)) {
            iE += AdProviderType.ADAPTER.encodedSizeWithTag(18, videoCardInfo.getAd_provider_type());
        }
        if (!Intrinsics.e(videoCardInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(19, videoCardInfo.getTitle());
        }
        if (!Intrinsics.e(videoCardInfo.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(20, videoCardInfo.getSub_title());
        }
        if (!Intrinsics.e(videoCardInfo.getTitle_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(21, videoCardInfo.getTitle_icon());
        }
        if (!Intrinsics.e(videoCardInfo.getFallback_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(22, videoCardInfo.getFallback_image_id());
        }
        if (videoCardInfo.getAuto_scroll_timer() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(23, Integer.valueOf(videoCardInfo.getAuto_scroll_timer()));
        }
        if (videoCardInfo.getOverlay() != null) {
            iE += MediaInfoOverlay.ADAPTER.encodedSizeWithTag(24, videoCardInfo.getOverlay());
        }
        if (videoCardInfo.getMute_icon_style() != null) {
            iE += IconStyle.ADAPTER.encodedSizeWithTag(25, videoCardInfo.getMute_icon_style());
        }
        if (videoCardInfo.getMute_icon() != null) {
            iE += MuteIcon.ADAPTER.encodedSizeWithTag(26, videoCardInfo.getMute_icon());
        }
        int iEncodedSizeWithTag = GradientStyle.ADAPTER.asRepeated().encodedSizeWithTag(28, videoCardInfo.getGradient_config()) + iE;
        if (videoCardInfo.getExternal_marketing() != null) {
            iEncodedSizeWithTag += ExternalMarketing.ADAPTER.encodedSizeWithTag(29, videoCardInfo.getExternal_marketing());
        }
        if (videoCardInfo.getFooter_overlay() != null) {
            iEncodedSizeWithTag += FooterOverlay.ADAPTER.encodedSizeWithTag(30, videoCardInfo.getFooter_overlay());
        }
        if (videoCardInfo.getOverlay_icon() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.OverlayIcon.ADAPTER.encodedSizeWithTag(31, videoCardInfo.getOverlay_icon());
        }
        return !Intrinsics.e(videoCardInfo.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE) ? ThemeType.ADAPTER.encodedSizeWithTag(32, videoCardInfo.getTheme_type()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VideoCardInfo videoCardInfo = (VideoCardInfo) obj;
        Cta cta = videoCardInfo.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = videoCardInfo.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ImageInfoLayoutCard.Accessibility accessibility = videoCardInfo.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        MediaInfoOverlay overlay = videoCardInfo.getOverlay();
        MediaInfoOverlay mediaInfoOverlayRedact = overlay != null ? MediaInfoOverlay.ADAPTER.redact(overlay) : null;
        IconStyle mute_icon_style = videoCardInfo.getMute_icon_style();
        IconStyle iconStyleRedact = mute_icon_style != null ? IconStyle.ADAPTER.redact(mute_icon_style) : null;
        MuteIcon mute_icon = videoCardInfo.getMute_icon();
        MuteIcon muteIconRedact = mute_icon != null ? MuteIcon.ADAPTER.redact(mute_icon) : null;
        List listM256redactElements = Internal.m256redactElements(videoCardInfo.getGradient_config(), GradientStyle.ADAPTER);
        ExternalMarketing external_marketing = videoCardInfo.getExternal_marketing();
        ExternalMarketing externalMarketingRedact = external_marketing != null ? ExternalMarketing.ADAPTER.redact(external_marketing) : null;
        FooterOverlay footer_overlay = videoCardInfo.getFooter_overlay();
        FooterOverlay footerOverlayRedact = footer_overlay != null ? FooterOverlay.ADAPTER.redact(footer_overlay) : null;
        ImageInfoLayoutCard.OverlayIcon overlay_icon = videoCardInfo.getOverlay_icon();
        return VideoCardInfo.a(videoCardInfo, ctaRedact, analyticsRedact, accessibilityRedact, mediaInfoOverlayRedact, iconStyleRedact, muteIconRedact, listM256redactElements, externalMarketingRedact, footerOverlayRedact, overlay_icon != null ? ImageInfoLayoutCard.OverlayIcon.ADAPTER.redact(overlay_icon) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VideoCardInfo videoCardInfo = (VideoCardInfo) obj;
        reverseProtoWriter.writeBytes(videoCardInfo.unknownFields());
        if (!Intrinsics.e(videoCardInfo.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(reverseProtoWriter, 32, videoCardInfo.getTheme_type());
        }
        if (videoCardInfo.getOverlay_icon() != null) {
            ImageInfoLayoutCard.OverlayIcon.ADAPTER.encodeWithTag(reverseProtoWriter, 31, videoCardInfo.getOverlay_icon());
        }
        if (videoCardInfo.getFooter_overlay() != null) {
            FooterOverlay.ADAPTER.encodeWithTag(reverseProtoWriter, 30, videoCardInfo.getFooter_overlay());
        }
        if (videoCardInfo.getExternal_marketing() != null) {
            ExternalMarketing.ADAPTER.encodeWithTag(reverseProtoWriter, 29, videoCardInfo.getExternal_marketing());
        }
        GradientStyle.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 28, videoCardInfo.getGradient_config());
        if (videoCardInfo.getMute_icon() != null) {
            MuteIcon.ADAPTER.encodeWithTag(reverseProtoWriter, 26, videoCardInfo.getMute_icon());
        }
        if (videoCardInfo.getMute_icon_style() != null) {
            IconStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 25, videoCardInfo.getMute_icon_style());
        }
        if (videoCardInfo.getOverlay() != null) {
            MediaInfoOverlay.ADAPTER.encodeWithTag(reverseProtoWriter, 24, videoCardInfo.getOverlay());
        }
        if (videoCardInfo.getAuto_scroll_timer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 23, Integer.valueOf(videoCardInfo.getAuto_scroll_timer()));
        }
        if (!Intrinsics.e(videoCardInfo.getFallback_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 22, videoCardInfo.getFallback_image_id());
        }
        if (!Intrinsics.e(videoCardInfo.getTitle_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 21, videoCardInfo.getTitle_icon());
        }
        if (!Intrinsics.e(videoCardInfo.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 20, videoCardInfo.getSub_title());
        }
        if (!Intrinsics.e(videoCardInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 19, videoCardInfo.getTitle());
        }
        if (!Intrinsics.e(videoCardInfo.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE)) {
            AdProviderType.ADAPTER.encodeWithTag(reverseProtoWriter, 18, videoCardInfo.getAd_provider_type());
        }
        if (videoCardInfo.getRepeat()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 17, Boolean.valueOf(videoCardInfo.getRepeat()));
        }
        if (videoCardInfo.getPlayback_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 16, Integer.valueOf(videoCardInfo.getPlayback_time()));
        }
        if (videoCardInfo.getIs_manual_ads()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 15, Boolean.valueOf(videoCardInfo.getIs_manual_ads()));
        }
        if (videoCardInfo.getShow_video_mute_button()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(videoCardInfo.getShow_video_mute_button()));
        }
        if (!Intrinsics.e(videoCardInfo.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, videoCardInfo.getEntity_id());
        }
        if (videoCardInfo.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 12, videoCardInfo.getAccessibility());
        }
        if (videoCardInfo.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(videoCardInfo.getIs_frequency_capping_enabled()));
        }
        if (!Intrinsics.e(videoCardInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, videoCardInfo.getEntity_type());
        }
        if (videoCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 9, videoCardInfo.getAnalytics());
        }
        if (videoCardInfo.getAuto_dismiss()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(videoCardInfo.getAuto_dismiss()));
        }
        if (videoCardInfo.getMute()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(videoCardInfo.getMute()));
        }
        if (videoCardInfo.getAuto_play()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(videoCardInfo.getAuto_play()));
        }
        if (videoCardInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, videoCardInfo.getCta());
        }
        if (!Intrinsics.e(videoCardInfo.getVideo_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, videoCardInfo.getVideo_id());
        }
        if (!Intrinsics.e(videoCardInfo.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, videoCardInfo.getThumbnail());
        }
        if (Intrinsics.e(videoCardInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, videoCardInfo.getId());
    }
}
