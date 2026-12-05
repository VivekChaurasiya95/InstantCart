package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class zq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        WelcomeWidget.TextStyle textStyleDecode = null;
        WelcomeWidget.TextStyle textStyleDecode2 = null;
        WelcomeWidget.Timer timerDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        Cta ctaDecode = null;
        Cta ctaDecode2 = null;
        FrequencyCappingInfo frequencyCappingInfoDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new WelcomeWidget(strDecode, strDecode4, textStyleDecode, textStyleDecode2, timerDecode, strDecode2, accessibilityDecode, strDecode3, ctaDecode, ctaDecode2, frequencyCappingInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    textStyleDecode = WelcomeWidget.TextStyle.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    textStyleDecode2 = WelcomeWidget.TextStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    timerDecode = WelcomeWidget.Timer.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    frequencyCappingInfoDecode = FrequencyCappingInfo.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        WelcomeWidget welcomeWidget = (WelcomeWidget) obj;
        if (!Intrinsics.e(welcomeWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, welcomeWidget.getWidget_id());
        }
        if (!Intrinsics.e(welcomeWidget.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, welcomeWidget.getBanner_id());
        }
        if (welcomeWidget.getGreeting_text() != null) {
            WelcomeWidget.TextStyle.ADAPTER.encodeWithTag(protoWriter, 3, welcomeWidget.getGreeting_text());
        }
        if (welcomeWidget.getMain_text() != null) {
            WelcomeWidget.TextStyle.ADAPTER.encodeWithTag(protoWriter, 4, welcomeWidget.getMain_text());
        }
        if (welcomeWidget.getTimer() != null) {
            WelcomeWidget.Timer.ADAPTER.encodeWithTag(protoWriter, 5, welcomeWidget.getTimer());
        }
        if (!Intrinsics.e(welcomeWidget.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, welcomeWidget.getImage_id());
        }
        if (welcomeWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 7, welcomeWidget.getAccessibility());
        }
        if (!Intrinsics.e(welcomeWidget.getCta_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, welcomeWidget.getCta_image());
        }
        if (welcomeWidget.getText_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 9, welcomeWidget.getText_cta());
        }
        if (welcomeWidget.getBottom_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 10, welcomeWidget.getBottom_cta());
        }
        if (welcomeWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 11, welcomeWidget.getFrequency_capping_info());
        }
        protoWriter.writeBytes(welcomeWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        WelcomeWidget welcomeWidget = (WelcomeWidget) obj;
        int iE = welcomeWidget.unknownFields().e();
        if (!Intrinsics.e(welcomeWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, welcomeWidget.getWidget_id());
        }
        if (!Intrinsics.e(welcomeWidget.getBanner_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, welcomeWidget.getBanner_id());
        }
        if (welcomeWidget.getGreeting_text() != null) {
            iE += WelcomeWidget.TextStyle.ADAPTER.encodedSizeWithTag(3, welcomeWidget.getGreeting_text());
        }
        if (welcomeWidget.getMain_text() != null) {
            iE += WelcomeWidget.TextStyle.ADAPTER.encodedSizeWithTag(4, welcomeWidget.getMain_text());
        }
        if (welcomeWidget.getTimer() != null) {
            iE += WelcomeWidget.Timer.ADAPTER.encodedSizeWithTag(5, welcomeWidget.getTimer());
        }
        if (!Intrinsics.e(welcomeWidget.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, welcomeWidget.getImage_id());
        }
        if (welcomeWidget.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(7, welcomeWidget.getAccessibility());
        }
        if (!Intrinsics.e(welcomeWidget.getCta_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, welcomeWidget.getCta_image());
        }
        if (welcomeWidget.getText_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(9, welcomeWidget.getText_cta());
        }
        if (welcomeWidget.getBottom_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(10, welcomeWidget.getBottom_cta());
        }
        return welcomeWidget.getFrequency_capping_info() != null ? FrequencyCappingInfo.ADAPTER.encodedSizeWithTag(11, welcomeWidget.getFrequency_capping_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        WelcomeWidget welcomeWidget = (WelcomeWidget) obj;
        WelcomeWidget.TextStyle greeting_text = welcomeWidget.getGreeting_text();
        WelcomeWidget.TextStyle textStyleRedact = greeting_text != null ? WelcomeWidget.TextStyle.ADAPTER.redact(greeting_text) : null;
        WelcomeWidget.TextStyle main_text = welcomeWidget.getMain_text();
        WelcomeWidget.TextStyle textStyleRedact2 = main_text != null ? WelcomeWidget.TextStyle.ADAPTER.redact(main_text) : null;
        WelcomeWidget.Timer timer = welcomeWidget.getTimer();
        WelcomeWidget.Timer timerRedact = timer != null ? WelcomeWidget.Timer.ADAPTER.redact(timer) : null;
        ImageInfoLayoutCard.Accessibility accessibility = welcomeWidget.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        Cta text_cta = welcomeWidget.getText_cta();
        Cta ctaRedact = text_cta != null ? Cta.ADAPTER.redact(text_cta) : null;
        Cta bottom_cta = welcomeWidget.getBottom_cta();
        Cta ctaRedact2 = bottom_cta != null ? Cta.ADAPTER.redact(bottom_cta) : null;
        FrequencyCappingInfo frequency_capping_info = welcomeWidget.getFrequency_capping_info();
        return WelcomeWidget.a(welcomeWidget, textStyleRedact, textStyleRedact2, timerRedact, accessibilityRedact, ctaRedact, ctaRedact2, frequency_capping_info != null ? FrequencyCappingInfo.ADAPTER.redact(frequency_capping_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        WelcomeWidget welcomeWidget = (WelcomeWidget) obj;
        reverseProtoWriter.writeBytes(welcomeWidget.unknownFields());
        if (welcomeWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 11, welcomeWidget.getFrequency_capping_info());
        }
        if (welcomeWidget.getBottom_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 10, welcomeWidget.getBottom_cta());
        }
        if (welcomeWidget.getText_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 9, welcomeWidget.getText_cta());
        }
        if (!Intrinsics.e(welcomeWidget.getCta_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, welcomeWidget.getCta_image());
        }
        if (welcomeWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 7, welcomeWidget.getAccessibility());
        }
        if (!Intrinsics.e(welcomeWidget.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, welcomeWidget.getImage_id());
        }
        if (welcomeWidget.getTimer() != null) {
            WelcomeWidget.Timer.ADAPTER.encodeWithTag(reverseProtoWriter, 5, welcomeWidget.getTimer());
        }
        if (welcomeWidget.getMain_text() != null) {
            WelcomeWidget.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, welcomeWidget.getMain_text());
        }
        if (welcomeWidget.getGreeting_text() != null) {
            WelcomeWidget.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, welcomeWidget.getGreeting_text());
        }
        if (!Intrinsics.e(welcomeWidget.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, welcomeWidget.getBanner_id());
        }
        if (Intrinsics.e(welcomeWidget.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, welcomeWidget.getWidget_id());
    }
}
