package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class aq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        StylizedText stylizedTextDecode = null;
        StylizedText stylizedTextDecode2 = null;
        StylizedText stylizedTextDecode3 = null;
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        boolean zBooleanValue = false;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackOrderOTPVerification.TrackOrderOTPItem(strDecode, stylizedTextDecode, stylizedTextDecode2, stylizedTextDecode3, strDecode3, strDecode4, analyticsDecode, ctaDecode, strDecode2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    stylizedTextDecode2 = StylizedText.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    stylizedTextDecode3 = StylizedText.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackOrderOTPVerification.TrackOrderOTPItem trackOrderOTPItem = (TrackOrderOTPVerification.TrackOrderOTPItem) obj;
        if (!Intrinsics.e(trackOrderOTPItem.getItem_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, trackOrderOTPItem.getItem_id());
        }
        if (trackOrderOTPItem.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 2, trackOrderOTPItem.getTitle());
        }
        if (trackOrderOTPItem.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 3, trackOrderOTPItem.getSubtitle());
        }
        if (trackOrderOTPItem.getOtp() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 4, trackOrderOTPItem.getOtp());
        }
        if (!Intrinsics.e(trackOrderOTPItem.getItem_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, trackOrderOTPItem.getItem_image_id());
        }
        if (!Intrinsics.e(trackOrderOTPItem.getBackground_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, trackOrderOTPItem.getBackground_image_id());
        }
        if (trackOrderOTPItem.getAnalytics_context() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, trackOrderOTPItem.getAnalytics_context());
        }
        if (trackOrderOTPItem.getCta_link() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 8, trackOrderOTPItem.getCta_link());
        }
        if (!Intrinsics.e(trackOrderOTPItem.getOtp_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, trackOrderOTPItem.getOtp_status());
        }
        if (trackOrderOTPItem.getShow_item_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(trackOrderOTPItem.getShow_item_divider()));
        }
        protoWriter.writeBytes(trackOrderOTPItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackOrderOTPVerification.TrackOrderOTPItem trackOrderOTPItem = (TrackOrderOTPVerification.TrackOrderOTPItem) obj;
        int iE = trackOrderOTPItem.unknownFields().e();
        if (!Intrinsics.e(trackOrderOTPItem.getItem_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, trackOrderOTPItem.getItem_id());
        }
        if (trackOrderOTPItem.getTitle() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(2, trackOrderOTPItem.getTitle());
        }
        if (trackOrderOTPItem.getSubtitle() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(3, trackOrderOTPItem.getSubtitle());
        }
        if (trackOrderOTPItem.getOtp() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(4, trackOrderOTPItem.getOtp());
        }
        if (!Intrinsics.e(trackOrderOTPItem.getItem_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, trackOrderOTPItem.getItem_image_id());
        }
        if (!Intrinsics.e(trackOrderOTPItem.getBackground_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, trackOrderOTPItem.getBackground_image_id());
        }
        if (trackOrderOTPItem.getAnalytics_context() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(7, trackOrderOTPItem.getAnalytics_context());
        }
        if (trackOrderOTPItem.getCta_link() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(8, trackOrderOTPItem.getCta_link());
        }
        if (!Intrinsics.e(trackOrderOTPItem.getOtp_status(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, trackOrderOTPItem.getOtp_status());
        }
        return trackOrderOTPItem.getShow_item_divider() ? ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(trackOrderOTPItem.getShow_item_divider())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TrackOrderOTPVerification.TrackOrderOTPItem trackOrderOTPItem = (TrackOrderOTPVerification.TrackOrderOTPItem) obj;
        StylizedText title = trackOrderOTPItem.getTitle();
        StylizedText stylizedTextRedact = title != null ? StylizedText.ADAPTER.redact(title) : null;
        StylizedText subtitle = trackOrderOTPItem.getSubtitle();
        StylizedText stylizedTextRedact2 = subtitle != null ? StylizedText.ADAPTER.redact(subtitle) : null;
        StylizedText otp = trackOrderOTPItem.getOtp();
        StylizedText stylizedTextRedact3 = otp != null ? StylizedText.ADAPTER.redact(otp) : null;
        Analytics analytics_context = trackOrderOTPItem.getAnalytics_context();
        Analytics analyticsRedact = analytics_context != null ? Analytics.ADAPTER.redact(analytics_context) : null;
        Cta cta_link = trackOrderOTPItem.getCta_link();
        return TrackOrderOTPVerification.TrackOrderOTPItem.a(trackOrderOTPItem, stylizedTextRedact, stylizedTextRedact2, stylizedTextRedact3, analyticsRedact, cta_link != null ? Cta.ADAPTER.redact(cta_link) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackOrderOTPVerification.TrackOrderOTPItem trackOrderOTPItem = (TrackOrderOTPVerification.TrackOrderOTPItem) obj;
        reverseProtoWriter.writeBytes(trackOrderOTPItem.unknownFields());
        if (trackOrderOTPItem.getShow_item_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(trackOrderOTPItem.getShow_item_divider()));
        }
        if (!Intrinsics.e(trackOrderOTPItem.getOtp_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, trackOrderOTPItem.getOtp_status());
        }
        if (trackOrderOTPItem.getCta_link() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 8, trackOrderOTPItem.getCta_link());
        }
        if (trackOrderOTPItem.getAnalytics_context() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, trackOrderOTPItem.getAnalytics_context());
        }
        if (!Intrinsics.e(trackOrderOTPItem.getBackground_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, trackOrderOTPItem.getBackground_image_id());
        }
        if (!Intrinsics.e(trackOrderOTPItem.getItem_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, trackOrderOTPItem.getItem_image_id());
        }
        if (trackOrderOTPItem.getOtp() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 4, trackOrderOTPItem.getOtp());
        }
        if (trackOrderOTPItem.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 3, trackOrderOTPItem.getSubtitle());
        }
        if (trackOrderOTPItem.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 2, trackOrderOTPItem.getTitle());
        }
        if (Intrinsics.e(trackOrderOTPItem.getItem_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, trackOrderOTPItem.getItem_id());
    }
}
