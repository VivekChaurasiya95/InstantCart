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
public final class y5 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002a. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ThemeType themeType;
        DynamicWidget dynamicWidget;
        Analytics analytics;
        AdProviderType adProviderTypeDecode = AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE;
        ThemeType.THEME_TYPE_INVALID theme_type_invalid = ThemeType.THEME_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        FrequencyCapping frequencyCappingDecode = null;
        Cta ctaDecode = null;
        ExternalMarketing externalMarketingDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        int iIntValue = 0;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        ThemeType themeTypeDecode = theme_type_invalid;
        DynamicWidget dynamicWidgetDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            AdProviderType adProviderType = adProviderTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DynamicCreativeInfoCard(dynamicWidgetDecode, analyticsDecode, zBooleanValue, zBooleanValue2, frequencyCappingDecode, ctaDecode, externalMarketingDecode, adProviderType, accessibilityDecode, strDecode, strDecode2, strDecode3, iIntValue, strDecode4, themeTypeDecode, periodicFrequencyCappingInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    dynamicWidgetDecode = DynamicWidget.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 2:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    adProviderTypeDecode = adProviderType;
                    break;
                case 4:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    adProviderTypeDecode = adProviderType;
                    break;
                case 5:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 6:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 7:
                    externalMarketingDecode = ExternalMarketing.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 8:
                    themeType = themeTypeDecode;
                    dynamicWidget = dynamicWidgetDecode;
                    analytics = analyticsDecode;
                    try {
                        adProviderTypeDecode = AdProviderType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        adProviderTypeDecode = adProviderType;
                    }
                    themeTypeDecode = themeType;
                    dynamicWidgetDecode = dynamicWidget;
                    analyticsDecode = analytics;
                    break;
                case 9:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 10:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 11:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 12:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 13:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    adProviderTypeDecode = adProviderType;
                    break;
                case 14:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                case 15:
                    try {
                        themeTypeDecode = ThemeType.ADAPTER.decode(protoReader);
                        adProviderTypeDecode = adProviderType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        themeType = themeTypeDecode;
                        dynamicWidget = dynamicWidgetDecode;
                        analytics = analyticsDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        adProviderTypeDecode = adProviderType;
                        themeTypeDecode = themeType;
                        dynamicWidgetDecode = dynamicWidget;
                        analyticsDecode = analytics;
                    }
                    break;
                case 16:
                    periodicFrequencyCappingInfoDecode = PeriodicFrequencyCappingInfo.ADAPTER.decode(protoReader);
                    adProviderTypeDecode = adProviderType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    themeType = themeTypeDecode;
                    dynamicWidget = dynamicWidgetDecode;
                    analytics = analyticsDecode;
                    adProviderTypeDecode = adProviderType;
                    themeTypeDecode = themeType;
                    dynamicWidgetDecode = dynamicWidget;
                    analyticsDecode = analytics;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DynamicCreativeInfoCard dynamicCreativeInfoCard = (DynamicCreativeInfoCard) obj;
        if (dynamicCreativeInfoCard.getDynamic_widget() != null) {
            DynamicWidget.ADAPTER.encodeWithTag(protoWriter, 1, dynamicCreativeInfoCard.getDynamic_widget());
        }
        if (dynamicCreativeInfoCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, dynamicCreativeInfoCard.getAnalytics());
        }
        if (dynamicCreativeInfoCard.getIs_manual_ads()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(dynamicCreativeInfoCard.getIs_manual_ads()));
        }
        if (dynamicCreativeInfoCard.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(dynamicCreativeInfoCard.getIs_frequency_capping_enabled()));
        }
        if (dynamicCreativeInfoCard.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 5, dynamicCreativeInfoCard.getFrequency_capping());
        }
        if (dynamicCreativeInfoCard.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, dynamicCreativeInfoCard.getAction());
        }
        if (dynamicCreativeInfoCard.getExternal_marketing() != null) {
            ExternalMarketing.ADAPTER.encodeWithTag(protoWriter, 7, dynamicCreativeInfoCard.getExternal_marketing());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE)) {
            AdProviderType.ADAPTER.encodeWithTag(protoWriter, 8, dynamicCreativeInfoCard.getAd_provider_type());
        }
        if (dynamicCreativeInfoCard.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 9, dynamicCreativeInfoCard.getAccessibility());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, dynamicCreativeInfoCard.getTitle());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, dynamicCreativeInfoCard.getSub_title());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getTitle_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, dynamicCreativeInfoCard.getTitle_icon());
        }
        if (dynamicCreativeInfoCard.getAuto_scroll_timer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 13, Integer.valueOf(dynamicCreativeInfoCard.getAuto_scroll_timer()));
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, dynamicCreativeInfoCard.getBackground_image());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(protoWriter, 15, dynamicCreativeInfoCard.getTheme_type());
        }
        if (dynamicCreativeInfoCard.getPeriodic_frequency_capping() != null) {
            PeriodicFrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 16, dynamicCreativeInfoCard.getPeriodic_frequency_capping());
        }
        protoWriter.writeBytes(dynamicCreativeInfoCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DynamicCreativeInfoCard dynamicCreativeInfoCard = (DynamicCreativeInfoCard) obj;
        int iE = dynamicCreativeInfoCard.unknownFields().e();
        if (dynamicCreativeInfoCard.getDynamic_widget() != null) {
            iE += DynamicWidget.ADAPTER.encodedSizeWithTag(1, dynamicCreativeInfoCard.getDynamic_widget());
        }
        if (dynamicCreativeInfoCard.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(2, dynamicCreativeInfoCard.getAnalytics());
        }
        if (dynamicCreativeInfoCard.getIs_manual_ads()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(dynamicCreativeInfoCard.getIs_manual_ads()));
        }
        if (dynamicCreativeInfoCard.getIs_frequency_capping_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(dynamicCreativeInfoCard.getIs_frequency_capping_enabled()));
        }
        if (dynamicCreativeInfoCard.getFrequency_capping() != null) {
            iE += FrequencyCapping.ADAPTER.encodedSizeWithTag(5, dynamicCreativeInfoCard.getFrequency_capping());
        }
        if (dynamicCreativeInfoCard.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(6, dynamicCreativeInfoCard.getAction());
        }
        if (dynamicCreativeInfoCard.getExternal_marketing() != null) {
            iE += ExternalMarketing.ADAPTER.encodedSizeWithTag(7, dynamicCreativeInfoCard.getExternal_marketing());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE)) {
            iE += AdProviderType.ADAPTER.encodedSizeWithTag(8, dynamicCreativeInfoCard.getAd_provider_type());
        }
        if (dynamicCreativeInfoCard.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(9, dynamicCreativeInfoCard.getAccessibility());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, dynamicCreativeInfoCard.getTitle());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, dynamicCreativeInfoCard.getSub_title());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getTitle_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, dynamicCreativeInfoCard.getTitle_icon());
        }
        if (dynamicCreativeInfoCard.getAuto_scroll_timer() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(13, Integer.valueOf(dynamicCreativeInfoCard.getAuto_scroll_timer()));
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getBackground_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(14, dynamicCreativeInfoCard.getBackground_image());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            iE += ThemeType.ADAPTER.encodedSizeWithTag(15, dynamicCreativeInfoCard.getTheme_type());
        }
        return dynamicCreativeInfoCard.getPeriodic_frequency_capping() != null ? PeriodicFrequencyCappingInfo.ADAPTER.encodedSizeWithTag(16, dynamicCreativeInfoCard.getPeriodic_frequency_capping()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicCreativeInfoCard dynamicCreativeInfoCard = (DynamicCreativeInfoCard) obj;
        DynamicWidget dynamic_widget = dynamicCreativeInfoCard.getDynamic_widget();
        DynamicWidget dynamicWidgetRedact = dynamic_widget != null ? DynamicWidget.ADAPTER.redact(dynamic_widget) : null;
        Analytics analytics = dynamicCreativeInfoCard.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        FrequencyCapping frequency_capping = dynamicCreativeInfoCard.getFrequency_capping();
        FrequencyCapping frequencyCappingRedact = frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null;
        Cta action = dynamicCreativeInfoCard.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        ExternalMarketing external_marketing = dynamicCreativeInfoCard.getExternal_marketing();
        ExternalMarketing externalMarketingRedact = external_marketing != null ? ExternalMarketing.ADAPTER.redact(external_marketing) : null;
        ImageInfoLayoutCard.Accessibility accessibility = dynamicCreativeInfoCard.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        PeriodicFrequencyCappingInfo periodic_frequency_capping = dynamicCreativeInfoCard.getPeriodic_frequency_capping();
        return DynamicCreativeInfoCard.a(dynamicCreativeInfoCard, dynamicWidgetRedact, analyticsRedact, frequencyCappingRedact, ctaRedact, externalMarketingRedact, accessibilityRedact, periodic_frequency_capping != null ? PeriodicFrequencyCappingInfo.ADAPTER.redact(periodic_frequency_capping) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DynamicCreativeInfoCard dynamicCreativeInfoCard = (DynamicCreativeInfoCard) obj;
        reverseProtoWriter.writeBytes(dynamicCreativeInfoCard.unknownFields());
        if (dynamicCreativeInfoCard.getPeriodic_frequency_capping() != null) {
            PeriodicFrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 16, dynamicCreativeInfoCard.getPeriodic_frequency_capping());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(reverseProtoWriter, 15, dynamicCreativeInfoCard.getTheme_type());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, dynamicCreativeInfoCard.getBackground_image());
        }
        if (dynamicCreativeInfoCard.getAuto_scroll_timer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 13, Integer.valueOf(dynamicCreativeInfoCard.getAuto_scroll_timer()));
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getTitle_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, dynamicCreativeInfoCard.getTitle_icon());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, dynamicCreativeInfoCard.getSub_title());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, dynamicCreativeInfoCard.getTitle());
        }
        if (dynamicCreativeInfoCard.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 9, dynamicCreativeInfoCard.getAccessibility());
        }
        if (!Intrinsics.e(dynamicCreativeInfoCard.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE)) {
            AdProviderType.ADAPTER.encodeWithTag(reverseProtoWriter, 8, dynamicCreativeInfoCard.getAd_provider_type());
        }
        if (dynamicCreativeInfoCard.getExternal_marketing() != null) {
            ExternalMarketing.ADAPTER.encodeWithTag(reverseProtoWriter, 7, dynamicCreativeInfoCard.getExternal_marketing());
        }
        if (dynamicCreativeInfoCard.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, dynamicCreativeInfoCard.getAction());
        }
        if (dynamicCreativeInfoCard.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 5, dynamicCreativeInfoCard.getFrequency_capping());
        }
        if (dynamicCreativeInfoCard.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(dynamicCreativeInfoCard.getIs_frequency_capping_enabled()));
        }
        if (dynamicCreativeInfoCard.getIs_manual_ads()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(dynamicCreativeInfoCard.getIs_manual_ads()));
        }
        if (dynamicCreativeInfoCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dynamicCreativeInfoCard.getAnalytics());
        }
        if (dynamicCreativeInfoCard.getDynamic_widget() != null) {
            DynamicWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dynamicCreativeInfoCard.getDynamic_widget());
        }
    }
}
