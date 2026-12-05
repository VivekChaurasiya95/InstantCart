package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class mi extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Engagement engagementDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        long jLongValue = 0;
        boolean zBooleanValue = false;
        Cta ctaDecode = null;
        DismissButton dismissButtonDecode = null;
        RichText richTextDecode = null;
        FrequencyCappingInfo frequencyCappingInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PostOrderReminderWidget(engagementDecode, ctaDecode, dismissButtonDecode, richTextDecode, strDecode, strDecode2, strDecode3, jLongValue, frequencyCappingInfoDecode, zBooleanValue, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    engagementDecode = Engagement.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    dismissButtonDecode = DismissButton.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    richTextDecode = RichText.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 9:
                    frequencyCappingInfoDecode = FrequencyCappingInfo.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 11:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PostOrderReminderWidget postOrderReminderWidget = (PostOrderReminderWidget) obj;
        if (postOrderReminderWidget.getEngagement() != null) {
            Engagement.ADAPTER.encodeWithTag(protoWriter, 1, postOrderReminderWidget.getEngagement());
        }
        if (postOrderReminderWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, postOrderReminderWidget.getAction());
        }
        if (postOrderReminderWidget.getDismiss_button() != null) {
            DismissButton.ADAPTER.encodeWithTag(protoWriter, 3, postOrderReminderWidget.getDismiss_button());
        }
        if (postOrderReminderWidget.getText_info() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 4, postOrderReminderWidget.getText_info());
        }
        if (!Intrinsics.e(postOrderReminderWidget.getTimer_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, postOrderReminderWidget.getTimer_text_color());
        }
        if (!Intrinsics.e(postOrderReminderWidget.getBackground_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, postOrderReminderWidget.getBackground_image_id());
        }
        if (!Intrinsics.e(postOrderReminderWidget.getProduct_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, postOrderReminderWidget.getProduct_image_id());
        }
        if (postOrderReminderWidget.getExpires_in() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 8, Long.valueOf(postOrderReminderWidget.getExpires_in()));
        }
        if (postOrderReminderWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 9, postOrderReminderWidget.getFrequency_capping_info());
        }
        if (postOrderReminderWidget.getIs_timer_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(postOrderReminderWidget.getIs_timer_enabled()));
        }
        if (!Intrinsics.e(postOrderReminderWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, postOrderReminderWidget.getWidget_id());
        }
        protoWriter.writeBytes(postOrderReminderWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PostOrderReminderWidget postOrderReminderWidget = (PostOrderReminderWidget) obj;
        int iE = postOrderReminderWidget.unknownFields().e();
        if (postOrderReminderWidget.getEngagement() != null) {
            iE += Engagement.ADAPTER.encodedSizeWithTag(1, postOrderReminderWidget.getEngagement());
        }
        if (postOrderReminderWidget.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(2, postOrderReminderWidget.getAction());
        }
        if (postOrderReminderWidget.getDismiss_button() != null) {
            iE += DismissButton.ADAPTER.encodedSizeWithTag(3, postOrderReminderWidget.getDismiss_button());
        }
        if (postOrderReminderWidget.getText_info() != null) {
            iE += RichText.ADAPTER.encodedSizeWithTag(4, postOrderReminderWidget.getText_info());
        }
        if (!Intrinsics.e(postOrderReminderWidget.getTimer_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, postOrderReminderWidget.getTimer_text_color());
        }
        if (!Intrinsics.e(postOrderReminderWidget.getBackground_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, postOrderReminderWidget.getBackground_image_id());
        }
        if (!Intrinsics.e(postOrderReminderWidget.getProduct_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, postOrderReminderWidget.getProduct_image_id());
        }
        if (postOrderReminderWidget.getExpires_in() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(8, Long.valueOf(postOrderReminderWidget.getExpires_in()));
        }
        if (postOrderReminderWidget.getFrequency_capping_info() != null) {
            iE += FrequencyCappingInfo.ADAPTER.encodedSizeWithTag(9, postOrderReminderWidget.getFrequency_capping_info());
        }
        if (postOrderReminderWidget.getIs_timer_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(postOrderReminderWidget.getIs_timer_enabled()));
        }
        return !Intrinsics.e(postOrderReminderWidget.getWidget_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(11, postOrderReminderWidget.getWidget_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PostOrderReminderWidget postOrderReminderWidget = (PostOrderReminderWidget) obj;
        Engagement engagement = postOrderReminderWidget.getEngagement();
        Engagement engagementRedact = engagement != null ? Engagement.ADAPTER.redact(engagement) : null;
        Cta action = postOrderReminderWidget.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        DismissButton dismiss_button = postOrderReminderWidget.getDismiss_button();
        DismissButton dismissButtonRedact = dismiss_button != null ? DismissButton.ADAPTER.redact(dismiss_button) : null;
        RichText text_info = postOrderReminderWidget.getText_info();
        RichText richTextRedact = text_info != null ? RichText.ADAPTER.redact(text_info) : null;
        FrequencyCappingInfo frequency_capping_info = postOrderReminderWidget.getFrequency_capping_info();
        return PostOrderReminderWidget.a(postOrderReminderWidget, engagementRedact, ctaRedact, dismissButtonRedact, richTextRedact, frequency_capping_info != null ? FrequencyCappingInfo.ADAPTER.redact(frequency_capping_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PostOrderReminderWidget postOrderReminderWidget = (PostOrderReminderWidget) obj;
        reverseProtoWriter.writeBytes(postOrderReminderWidget.unknownFields());
        if (!Intrinsics.e(postOrderReminderWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, postOrderReminderWidget.getWidget_id());
        }
        if (postOrderReminderWidget.getIs_timer_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(postOrderReminderWidget.getIs_timer_enabled()));
        }
        if (postOrderReminderWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 9, postOrderReminderWidget.getFrequency_capping_info());
        }
        if (postOrderReminderWidget.getExpires_in() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 8, Long.valueOf(postOrderReminderWidget.getExpires_in()));
        }
        if (!Intrinsics.e(postOrderReminderWidget.getProduct_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, postOrderReminderWidget.getProduct_image_id());
        }
        if (!Intrinsics.e(postOrderReminderWidget.getBackground_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, postOrderReminderWidget.getBackground_image_id());
        }
        if (!Intrinsics.e(postOrderReminderWidget.getTimer_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, postOrderReminderWidget.getTimer_text_color());
        }
        if (postOrderReminderWidget.getText_info() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 4, postOrderReminderWidget.getText_info());
        }
        if (postOrderReminderWidget.getDismiss_button() != null) {
            DismissButton.ADAPTER.encodeWithTag(reverseProtoWriter, 3, postOrderReminderWidget.getDismiss_button());
        }
        if (postOrderReminderWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, postOrderReminderWidget.getAction());
        }
        if (postOrderReminderWidget.getEngagement() != null) {
            Engagement.ADAPTER.encodeWithTag(reverseProtoWriter, 1, postOrderReminderWidget.getEngagement());
        }
    }
}
