package com.swiggy.gandalf.widgets.v2;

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

/* JADX INFO: loaded from: classes5.dex */
public final class zp extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        StylizedText stylizedTextDecode = null;
        StylizedText stylizedTextDecode2 = null;
        SuperButton superButtonDecode = null;
        Analytics analyticsDecode = null;
        Padding paddingDecode = null;
        boolean zBooleanValue = false;
        String strDecode2 = "";
        StylizedText stylizedTextDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackOrderOTPVerification(strDecode, arrayList, stylizedTextDecode3, stylizedTextDecode, stylizedTextDecode2, superButtonDecode, strDecode2, zBooleanValue, analyticsDecode, paddingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    arrayList.add(TrackOrderOTPVerification.TrackOrderOTPItem.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    stylizedTextDecode3 = StylizedText.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    stylizedTextDecode2 = StylizedText.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    superButtonDecode = SuperButton.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 9:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackOrderOTPVerification trackOrderOTPVerification = (TrackOrderOTPVerification) obj;
        if (!Intrinsics.e(trackOrderOTPVerification.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, trackOrderOTPVerification.getId());
        }
        TrackOrderOTPVerification.TrackOrderOTPItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, trackOrderOTPVerification.getItems());
        if (trackOrderOTPVerification.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 3, trackOrderOTPVerification.getTitle());
        }
        if (trackOrderOTPVerification.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 4, trackOrderOTPVerification.getSubtitle());
        }
        if (trackOrderOTPVerification.getSection_title() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 5, trackOrderOTPVerification.getSection_title());
        }
        if (trackOrderOTPVerification.getPrimary_value() != null) {
            SuperButton.ADAPTER.encodeWithTag(protoWriter, 6, trackOrderOTPVerification.getPrimary_value());
        }
        if (!Intrinsics.e(trackOrderOTPVerification.getPrimary_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, trackOrderOTPVerification.getPrimary_image_id());
        }
        if (trackOrderOTPVerification.getShow_summary_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(trackOrderOTPVerification.getShow_summary_divider()));
        }
        if (trackOrderOTPVerification.getAnalytics_context() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 9, trackOrderOTPVerification.getAnalytics_context());
        }
        if (trackOrderOTPVerification.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 10, trackOrderOTPVerification.getWidget_padding());
        }
        protoWriter.writeBytes(trackOrderOTPVerification.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackOrderOTPVerification trackOrderOTPVerification = (TrackOrderOTPVerification) obj;
        int iE = trackOrderOTPVerification.unknownFields().e();
        if (!Intrinsics.e(trackOrderOTPVerification.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, trackOrderOTPVerification.getId());
        }
        int iEncodedSizeWithTag = TrackOrderOTPVerification.TrackOrderOTPItem.ADAPTER.asRepeated().encodedSizeWithTag(2, trackOrderOTPVerification.getItems()) + iE;
        if (trackOrderOTPVerification.getTitle() != null) {
            iEncodedSizeWithTag += StylizedText.ADAPTER.encodedSizeWithTag(3, trackOrderOTPVerification.getTitle());
        }
        if (trackOrderOTPVerification.getSubtitle() != null) {
            iEncodedSizeWithTag += StylizedText.ADAPTER.encodedSizeWithTag(4, trackOrderOTPVerification.getSubtitle());
        }
        if (trackOrderOTPVerification.getSection_title() != null) {
            iEncodedSizeWithTag += StylizedText.ADAPTER.encodedSizeWithTag(5, trackOrderOTPVerification.getSection_title());
        }
        if (trackOrderOTPVerification.getPrimary_value() != null) {
            iEncodedSizeWithTag += SuperButton.ADAPTER.encodedSizeWithTag(6, trackOrderOTPVerification.getPrimary_value());
        }
        if (!Intrinsics.e(trackOrderOTPVerification.getPrimary_image_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, trackOrderOTPVerification.getPrimary_image_id());
        }
        if (trackOrderOTPVerification.getShow_summary_divider()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(trackOrderOTPVerification.getShow_summary_divider()));
        }
        if (trackOrderOTPVerification.getAnalytics_context() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(9, trackOrderOTPVerification.getAnalytics_context());
        }
        return trackOrderOTPVerification.getWidget_padding() != null ? Padding.ADAPTER.encodedSizeWithTag(10, trackOrderOTPVerification.getWidget_padding()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TrackOrderOTPVerification trackOrderOTPVerification = (TrackOrderOTPVerification) obj;
        List listM256redactElements = Internal.m256redactElements(trackOrderOTPVerification.getItems(), TrackOrderOTPVerification.TrackOrderOTPItem.ADAPTER);
        StylizedText title = trackOrderOTPVerification.getTitle();
        StylizedText stylizedTextRedact = title != null ? StylizedText.ADAPTER.redact(title) : null;
        StylizedText subtitle = trackOrderOTPVerification.getSubtitle();
        StylizedText stylizedTextRedact2 = subtitle != null ? StylizedText.ADAPTER.redact(subtitle) : null;
        StylizedText section_title = trackOrderOTPVerification.getSection_title();
        StylizedText stylizedTextRedact3 = section_title != null ? StylizedText.ADAPTER.redact(section_title) : null;
        SuperButton primary_value = trackOrderOTPVerification.getPrimary_value();
        SuperButton superButtonRedact = primary_value != null ? SuperButton.ADAPTER.redact(primary_value) : null;
        Analytics analytics_context = trackOrderOTPVerification.getAnalytics_context();
        Analytics analyticsRedact = analytics_context != null ? Analytics.ADAPTER.redact(analytics_context) : null;
        Padding widget_padding = trackOrderOTPVerification.getWidget_padding();
        return TrackOrderOTPVerification.a(trackOrderOTPVerification, listM256redactElements, stylizedTextRedact, stylizedTextRedact2, stylizedTextRedact3, superButtonRedact, analyticsRedact, widget_padding != null ? Padding.ADAPTER.redact(widget_padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackOrderOTPVerification trackOrderOTPVerification = (TrackOrderOTPVerification) obj;
        reverseProtoWriter.writeBytes(trackOrderOTPVerification.unknownFields());
        if (trackOrderOTPVerification.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 10, trackOrderOTPVerification.getWidget_padding());
        }
        if (trackOrderOTPVerification.getAnalytics_context() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 9, trackOrderOTPVerification.getAnalytics_context());
        }
        if (trackOrderOTPVerification.getShow_summary_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(trackOrderOTPVerification.getShow_summary_divider()));
        }
        if (!Intrinsics.e(trackOrderOTPVerification.getPrimary_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, trackOrderOTPVerification.getPrimary_image_id());
        }
        if (trackOrderOTPVerification.getPrimary_value() != null) {
            SuperButton.ADAPTER.encodeWithTag(reverseProtoWriter, 6, trackOrderOTPVerification.getPrimary_value());
        }
        if (trackOrderOTPVerification.getSection_title() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 5, trackOrderOTPVerification.getSection_title());
        }
        if (trackOrderOTPVerification.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 4, trackOrderOTPVerification.getSubtitle());
        }
        if (trackOrderOTPVerification.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 3, trackOrderOTPVerification.getTitle());
        }
        TrackOrderOTPVerification.TrackOrderOTPItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, trackOrderOTPVerification.getItems());
        if (Intrinsics.e(trackOrderOTPVerification.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, trackOrderOTPVerification.getId());
    }
}
