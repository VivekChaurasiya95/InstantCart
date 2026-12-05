package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class jp extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0029. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        boolean zBooleanValue = false;
        Layout.Theme themeDecode = null;
        Analytics analyticsDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        ThemeDropWidget.PopupInfo popupInfoDecode = null;
        FrequencyCapping frequencyCappingDecode = null;
        ThemeConfig themeConfigDecode = null;
        float fFloatValue = 0.0f;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode6;
            if (iNextTag == -1) {
                return new ThemeDropWidget(str, str2, strDecode7, zBooleanValue, strDecode8, themeDecode, analyticsDecode, accessibilityDecode, popupInfoDecode, strDecode2, strDecode3, strDecode4, frequencyCappingDecode, strDecode5, fFloatValue, themeConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 5:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 6:
                    themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 7:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 8:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 9:
                    popupInfoDecode = ThemeDropWidget.PopupInfo.ADAPTER.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 10:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 11:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 12:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 13:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 14:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 15:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 16:
                    themeConfigDecode = ThemeConfig.ADAPTER.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode6 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ThemeDropWidget themeDropWidget = (ThemeDropWidget) obj;
        if (!Intrinsics.e(themeDropWidget.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, themeDropWidget.getBackground_image());
        }
        if (!Intrinsics.e(themeDropWidget.getAccount_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, themeDropWidget.getAccount_icon());
        }
        if (!Intrinsics.e(themeDropWidget.getFooter_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, themeDropWidget.getFooter_image());
        }
        if (themeDropWidget.getAuto_apply()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(themeDropWidget.getAuto_apply()));
        }
        if (!Intrinsics.e(themeDropWidget.getTheme_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, themeDropWidget.getTheme_id());
        }
        if (themeDropWidget.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 6, themeDropWidget.getWidget_theme());
        }
        if (themeDropWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, themeDropWidget.getAnalytics());
        }
        if (themeDropWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 8, themeDropWidget.getAccessibility());
        }
        if (themeDropWidget.getPopup_info() != null) {
            ThemeDropWidget.PopupInfo.ADAPTER.encodeWithTag(protoWriter, 9, themeDropWidget.getPopup_info());
        }
        if (!Intrinsics.e(themeDropWidget.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, themeDropWidget.getLottie_url());
        }
        if (!Intrinsics.e(themeDropWidget.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, themeDropWidget.getEntity_id());
        }
        if (!Intrinsics.e(themeDropWidget.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, themeDropWidget.getEntity_type());
        }
        if (themeDropWidget.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 13, themeDropWidget.getFrequency_capping());
        }
        if (!Intrinsics.e(themeDropWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, themeDropWidget.getWidget_id());
        }
        if (!Float.valueOf(themeDropWidget.getAsset_height()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 15, Float.valueOf(themeDropWidget.getAsset_height()));
        }
        if (themeDropWidget.getTheme_config() != null) {
            ThemeConfig.ADAPTER.encodeWithTag(protoWriter, 16, themeDropWidget.getTheme_config());
        }
        protoWriter.writeBytes(themeDropWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ThemeDropWidget themeDropWidget = (ThemeDropWidget) obj;
        int iE = themeDropWidget.unknownFields().e();
        if (!Intrinsics.e(themeDropWidget.getBackground_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, themeDropWidget.getBackground_image());
        }
        if (!Intrinsics.e(themeDropWidget.getAccount_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, themeDropWidget.getAccount_icon());
        }
        if (!Intrinsics.e(themeDropWidget.getFooter_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, themeDropWidget.getFooter_image());
        }
        if (themeDropWidget.getAuto_apply()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(themeDropWidget.getAuto_apply()));
        }
        if (!Intrinsics.e(themeDropWidget.getTheme_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, themeDropWidget.getTheme_id());
        }
        if (themeDropWidget.getWidget_theme() != null) {
            iE += Layout.Theme.ADAPTER.encodedSizeWithTag(6, themeDropWidget.getWidget_theme());
        }
        if (themeDropWidget.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(7, themeDropWidget.getAnalytics());
        }
        if (themeDropWidget.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(8, themeDropWidget.getAccessibility());
        }
        if (themeDropWidget.getPopup_info() != null) {
            iE += ThemeDropWidget.PopupInfo.ADAPTER.encodedSizeWithTag(9, themeDropWidget.getPopup_info());
        }
        if (!Intrinsics.e(themeDropWidget.getLottie_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, themeDropWidget.getLottie_url());
        }
        if (!Intrinsics.e(themeDropWidget.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, themeDropWidget.getEntity_id());
        }
        if (!Intrinsics.e(themeDropWidget.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, themeDropWidget.getEntity_type());
        }
        if (themeDropWidget.getFrequency_capping() != null) {
            iE += FrequencyCapping.ADAPTER.encodedSizeWithTag(13, themeDropWidget.getFrequency_capping());
        }
        if (!Intrinsics.e(themeDropWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(14, themeDropWidget.getWidget_id());
        }
        if (!Float.valueOf(themeDropWidget.getAsset_height()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(15, Float.valueOf(themeDropWidget.getAsset_height()));
        }
        return themeDropWidget.getTheme_config() != null ? ThemeConfig.ADAPTER.encodedSizeWithTag(16, themeDropWidget.getTheme_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ThemeDropWidget themeDropWidget = (ThemeDropWidget) obj;
        Layout.Theme widget_theme = themeDropWidget.getWidget_theme();
        Layout.Theme themeRedact = widget_theme != null ? Layout.Theme.ADAPTER.redact(widget_theme) : null;
        Analytics analytics = themeDropWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ImageInfoLayoutCard.Accessibility accessibility = themeDropWidget.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        ThemeDropWidget.PopupInfo popup_info = themeDropWidget.getPopup_info();
        ThemeDropWidget.PopupInfo popupInfoRedact = popup_info != null ? ThemeDropWidget.PopupInfo.ADAPTER.redact(popup_info) : null;
        FrequencyCapping frequency_capping = themeDropWidget.getFrequency_capping();
        FrequencyCapping frequencyCappingRedact = frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null;
        ThemeConfig theme_config = themeDropWidget.getTheme_config();
        return ThemeDropWidget.a(themeDropWidget, themeRedact, analyticsRedact, accessibilityRedact, popupInfoRedact, frequencyCappingRedact, theme_config != null ? ThemeConfig.ADAPTER.redact(theme_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ThemeDropWidget themeDropWidget = (ThemeDropWidget) obj;
        reverseProtoWriter.writeBytes(themeDropWidget.unknownFields());
        if (themeDropWidget.getTheme_config() != null) {
            ThemeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 16, themeDropWidget.getTheme_config());
        }
        if (!Float.valueOf(themeDropWidget.getAsset_height()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 15, Float.valueOf(themeDropWidget.getAsset_height()));
        }
        if (!Intrinsics.e(themeDropWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, themeDropWidget.getWidget_id());
        }
        if (themeDropWidget.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 13, themeDropWidget.getFrequency_capping());
        }
        if (!Intrinsics.e(themeDropWidget.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, themeDropWidget.getEntity_type());
        }
        if (!Intrinsics.e(themeDropWidget.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, themeDropWidget.getEntity_id());
        }
        if (!Intrinsics.e(themeDropWidget.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, themeDropWidget.getLottie_url());
        }
        if (themeDropWidget.getPopup_info() != null) {
            ThemeDropWidget.PopupInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 9, themeDropWidget.getPopup_info());
        }
        if (themeDropWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 8, themeDropWidget.getAccessibility());
        }
        if (themeDropWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, themeDropWidget.getAnalytics());
        }
        if (themeDropWidget.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 6, themeDropWidget.getWidget_theme());
        }
        if (!Intrinsics.e(themeDropWidget.getTheme_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, themeDropWidget.getTheme_id());
        }
        if (themeDropWidget.getAuto_apply()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(themeDropWidget.getAuto_apply()));
        }
        if (!Intrinsics.e(themeDropWidget.getFooter_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, themeDropWidget.getFooter_image());
        }
        if (!Intrinsics.e(themeDropWidget.getAccount_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, themeDropWidget.getAccount_icon());
        }
        if (Intrinsics.e(themeDropWidget.getBackground_image(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, themeDropWidget.getBackground_image());
    }
}
