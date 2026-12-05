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
public final class bk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeType creativeTypeDecode = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        FrequencyCappingInfo frequencyCappingInfoDecode = null;
        Analytics analyticsDecode = null;
        OfferTimerTextInfo offerTimerTextInfoDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        long jLongValue = 0;
        boolean zBooleanValue = false;
        Engagement engagementDecode = null;
        Cta ctaDecode = null;
        DismissButton dismissButtonDecode = null;
        RichText richTextDecode = null;
        while (true) {
            CreativeType creativeType = creativeTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReminderWidget(engagementDecode, ctaDecode, strDecode, dismissButtonDecode, richTextDecode, strDecode2, creativeType, jLongValue, frequencyCappingInfoDecode, zBooleanValue, strDecode3, analyticsDecode, offerTimerTextInfoDecode, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    engagementDecode = Engagement.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 2:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 4:
                    dismissButtonDecode = DismissButton.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 5:
                    richTextDecode = RichText.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 7:
                    try {
                        creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        creativeTypeDecode = creativeType;
                        engagementDecode = engagementDecode;
                        ctaDecode = ctaDecode;
                        dismissButtonDecode = dismissButtonDecode;
                    }
                    break;
                case 8:
                    creativeTypeDecode = creativeType;
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 9:
                    frequencyCappingInfoDecode = FrequencyCappingInfo.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 10:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    creativeTypeDecode = creativeType;
                    break;
                case 11:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 12:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 13:
                    offerTimerTextInfoDecode = OfferTimerTextInfo.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 14:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    creativeTypeDecode = creativeType;
                    engagementDecode = engagementDecode;
                    ctaDecode = ctaDecode;
                    dismissButtonDecode = dismissButtonDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReminderWidget reminderWidget = (ReminderWidget) obj;
        if (reminderWidget.getEngagement() != null) {
            Engagement.ADAPTER.encodeWithTag(protoWriter, 1, reminderWidget.getEngagement());
        }
        if (reminderWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, reminderWidget.getAction());
        }
        if (!Intrinsics.e(reminderWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, reminderWidget.getBackground_color());
        }
        if (reminderWidget.getDismiss_button() != null) {
            DismissButton.ADAPTER.encodeWithTag(protoWriter, 4, reminderWidget.getDismiss_button());
        }
        if (reminderWidget.getText_info() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 5, reminderWidget.getText_info());
        }
        if (!Intrinsics.e(reminderWidget.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, reminderWidget.getCreative_id());
        }
        if (!Intrinsics.e(reminderWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 7, reminderWidget.getCreative_type());
        }
        if (reminderWidget.getExpires_in() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 8, Long.valueOf(reminderWidget.getExpires_in()));
        }
        if (reminderWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 9, reminderWidget.getFrequency_capping_info());
        }
        if (reminderWidget.getIs_timer_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(reminderWidget.getIs_timer_enabled()));
        }
        if (!Intrinsics.e(reminderWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, reminderWidget.getWidget_id());
        }
        if (reminderWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 12, reminderWidget.getAnalytics());
        }
        if (reminderWidget.getOffer_timer_text_info() != null) {
            OfferTimerTextInfo.ADAPTER.encodeWithTag(protoWriter, 13, reminderWidget.getOffer_timer_text_info());
        }
        if (!Intrinsics.e(reminderWidget.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, reminderWidget.getBorder_color());
        }
        protoWriter.writeBytes(reminderWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReminderWidget reminderWidget = (ReminderWidget) obj;
        int iE = reminderWidget.unknownFields().e();
        if (reminderWidget.getEngagement() != null) {
            iE += Engagement.ADAPTER.encodedSizeWithTag(1, reminderWidget.getEngagement());
        }
        if (reminderWidget.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(2, reminderWidget.getAction());
        }
        if (!Intrinsics.e(reminderWidget.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, reminderWidget.getBackground_color());
        }
        if (reminderWidget.getDismiss_button() != null) {
            iE += DismissButton.ADAPTER.encodedSizeWithTag(4, reminderWidget.getDismiss_button());
        }
        if (reminderWidget.getText_info() != null) {
            iE += RichText.ADAPTER.encodedSizeWithTag(5, reminderWidget.getText_info());
        }
        if (!Intrinsics.e(reminderWidget.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, reminderWidget.getCreative_id());
        }
        if (!Intrinsics.e(reminderWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(7, reminderWidget.getCreative_type());
        }
        if (reminderWidget.getExpires_in() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(8, Long.valueOf(reminderWidget.getExpires_in()));
        }
        if (reminderWidget.getFrequency_capping_info() != null) {
            iE += FrequencyCappingInfo.ADAPTER.encodedSizeWithTag(9, reminderWidget.getFrequency_capping_info());
        }
        if (reminderWidget.getIs_timer_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(reminderWidget.getIs_timer_enabled()));
        }
        if (!Intrinsics.e(reminderWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, reminderWidget.getWidget_id());
        }
        if (reminderWidget.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(12, reminderWidget.getAnalytics());
        }
        if (reminderWidget.getOffer_timer_text_info() != null) {
            iE += OfferTimerTextInfo.ADAPTER.encodedSizeWithTag(13, reminderWidget.getOffer_timer_text_info());
        }
        return !Intrinsics.e(reminderWidget.getBorder_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(14, reminderWidget.getBorder_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReminderWidget reminderWidget = (ReminderWidget) obj;
        Engagement engagement = reminderWidget.getEngagement();
        Engagement engagementRedact = engagement != null ? Engagement.ADAPTER.redact(engagement) : null;
        Cta action = reminderWidget.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        DismissButton dismiss_button = reminderWidget.getDismiss_button();
        DismissButton dismissButtonRedact = dismiss_button != null ? DismissButton.ADAPTER.redact(dismiss_button) : null;
        RichText text_info = reminderWidget.getText_info();
        RichText richTextRedact = text_info != null ? RichText.ADAPTER.redact(text_info) : null;
        FrequencyCappingInfo frequency_capping_info = reminderWidget.getFrequency_capping_info();
        FrequencyCappingInfo frequencyCappingInfoRedact = frequency_capping_info != null ? FrequencyCappingInfo.ADAPTER.redact(frequency_capping_info) : null;
        Analytics analytics = reminderWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        OfferTimerTextInfo offer_timer_text_info = reminderWidget.getOffer_timer_text_info();
        return ReminderWidget.a(reminderWidget, engagementRedact, ctaRedact, dismissButtonRedact, richTextRedact, frequencyCappingInfoRedact, analyticsRedact, offer_timer_text_info != null ? OfferTimerTextInfo.ADAPTER.redact(offer_timer_text_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReminderWidget reminderWidget = (ReminderWidget) obj;
        reverseProtoWriter.writeBytes(reminderWidget.unknownFields());
        if (!Intrinsics.e(reminderWidget.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, reminderWidget.getBorder_color());
        }
        if (reminderWidget.getOffer_timer_text_info() != null) {
            OfferTimerTextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 13, reminderWidget.getOffer_timer_text_info());
        }
        if (reminderWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 12, reminderWidget.getAnalytics());
        }
        if (!Intrinsics.e(reminderWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, reminderWidget.getWidget_id());
        }
        if (reminderWidget.getIs_timer_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(reminderWidget.getIs_timer_enabled()));
        }
        if (reminderWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 9, reminderWidget.getFrequency_capping_info());
        }
        if (reminderWidget.getExpires_in() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 8, Long.valueOf(reminderWidget.getExpires_in()));
        }
        if (!Intrinsics.e(reminderWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, reminderWidget.getCreative_type());
        }
        if (!Intrinsics.e(reminderWidget.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, reminderWidget.getCreative_id());
        }
        if (reminderWidget.getText_info() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 5, reminderWidget.getText_info());
        }
        if (reminderWidget.getDismiss_button() != null) {
            DismissButton.ADAPTER.encodeWithTag(reverseProtoWriter, 4, reminderWidget.getDismiss_button());
        }
        if (!Intrinsics.e(reminderWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, reminderWidget.getBackground_color());
        }
        if (reminderWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, reminderWidget.getAction());
        }
        if (reminderWidget.getEngagement() != null) {
            Engagement.ADAPTER.encodeWithTag(reverseProtoWriter, 1, reminderWidget.getEngagement());
        }
    }
}
