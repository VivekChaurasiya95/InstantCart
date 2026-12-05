package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.CreativeInfo;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.platform.shared.marketplace.v2.BusinessLine;
import j$.time.Duration;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class jd extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0037. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        BusinessLine businessLineDecode = null;
        Duration durationDecode = null;
        LinearGradient linearGradientDecode = null;
        LinearGradient linearGradientDecode2 = null;
        CreativeInfo creativeInfoDecode = null;
        CreativeInfo creativeInfoDecode2 = null;
        long jLongValue = 0;
        boolean zBooleanValue = false;
        String strDecode11 = strDecode10;
        String strDecode12 = strDecode11;
        String strDecode13 = strDecode12;
        String strDecode14 = strDecode13;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode11;
            if (iNextTag == -1) {
                return new TrackCrouton(str, str2, strDecode12, businessLineDecode, durationDecode, jLongValue, strDecode13, strDecode14, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, linearGradientDecode, linearGradientDecode2, strDecode7, strDecode8, strDecode9, zBooleanValue, creativeInfoDecode, creativeInfoDecode2, strDecode10, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    break;
                case 2:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 4:
                    businessLineDecode = BusinessLine.ADAPTER.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 5:
                    durationDecode = ProtoAdapter.DURATION.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 6:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 7:
                    strDecode13 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 8:
                    strDecode14 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 10:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 11:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 12:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 13:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 14:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 15:
                    linearGradientDecode2 = LinearGradient.ADAPTER.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 16:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 17:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 18:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 20:
                    creativeInfoDecode = CreativeInfo.ADAPTER.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 21:
                    creativeInfoDecode2 = CreativeInfo.ADAPTER.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                case 22:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode11 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackCrouton trackCrouton = (TrackCrouton) obj;
        if (!Intrinsics.e(trackCrouton.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, trackCrouton.getOrder_id());
        }
        if (!Intrinsics.e(trackCrouton.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, trackCrouton.getSubtitle());
        }
        if (!Intrinsics.e(trackCrouton.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, trackCrouton.getTitle());
        }
        if (trackCrouton.getBusiness_line() != null) {
            BusinessLine.ADAPTER.encodeWithTag(protoWriter, 4, trackCrouton.getBusiness_line());
        }
        if (trackCrouton.getPolling_duration() != null) {
            ProtoAdapter.DURATION.encodeWithTag(protoWriter, 5, trackCrouton.getPolling_duration());
        }
        if (trackCrouton.getProgress_percentage() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(trackCrouton.getProgress_percentage()));
        }
        if (!Intrinsics.e(trackCrouton.getEta_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, trackCrouton.getEta_text());
        }
        if (!Intrinsics.e(trackCrouton.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, trackCrouton.getIcon());
        }
        if (!Intrinsics.e(trackCrouton.getCta(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, trackCrouton.getCta());
        }
        if (!Intrinsics.e(trackCrouton.getOrder_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, trackCrouton.getOrder_status());
        }
        if (!Intrinsics.e(trackCrouton.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, trackCrouton.getHeader_());
        }
        if (!Intrinsics.e(trackCrouton.getHeader_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, trackCrouton.getHeader_color());
        }
        if (!Intrinsics.e(trackCrouton.getHeader_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, trackCrouton.getHeader_icon());
        }
        if (trackCrouton.getEta_pill_color() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 14, trackCrouton.getEta_pill_color());
        }
        if (trackCrouton.getEta_pill_background_color() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 15, trackCrouton.getEta_pill_background_color());
        }
        if (!Intrinsics.e(trackCrouton.getTitle_trailing_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, trackCrouton.getTitle_trailing_icon());
        }
        if (!Intrinsics.e(trackCrouton.getReturn_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, trackCrouton.getReturn_id());
        }
        if (!Intrinsics.e(trackCrouton.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 18, trackCrouton.getImage_id());
        }
        if (trackCrouton.getRemove_trailing_icon()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 19, Boolean.valueOf(trackCrouton.getRemove_trailing_icon()));
        }
        if (trackCrouton.getExpanded_prefix_creative_info() != null) {
            CreativeInfo.ADAPTER.encodeWithTag(protoWriter, 20, trackCrouton.getExpanded_prefix_creative_info());
        }
        if (trackCrouton.getCollapsed_prefix_creative_info() != null) {
            CreativeInfo.ADAPTER.encodeWithTag(protoWriter, 21, trackCrouton.getCollapsed_prefix_creative_info());
        }
        if (!Intrinsics.e(trackCrouton.getStatus_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 22, trackCrouton.getStatus_color());
        }
        protoWriter.writeBytes(trackCrouton.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackCrouton trackCrouton = (TrackCrouton) obj;
        int iE = trackCrouton.unknownFields().e();
        if (!Intrinsics.e(trackCrouton.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, trackCrouton.getOrder_id());
        }
        if (!Intrinsics.e(trackCrouton.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, trackCrouton.getSubtitle());
        }
        if (!Intrinsics.e(trackCrouton.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, trackCrouton.getTitle());
        }
        if (trackCrouton.getBusiness_line() != null) {
            iE += BusinessLine.ADAPTER.encodedSizeWithTag(4, trackCrouton.getBusiness_line());
        }
        if (trackCrouton.getPolling_duration() != null) {
            iE += ProtoAdapter.DURATION.encodedSizeWithTag(5, trackCrouton.getPolling_duration());
        }
        if (trackCrouton.getProgress_percentage() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(trackCrouton.getProgress_percentage()));
        }
        if (!Intrinsics.e(trackCrouton.getEta_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, trackCrouton.getEta_text());
        }
        if (!Intrinsics.e(trackCrouton.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, trackCrouton.getIcon());
        }
        if (!Intrinsics.e(trackCrouton.getCta(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, trackCrouton.getCta());
        }
        if (!Intrinsics.e(trackCrouton.getOrder_status(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, trackCrouton.getOrder_status());
        }
        if (!Intrinsics.e(trackCrouton.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, trackCrouton.getHeader_());
        }
        if (!Intrinsics.e(trackCrouton.getHeader_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, trackCrouton.getHeader_color());
        }
        if (!Intrinsics.e(trackCrouton.getHeader_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, trackCrouton.getHeader_icon());
        }
        if (trackCrouton.getEta_pill_color() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(14, trackCrouton.getEta_pill_color());
        }
        if (trackCrouton.getEta_pill_background_color() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(15, trackCrouton.getEta_pill_background_color());
        }
        if (!Intrinsics.e(trackCrouton.getTitle_trailing_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(16, trackCrouton.getTitle_trailing_icon());
        }
        if (!Intrinsics.e(trackCrouton.getReturn_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(17, trackCrouton.getReturn_id());
        }
        if (!Intrinsics.e(trackCrouton.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(18, trackCrouton.getImage_id());
        }
        if (trackCrouton.getRemove_trailing_icon()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(19, Boolean.valueOf(trackCrouton.getRemove_trailing_icon()));
        }
        if (trackCrouton.getExpanded_prefix_creative_info() != null) {
            iE += CreativeInfo.ADAPTER.encodedSizeWithTag(20, trackCrouton.getExpanded_prefix_creative_info());
        }
        if (trackCrouton.getCollapsed_prefix_creative_info() != null) {
            iE += CreativeInfo.ADAPTER.encodedSizeWithTag(21, trackCrouton.getCollapsed_prefix_creative_info());
        }
        return !Intrinsics.e(trackCrouton.getStatus_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(22, trackCrouton.getStatus_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TrackCrouton trackCrouton = (TrackCrouton) obj;
        BusinessLine business_line = trackCrouton.getBusiness_line();
        BusinessLine businessLineRedact = business_line != null ? BusinessLine.ADAPTER.redact(business_line) : null;
        Duration polling_duration = trackCrouton.getPolling_duration();
        Duration durationRedact = polling_duration != null ? ProtoAdapter.DURATION.redact(polling_duration) : null;
        LinearGradient eta_pill_color = trackCrouton.getEta_pill_color();
        LinearGradient linearGradientRedact = eta_pill_color != null ? LinearGradient.ADAPTER.redact(eta_pill_color) : null;
        LinearGradient eta_pill_background_color = trackCrouton.getEta_pill_background_color();
        LinearGradient linearGradientRedact2 = eta_pill_background_color != null ? LinearGradient.ADAPTER.redact(eta_pill_background_color) : null;
        CreativeInfo expanded_prefix_creative_info = trackCrouton.getExpanded_prefix_creative_info();
        CreativeInfo creativeInfoRedact = expanded_prefix_creative_info != null ? CreativeInfo.ADAPTER.redact(expanded_prefix_creative_info) : null;
        CreativeInfo collapsed_prefix_creative_info = trackCrouton.getCollapsed_prefix_creative_info();
        return TrackCrouton.a(trackCrouton, businessLineRedact, durationRedact, linearGradientRedact, linearGradientRedact2, creativeInfoRedact, collapsed_prefix_creative_info != null ? CreativeInfo.ADAPTER.redact(collapsed_prefix_creative_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackCrouton trackCrouton = (TrackCrouton) obj;
        reverseProtoWriter.writeBytes(trackCrouton.unknownFields());
        if (!Intrinsics.e(trackCrouton.getStatus_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 22, trackCrouton.getStatus_color());
        }
        if (trackCrouton.getCollapsed_prefix_creative_info() != null) {
            CreativeInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 21, trackCrouton.getCollapsed_prefix_creative_info());
        }
        if (trackCrouton.getExpanded_prefix_creative_info() != null) {
            CreativeInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 20, trackCrouton.getExpanded_prefix_creative_info());
        }
        if (trackCrouton.getRemove_trailing_icon()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 19, Boolean.valueOf(trackCrouton.getRemove_trailing_icon()));
        }
        if (!Intrinsics.e(trackCrouton.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, trackCrouton.getImage_id());
        }
        if (!Intrinsics.e(trackCrouton.getReturn_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, trackCrouton.getReturn_id());
        }
        if (!Intrinsics.e(trackCrouton.getTitle_trailing_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, trackCrouton.getTitle_trailing_icon());
        }
        if (trackCrouton.getEta_pill_background_color() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 15, trackCrouton.getEta_pill_background_color());
        }
        if (trackCrouton.getEta_pill_color() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 14, trackCrouton.getEta_pill_color());
        }
        if (!Intrinsics.e(trackCrouton.getHeader_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, trackCrouton.getHeader_icon());
        }
        if (!Intrinsics.e(trackCrouton.getHeader_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, trackCrouton.getHeader_color());
        }
        if (!Intrinsics.e(trackCrouton.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, trackCrouton.getHeader_());
        }
        if (!Intrinsics.e(trackCrouton.getOrder_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, trackCrouton.getOrder_status());
        }
        if (!Intrinsics.e(trackCrouton.getCta(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, trackCrouton.getCta());
        }
        if (!Intrinsics.e(trackCrouton.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, trackCrouton.getIcon());
        }
        if (!Intrinsics.e(trackCrouton.getEta_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, trackCrouton.getEta_text());
        }
        if (trackCrouton.getProgress_percentage() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 6, Long.valueOf(trackCrouton.getProgress_percentage()));
        }
        if (trackCrouton.getPolling_duration() != null) {
            ProtoAdapter.DURATION.encodeWithTag(reverseProtoWriter, 5, trackCrouton.getPolling_duration());
        }
        if (trackCrouton.getBusiness_line() != null) {
            BusinessLine.ADAPTER.encodeWithTag(reverseProtoWriter, 4, trackCrouton.getBusiness_line());
        }
        if (!Intrinsics.e(trackCrouton.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, trackCrouton.getTitle());
        }
        if (!Intrinsics.e(trackCrouton.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, trackCrouton.getSubtitle());
        }
        if (Intrinsics.e(trackCrouton.getOrder_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, trackCrouton.getOrder_id());
    }
}
