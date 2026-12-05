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
public final class oe extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0028. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        Cta ctaDecode = null;
        Cta ctaDecode2 = null;
        Layout.CornerRadius cornerRadiusDecode = null;
        Analytics analyticsDecode = null;
        MediaCard.MediaCardStyle mediaCardStyleDecode = null;
        Layout.AutoScrollConfig autoScrollConfigDecode = null;
        int iIntValue = 0;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode5;
            if (iNextTag == -1) {
                return new MediaCard(str, str2, arrayList, ctaDecode, strDecode6, iIntValue, ctaDecode2, cornerRadiusDecode, strDecode2, analyticsDecode, mediaCardStyleDecode, autoScrollConfigDecode, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    arrayList.add(Media.ADAPTER.decode(protoReader));
                    strDecode = str;
                    strDecode5 = str2;
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 5:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 6:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 7:
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 8:
                    cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 10:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 11:
                    mediaCardStyleDecode = MediaCard.MediaCardStyle.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 12:
                    autoScrollConfigDecode = Layout.AutoScrollConfig.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 13:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 14:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode5 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MediaCard mediaCard = (MediaCard) obj;
        if (!Intrinsics.e(mediaCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, mediaCard.getTitle());
        }
        if (!Intrinsics.e(mediaCard.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, mediaCard.getDescription());
        }
        Media.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, mediaCard.getFiles());
        if (mediaCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, mediaCard.getCta());
        }
        if (!Intrinsics.e(mediaCard.getCount_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, mediaCard.getCount_description());
        }
        if (mediaCard.getAuto_play_duration() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(mediaCard.getAuto_play_duration()));
        }
        if (mediaCard.getHelp_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 7, mediaCard.getHelp_cta());
        }
        if (mediaCard.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 8, mediaCard.getCorner_radius());
        }
        if (!Intrinsics.e(mediaCard.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, mediaCard.getCategory());
        }
        if (mediaCard.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 10, mediaCard.getAnalytics_info());
        }
        if (mediaCard.getStyle() != null) {
            MediaCard.MediaCardStyle.ADAPTER.encodeWithTag(protoWriter, 11, mediaCard.getStyle());
        }
        if (mediaCard.getAuto_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(protoWriter, 12, mediaCard.getAuto_scroll_config());
        }
        if (!Intrinsics.e(mediaCard.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, mediaCard.getSub_title());
        }
        if (!Intrinsics.e(mediaCard.getPre_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, mediaCard.getPre_title());
        }
        protoWriter.writeBytes(mediaCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MediaCard mediaCard = (MediaCard) obj;
        int iE = mediaCard.unknownFields().e();
        if (!Intrinsics.e(mediaCard.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, mediaCard.getTitle());
        }
        if (!Intrinsics.e(mediaCard.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, mediaCard.getDescription());
        }
        int iEncodedSizeWithTag = Media.ADAPTER.asRepeated().encodedSizeWithTag(3, mediaCard.getFiles()) + iE;
        if (mediaCard.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(4, mediaCard.getCta());
        }
        if (!Intrinsics.e(mediaCard.getCount_description(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, mediaCard.getCount_description());
        }
        if (mediaCard.getAuto_play_duration() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(mediaCard.getAuto_play_duration()));
        }
        if (mediaCard.getHelp_cta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(7, mediaCard.getHelp_cta());
        }
        if (mediaCard.getCorner_radius() != null) {
            iEncodedSizeWithTag += Layout.CornerRadius.ADAPTER.encodedSizeWithTag(8, mediaCard.getCorner_radius());
        }
        if (!Intrinsics.e(mediaCard.getCategory(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, mediaCard.getCategory());
        }
        if (mediaCard.getAnalytics_info() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(10, mediaCard.getAnalytics_info());
        }
        if (mediaCard.getStyle() != null) {
            iEncodedSizeWithTag += MediaCard.MediaCardStyle.ADAPTER.encodedSizeWithTag(11, mediaCard.getStyle());
        }
        if (mediaCard.getAuto_scroll_config() != null) {
            iEncodedSizeWithTag += Layout.AutoScrollConfig.ADAPTER.encodedSizeWithTag(12, mediaCard.getAuto_scroll_config());
        }
        if (!Intrinsics.e(mediaCard.getSub_title(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(13, mediaCard.getSub_title());
        }
        return !Intrinsics.e(mediaCard.getPre_title(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(14, mediaCard.getPre_title()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MediaCard mediaCard = (MediaCard) obj;
        List listM256redactElements = Internal.m256redactElements(mediaCard.getFiles(), Media.ADAPTER);
        Cta cta = mediaCard.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Cta help_cta = mediaCard.getHelp_cta();
        Cta ctaRedact2 = help_cta != null ? Cta.ADAPTER.redact(help_cta) : null;
        Layout.CornerRadius corner_radius = mediaCard.getCorner_radius();
        Layout.CornerRadius cornerRadiusRedact = corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null;
        Analytics analytics_info = mediaCard.getAnalytics_info();
        Analytics analyticsRedact = analytics_info != null ? Analytics.ADAPTER.redact(analytics_info) : null;
        MediaCard.MediaCardStyle style = mediaCard.getStyle();
        MediaCard.MediaCardStyle mediaCardStyleRedact = style != null ? MediaCard.MediaCardStyle.ADAPTER.redact(style) : null;
        Layout.AutoScrollConfig auto_scroll_config = mediaCard.getAuto_scroll_config();
        return MediaCard.a(mediaCard, listM256redactElements, ctaRedact, ctaRedact2, cornerRadiusRedact, analyticsRedact, mediaCardStyleRedact, auto_scroll_config != null ? Layout.AutoScrollConfig.ADAPTER.redact(auto_scroll_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MediaCard mediaCard = (MediaCard) obj;
        reverseProtoWriter.writeBytes(mediaCard.unknownFields());
        if (!Intrinsics.e(mediaCard.getPre_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, mediaCard.getPre_title());
        }
        if (!Intrinsics.e(mediaCard.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, mediaCard.getSub_title());
        }
        if (mediaCard.getAuto_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 12, mediaCard.getAuto_scroll_config());
        }
        if (mediaCard.getStyle() != null) {
            MediaCard.MediaCardStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 11, mediaCard.getStyle());
        }
        if (mediaCard.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 10, mediaCard.getAnalytics_info());
        }
        if (!Intrinsics.e(mediaCard.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, mediaCard.getCategory());
        }
        if (mediaCard.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 8, mediaCard.getCorner_radius());
        }
        if (mediaCard.getHelp_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 7, mediaCard.getHelp_cta());
        }
        if (mediaCard.getAuto_play_duration() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(mediaCard.getAuto_play_duration()));
        }
        if (!Intrinsics.e(mediaCard.getCount_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, mediaCard.getCount_description());
        }
        if (mediaCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, mediaCard.getCta());
        }
        Media.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, mediaCard.getFiles());
        if (!Intrinsics.e(mediaCard.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, mediaCard.getDescription());
        }
        if (Intrinsics.e(mediaCard.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, mediaCard.getTitle());
    }
}
