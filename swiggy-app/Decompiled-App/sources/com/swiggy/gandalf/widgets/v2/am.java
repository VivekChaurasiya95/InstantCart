package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import j$.time.Instant;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class am extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextBanner textBannerDecode = null;
        Instant instantDecode = null;
        DynamicWidget dynamicWidgetDecode = null;
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        boolean zBooleanValue = false;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        FrequencyCapping frequencyCappingDecode = null;
        Instant instantDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            TextBanner textBanner = textBannerDecode;
            if (iNextTag == -1) {
                return new SplashScreen(textBanner, iIntValue, iIntValue2, strDecode, strDecode2, frequencyCappingDecode, strDecode3, instantDecode2, instantDecode, dynamicWidgetDecode, analyticsDecode, zBooleanValue, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textBannerDecode = TextBanner.ADAPTER.decode(protoReader);
                    continue;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 3:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    instantDecode2 = ProtoAdapter.INSTANT.decode(protoReader);
                    break;
                case 9:
                    instantDecode = ProtoAdapter.INSTANT.decode(protoReader);
                    break;
                case 10:
                    dynamicWidgetDecode = DynamicWidget.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 12:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 13:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            textBannerDecode = textBanner;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SplashScreen splashScreen = (SplashScreen) obj;
        if (splashScreen.getText_info() != null) {
            TextBanner.ADAPTER.encodeWithTag(protoWriter, 1, splashScreen.getText_info());
        }
        if (splashScreen.getScreen_hold_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(splashScreen.getScreen_hold_time()));
        }
        if (splashScreen.getMax_views() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(splashScreen.getMax_views()));
        }
        if (!Intrinsics.e(splashScreen.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, splashScreen.getImage_id());
        }
        if (!Intrinsics.e(splashScreen.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, splashScreen.getId());
        }
        if (splashScreen.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 6, splashScreen.getFrequency_capping());
        }
        if (!Intrinsics.e(splashScreen.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, splashScreen.getEntity_type());
        }
        if (splashScreen.getStart_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 8, splashScreen.getStart_time());
        }
        if (splashScreen.getEnd_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 9, splashScreen.getEnd_time());
        }
        if (splashScreen.getDynamic_widget() != null) {
            DynamicWidget.ADAPTER.encodeWithTag(protoWriter, 10, splashScreen.getDynamic_widget());
        }
        if (splashScreen.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 11, splashScreen.getAnalytics());
        }
        if (splashScreen.getIs_manual_ads()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 12, Boolean.valueOf(splashScreen.getIs_manual_ads()));
        }
        if (splashScreen.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 13, splashScreen.getAction());
        }
        protoWriter.writeBytes(splashScreen.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SplashScreen splashScreen = (SplashScreen) obj;
        int iE = splashScreen.unknownFields().e();
        if (splashScreen.getText_info() != null) {
            iE += TextBanner.ADAPTER.encodedSizeWithTag(1, splashScreen.getText_info());
        }
        if (splashScreen.getScreen_hold_time() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(splashScreen.getScreen_hold_time()));
        }
        if (splashScreen.getMax_views() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(splashScreen.getMax_views()));
        }
        if (!Intrinsics.e(splashScreen.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, splashScreen.getImage_id());
        }
        if (!Intrinsics.e(splashScreen.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, splashScreen.getId());
        }
        if (splashScreen.getFrequency_capping() != null) {
            iE += FrequencyCapping.ADAPTER.encodedSizeWithTag(6, splashScreen.getFrequency_capping());
        }
        if (!Intrinsics.e(splashScreen.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, splashScreen.getEntity_type());
        }
        if (splashScreen.getStart_time() != null) {
            iE += ProtoAdapter.INSTANT.encodedSizeWithTag(8, splashScreen.getStart_time());
        }
        if (splashScreen.getEnd_time() != null) {
            iE += ProtoAdapter.INSTANT.encodedSizeWithTag(9, splashScreen.getEnd_time());
        }
        if (splashScreen.getDynamic_widget() != null) {
            iE += DynamicWidget.ADAPTER.encodedSizeWithTag(10, splashScreen.getDynamic_widget());
        }
        if (splashScreen.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(11, splashScreen.getAnalytics());
        }
        if (splashScreen.getIs_manual_ads()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(12, Boolean.valueOf(splashScreen.getIs_manual_ads()));
        }
        return splashScreen.getAction() != null ? Cta.ADAPTER.encodedSizeWithTag(13, splashScreen.getAction()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SplashScreen splashScreen = (SplashScreen) obj;
        TextBanner text_info = splashScreen.getText_info();
        TextBanner textBannerRedact = text_info != null ? TextBanner.ADAPTER.redact(text_info) : null;
        FrequencyCapping frequency_capping = splashScreen.getFrequency_capping();
        FrequencyCapping frequencyCappingRedact = frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null;
        Instant start_time = splashScreen.getStart_time();
        Instant instantRedact = start_time != null ? ProtoAdapter.INSTANT.redact(start_time) : null;
        Instant end_time = splashScreen.getEnd_time();
        Instant instantRedact2 = end_time != null ? ProtoAdapter.INSTANT.redact(end_time) : null;
        DynamicWidget dynamic_widget = splashScreen.getDynamic_widget();
        DynamicWidget dynamicWidgetRedact = dynamic_widget != null ? DynamicWidget.ADAPTER.redact(dynamic_widget) : null;
        Analytics analytics = splashScreen.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Cta action = splashScreen.getAction();
        return SplashScreen.a(splashScreen, textBannerRedact, frequencyCappingRedact, instantRedact, instantRedact2, dynamicWidgetRedact, analyticsRedact, action != null ? Cta.ADAPTER.redact(action) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SplashScreen splashScreen = (SplashScreen) obj;
        reverseProtoWriter.writeBytes(splashScreen.unknownFields());
        if (splashScreen.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 13, splashScreen.getAction());
        }
        if (splashScreen.getIs_manual_ads()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 12, Boolean.valueOf(splashScreen.getIs_manual_ads()));
        }
        if (splashScreen.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 11, splashScreen.getAnalytics());
        }
        if (splashScreen.getDynamic_widget() != null) {
            DynamicWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 10, splashScreen.getDynamic_widget());
        }
        if (splashScreen.getEnd_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 9, splashScreen.getEnd_time());
        }
        if (splashScreen.getStart_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 8, splashScreen.getStart_time());
        }
        if (!Intrinsics.e(splashScreen.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, splashScreen.getEntity_type());
        }
        if (splashScreen.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 6, splashScreen.getFrequency_capping());
        }
        if (!Intrinsics.e(splashScreen.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, splashScreen.getId());
        }
        if (!Intrinsics.e(splashScreen.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, splashScreen.getImage_id());
        }
        if (splashScreen.getMax_views() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(splashScreen.getMax_views()));
        }
        if (splashScreen.getScreen_hold_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(splashScreen.getScreen_hold_time()));
        }
        if (splashScreen.getText_info() != null) {
            TextBanner.ADAPTER.encodeWithTag(reverseProtoWriter, 1, splashScreen.getText_info());
        }
    }
}
