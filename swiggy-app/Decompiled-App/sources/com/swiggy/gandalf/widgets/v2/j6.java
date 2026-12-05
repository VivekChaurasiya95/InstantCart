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
public final class j6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        EventTriggerCtaType eventTriggerCtaTypeDecode = EventTriggerCtaType.EVENT_TRIGGER_CTA_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        LinearGradient linearGradientDecode = null;
        LinearGradient linearGradientDecode2 = null;
        Analytics analyticsDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        while (true) {
            EventTriggerCtaType eventTriggerCtaType = eventTriggerCtaTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EventTriggerCtaConfig(strDecode8, strDecode9, strDecode, linearGradientDecode, strDecode2, strDecode3, linearGradientDecode2, eventTriggerCtaType, strDecode4, strDecode5, strDecode6, strDecode7, zBooleanValue, analyticsDecode, zBooleanValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 2:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 4:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 7:
                    linearGradientDecode2 = LinearGradient.ADAPTER.decode(protoReader);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 8:
                    try {
                        eventTriggerCtaTypeDecode = EventTriggerCtaType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        eventTriggerCtaTypeDecode = eventTriggerCtaType;
                        strDecode8 = strDecode8;
                        strDecode9 = strDecode9;
                        strDecode = strDecode;
                    }
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 10:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 11:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 12:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 13:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 14:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                case 15:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    eventTriggerCtaTypeDecode = eventTriggerCtaType;
                    strDecode8 = strDecode8;
                    strDecode9 = strDecode9;
                    strDecode = strDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EventTriggerCtaConfig eventTriggerCtaConfig = (EventTriggerCtaConfig) obj;
        if (!Intrinsics.e(eventTriggerCtaConfig.getCta_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, eventTriggerCtaConfig.getCta_text());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getCta_text_color_token(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, eventTriggerCtaConfig.getCta_text_color_token());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getDrag_icon_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, eventTriggerCtaConfig.getDrag_icon_image_id());
        }
        if (eventTriggerCtaConfig.getCta_bg_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 4, eventTriggerCtaConfig.getCta_bg_gradient());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, eventTriggerCtaConfig.getSub_text());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getSub_text_color_token(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, eventTriggerCtaConfig.getSub_text_color_token());
        }
        if (eventTriggerCtaConfig.getWidget_bg_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 7, eventTriggerCtaConfig.getWidget_bg_gradient());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getCta_type(), EventTriggerCtaType.EVENT_TRIGGER_CTA_TYPE_INVALID.INSTANCE)) {
            EventTriggerCtaType.ADAPTER.encodeWithTag(protoWriter, 8, eventTriggerCtaConfig.getCta_type());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getDeeplink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, eventTriggerCtaConfig.getDeeplink());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getEvent_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, eventTriggerCtaConfig.getEvent_name());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getAdjoining_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, eventTriggerCtaConfig.getAdjoining_text());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getAdjoining_text_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, eventTriggerCtaConfig.getAdjoining_text_icon());
        }
        if (eventTriggerCtaConfig.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 13, Boolean.valueOf(eventTriggerCtaConfig.getShow_separator()));
        }
        if (eventTriggerCtaConfig.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 14, eventTriggerCtaConfig.getAnalytics());
        }
        if (eventTriggerCtaConfig.getIs_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, Boolean.valueOf(eventTriggerCtaConfig.getIs_disabled()));
        }
        protoWriter.writeBytes(eventTriggerCtaConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EventTriggerCtaConfig eventTriggerCtaConfig = (EventTriggerCtaConfig) obj;
        int iE = eventTriggerCtaConfig.unknownFields().e();
        if (!Intrinsics.e(eventTriggerCtaConfig.getCta_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, eventTriggerCtaConfig.getCta_text());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getCta_text_color_token(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, eventTriggerCtaConfig.getCta_text_color_token());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getDrag_icon_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, eventTriggerCtaConfig.getDrag_icon_image_id());
        }
        if (eventTriggerCtaConfig.getCta_bg_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(4, eventTriggerCtaConfig.getCta_bg_gradient());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, eventTriggerCtaConfig.getSub_text());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getSub_text_color_token(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, eventTriggerCtaConfig.getSub_text_color_token());
        }
        if (eventTriggerCtaConfig.getWidget_bg_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(7, eventTriggerCtaConfig.getWidget_bg_gradient());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getCta_type(), EventTriggerCtaType.EVENT_TRIGGER_CTA_TYPE_INVALID.INSTANCE)) {
            iE += EventTriggerCtaType.ADAPTER.encodedSizeWithTag(8, eventTriggerCtaConfig.getCta_type());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getDeeplink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, eventTriggerCtaConfig.getDeeplink());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getEvent_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, eventTriggerCtaConfig.getEvent_name());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getAdjoining_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, eventTriggerCtaConfig.getAdjoining_text());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getAdjoining_text_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, eventTriggerCtaConfig.getAdjoining_text_icon());
        }
        if (eventTriggerCtaConfig.getShow_separator()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(13, Boolean.valueOf(eventTriggerCtaConfig.getShow_separator()));
        }
        if (eventTriggerCtaConfig.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(14, eventTriggerCtaConfig.getAnalytics());
        }
        return eventTriggerCtaConfig.getIs_disabled() ? ProtoAdapter.BOOL.encodedSizeWithTag(15, Boolean.valueOf(eventTriggerCtaConfig.getIs_disabled())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EventTriggerCtaConfig eventTriggerCtaConfig = (EventTriggerCtaConfig) obj;
        LinearGradient cta_bg_gradient = eventTriggerCtaConfig.getCta_bg_gradient();
        LinearGradient linearGradientRedact = cta_bg_gradient != null ? LinearGradient.ADAPTER.redact(cta_bg_gradient) : null;
        LinearGradient widget_bg_gradient = eventTriggerCtaConfig.getWidget_bg_gradient();
        LinearGradient linearGradientRedact2 = widget_bg_gradient != null ? LinearGradient.ADAPTER.redact(widget_bg_gradient) : null;
        Analytics analytics = eventTriggerCtaConfig.getAnalytics();
        return EventTriggerCtaConfig.a(eventTriggerCtaConfig, linearGradientRedact, linearGradientRedact2, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EventTriggerCtaConfig eventTriggerCtaConfig = (EventTriggerCtaConfig) obj;
        reverseProtoWriter.writeBytes(eventTriggerCtaConfig.unknownFields());
        if (eventTriggerCtaConfig.getIs_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 15, Boolean.valueOf(eventTriggerCtaConfig.getIs_disabled()));
        }
        if (eventTriggerCtaConfig.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 14, eventTriggerCtaConfig.getAnalytics());
        }
        if (eventTriggerCtaConfig.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 13, Boolean.valueOf(eventTriggerCtaConfig.getShow_separator()));
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getAdjoining_text_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, eventTriggerCtaConfig.getAdjoining_text_icon());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getAdjoining_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, eventTriggerCtaConfig.getAdjoining_text());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getEvent_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, eventTriggerCtaConfig.getEvent_name());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getDeeplink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, eventTriggerCtaConfig.getDeeplink());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getCta_type(), EventTriggerCtaType.EVENT_TRIGGER_CTA_TYPE_INVALID.INSTANCE)) {
            EventTriggerCtaType.ADAPTER.encodeWithTag(reverseProtoWriter, 8, eventTriggerCtaConfig.getCta_type());
        }
        if (eventTriggerCtaConfig.getWidget_bg_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 7, eventTriggerCtaConfig.getWidget_bg_gradient());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getSub_text_color_token(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, eventTriggerCtaConfig.getSub_text_color_token());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, eventTriggerCtaConfig.getSub_text());
        }
        if (eventTriggerCtaConfig.getCta_bg_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 4, eventTriggerCtaConfig.getCta_bg_gradient());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getDrag_icon_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, eventTriggerCtaConfig.getDrag_icon_image_id());
        }
        if (!Intrinsics.e(eventTriggerCtaConfig.getCta_text_color_token(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, eventTriggerCtaConfig.getCta_text_color_token());
        }
        if (Intrinsics.e(eventTriggerCtaConfig.getCta_text(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, eventTriggerCtaConfig.getCta_text());
    }
}
