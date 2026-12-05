package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        Layout.Theme.ThemeInfo.ThemeType themeTypeDecode = Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_INVALID.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        boolean zBooleanValue = false;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        float fFloatValue = 0.0f;
        BackgroundDetails backgroundDetailsDecode = null;
        FrequencyCapping frequencyCappingDecode = null;
        BottomBar.ThemeConfig themeConfigDecode = null;
        while (true) {
            Layout.Theme.ThemeInfo.ThemeType themeType = themeTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BackgroundElement(backgroundDetailsDecode, zBooleanValue, strDecode, strDecode2, fFloatValue, arrayList, strDecode3, themeType, strDecode4, strDecode5, frequencyCappingDecode, strDecode6, themeConfigDecode, ctaDecode, analyticsDecode, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    backgroundDetailsDecode = BackgroundDetails.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 2:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    themeTypeDecode = themeType;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 5:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    themeTypeDecode = themeType;
                    break;
                case 6:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    themeTypeDecode = themeType;
                    backgroundDetailsDecode = backgroundDetailsDecode;
                    frequencyCappingDecode = frequencyCappingDecode;
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 8:
                    try {
                        themeTypeDecode = Layout.Theme.ThemeInfo.ThemeType.ADAPTER.decode(protoReader);
                        arrayList2 = arrayList2;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        themeTypeDecode = themeType;
                        backgroundDetailsDecode = backgroundDetailsDecode;
                        frequencyCappingDecode = frequencyCappingDecode;
                    }
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 10:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 11:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 12:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 13:
                    themeConfigDecode = BottomBar.ThemeConfig.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 14:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 15:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    themeTypeDecode = themeType;
                    break;
                case 16:
                    arrayList2.add(RiveEventAction.ADAPTER.decode(protoReader));
                    themeTypeDecode = themeType;
                    backgroundDetailsDecode = backgroundDetailsDecode;
                    frequencyCappingDecode = frequencyCappingDecode;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    themeTypeDecode = themeType;
                    backgroundDetailsDecode = backgroundDetailsDecode;
                    frequencyCappingDecode = frequencyCappingDecode;
                    break;
            }
            arrayList2 = arrayList2;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BackgroundElement backgroundElement = (BackgroundElement) obj;
        reverseProtoWriter.writeBytes(backgroundElement.unknownFields());
        RiveEventAction.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 16, backgroundElement.getRive_event_actions());
        if (backgroundElement.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 15, backgroundElement.getAnalytics());
        }
        if (backgroundElement.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 14, backgroundElement.getAction());
        }
        if (backgroundElement.getTheme_config() != null) {
            BottomBar.ThemeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 13, backgroundElement.getTheme_config());
        }
        if (!Intrinsics.e(backgroundElement.getItem_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, backgroundElement.getItem_id());
        }
        if (backgroundElement.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 11, backgroundElement.getFrequency_capping());
        }
        if (!Intrinsics.e(backgroundElement.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, backgroundElement.getEntity_type());
        }
        if (!Intrinsics.e(backgroundElement.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, backgroundElement.getEntity_id());
        }
        if (!Intrinsics.e(backgroundElement.getTheme(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            Layout.Theme.ThemeInfo.ThemeType.ADAPTER.encodeWithTag(reverseProtoWriter, 8, backgroundElement.getTheme());
        }
        if (!Intrinsics.e(backgroundElement.getChild_widget_direction(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, backgroundElement.getChild_widget_direction());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 6, backgroundElement.getWidget_ids());
        if (!Float.valueOf(backgroundElement.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(backgroundElement.getAspect_ratio()));
        }
        if (!Intrinsics.e(backgroundElement.getId(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, backgroundElement.getId());
        }
        if (!Intrinsics.e(backgroundElement.getAccount_icon(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, backgroundElement.getAccount_icon());
        }
        if (backgroundElement.getShow_bottom_rounded_corners()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(backgroundElement.getShow_bottom_rounded_corners()));
        }
        if (backgroundElement.getBackground() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 1, backgroundElement.getBackground());
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BackgroundElement backgroundElement = (BackgroundElement) obj;
        int iE = backgroundElement.unknownFields().e();
        if (backgroundElement.getBackground() != null) {
            iE += BackgroundDetails.ADAPTER.encodedSizeWithTag(1, backgroundElement.getBackground());
        }
        if (backgroundElement.getShow_bottom_rounded_corners()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(backgroundElement.getShow_bottom_rounded_corners()));
        }
        if (!Intrinsics.e(backgroundElement.getAccount_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, backgroundElement.getAccount_icon());
        }
        if (!Intrinsics.e(backgroundElement.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, backgroundElement.getId());
        }
        if (!Float.valueOf(backgroundElement.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(backgroundElement.getAspect_ratio()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(6, backgroundElement.getWidget_ids()) + iE;
        if (!Intrinsics.e(backgroundElement.getChild_widget_direction(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(7, backgroundElement.getChild_widget_direction());
        }
        if (!Intrinsics.e(backgroundElement.getTheme(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += Layout.Theme.ThemeInfo.ThemeType.ADAPTER.encodedSizeWithTag(8, backgroundElement.getTheme());
        }
        if (!Intrinsics.e(backgroundElement.getEntity_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(9, backgroundElement.getEntity_id());
        }
        if (!Intrinsics.e(backgroundElement.getEntity_type(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(10, backgroundElement.getEntity_type());
        }
        if (backgroundElement.getFrequency_capping() != null) {
            iEncodedSizeWithTag += FrequencyCapping.ADAPTER.encodedSizeWithTag(11, backgroundElement.getFrequency_capping());
        }
        if (!Intrinsics.e(backgroundElement.getItem_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(12, backgroundElement.getItem_id());
        }
        if (backgroundElement.getTheme_config() != null) {
            iEncodedSizeWithTag += BottomBar.ThemeConfig.ADAPTER.encodedSizeWithTag(13, backgroundElement.getTheme_config());
        }
        if (backgroundElement.getAction() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(14, backgroundElement.getAction());
        }
        if (backgroundElement.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(15, backgroundElement.getAnalytics());
        }
        return RiveEventAction.ADAPTER.asRepeated().encodedSizeWithTag(16, backgroundElement.getRive_event_actions()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BackgroundElement backgroundElement = (BackgroundElement) obj;
        BackgroundDetails background = backgroundElement.getBackground();
        BackgroundDetails backgroundDetailsRedact = background != null ? BackgroundDetails.ADAPTER.redact(background) : null;
        FrequencyCapping frequency_capping = backgroundElement.getFrequency_capping();
        FrequencyCapping frequencyCappingRedact = frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null;
        BottomBar.ThemeConfig theme_config = backgroundElement.getTheme_config();
        BottomBar.ThemeConfig themeConfigRedact = theme_config != null ? BottomBar.ThemeConfig.ADAPTER.redact(theme_config) : null;
        Cta action = backgroundElement.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        Analytics analytics = backgroundElement.getAnalytics();
        return BackgroundElement.a(backgroundElement, backgroundDetailsRedact, frequencyCappingRedact, themeConfigRedact, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, Internal.m256redactElements(backgroundElement.getRive_event_actions(), RiveEventAction.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BackgroundElement backgroundElement = (BackgroundElement) obj;
        if (backgroundElement.getBackground() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(protoWriter, 1, backgroundElement.getBackground());
        }
        if (backgroundElement.getShow_bottom_rounded_corners()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(backgroundElement.getShow_bottom_rounded_corners()));
        }
        if (!Intrinsics.e(backgroundElement.getAccount_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, backgroundElement.getAccount_icon());
        }
        if (!Intrinsics.e(backgroundElement.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, backgroundElement.getId());
        }
        if (!Float.valueOf(backgroundElement.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(backgroundElement.getAspect_ratio()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, backgroundElement.getWidget_ids());
        if (!Intrinsics.e(backgroundElement.getChild_widget_direction(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 7, backgroundElement.getChild_widget_direction());
        }
        if (!Intrinsics.e(backgroundElement.getTheme(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            Layout.Theme.ThemeInfo.ThemeType.ADAPTER.encodeWithTag(protoWriter, 8, backgroundElement.getTheme());
        }
        if (!Intrinsics.e(backgroundElement.getEntity_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 9, backgroundElement.getEntity_id());
        }
        if (!Intrinsics.e(backgroundElement.getEntity_type(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 10, backgroundElement.getEntity_type());
        }
        if (backgroundElement.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 11, backgroundElement.getFrequency_capping());
        }
        if (!Intrinsics.e(backgroundElement.getItem_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 12, backgroundElement.getItem_id());
        }
        if (backgroundElement.getTheme_config() != null) {
            BottomBar.ThemeConfig.ADAPTER.encodeWithTag(protoWriter, 13, backgroundElement.getTheme_config());
        }
        if (backgroundElement.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 14, backgroundElement.getAction());
        }
        if (backgroundElement.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 15, backgroundElement.getAnalytics());
        }
        RiveEventAction.ADAPTER.asRepeated().encodeWithTag(protoWriter, 16, backgroundElement.getRive_event_actions());
        protoWriter.writeBytes(backgroundElement.unknownFields());
    }
}
