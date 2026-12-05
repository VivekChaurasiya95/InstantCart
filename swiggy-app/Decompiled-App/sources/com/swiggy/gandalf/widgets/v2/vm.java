package com.swiggy.gandalf.widgets.v2;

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
public final class vm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        Cta ctaDecode2 = null;
        Analytics analyticsDecode2 = null;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode;
            if (iNextTag == -1) {
                return new StatusCard.TwoCTACard(str, strDecode7, strDecode2, ctaDecode, analyticsDecode, strDecode3, strDecode4, ctaDecode2, analyticsDecode2, strDecode5, arrayList, strDecode6, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    analyticsDecode2 = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    arrayList.add(StatusCard.PillItems.ADAPTER.decode(protoReader));
                    break;
                case 12:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode = str;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.TwoCTACard twoCTACard = (StatusCard.TwoCTACard) obj;
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_start_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, twoCTACard.getPrimary_cta_start_image_id());
        }
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, twoCTACard.getPrimary_cta_title());
        }
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_subtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, twoCTACard.getPrimary_cta_subtitle());
        }
        if (twoCTACard.getPrimary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, twoCTACard.getPrimary_cta());
        }
        if (twoCTACard.getPrimary_cta_analytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, twoCTACard.getPrimary_cta_analytics());
        }
        if (!Intrinsics.e(twoCTACard.getSecondary_cta_overlapping_image1(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, twoCTACard.getSecondary_cta_overlapping_image1());
        }
        if (!Intrinsics.e(twoCTACard.getSecondary_cta_overlapping_image2(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, twoCTACard.getSecondary_cta_overlapping_image2());
        }
        if (twoCTACard.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 8, twoCTACard.getSecondary_cta());
        }
        if (twoCTACard.getSecondary_cta_analytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 9, twoCTACard.getSecondary_cta_analytics());
        }
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_end_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, twoCTACard.getPrimary_cta_end_image_id());
        }
        StatusCard.PillItems.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, twoCTACard.getPill_items());
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, twoCTACard.getPrimary_cta_color());
        }
        protoWriter.writeBytes(twoCTACard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.TwoCTACard twoCTACard = (StatusCard.TwoCTACard) obj;
        int iE = twoCTACard.unknownFields().e();
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_start_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, twoCTACard.getPrimary_cta_start_image_id());
        }
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, twoCTACard.getPrimary_cta_title());
        }
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_subtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, twoCTACard.getPrimary_cta_subtitle());
        }
        if (twoCTACard.getPrimary_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, twoCTACard.getPrimary_cta());
        }
        if (twoCTACard.getPrimary_cta_analytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(5, twoCTACard.getPrimary_cta_analytics());
        }
        if (!Intrinsics.e(twoCTACard.getSecondary_cta_overlapping_image1(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, twoCTACard.getSecondary_cta_overlapping_image1());
        }
        if (!Intrinsics.e(twoCTACard.getSecondary_cta_overlapping_image2(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, twoCTACard.getSecondary_cta_overlapping_image2());
        }
        if (twoCTACard.getSecondary_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(8, twoCTACard.getSecondary_cta());
        }
        if (twoCTACard.getSecondary_cta_analytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(9, twoCTACard.getSecondary_cta_analytics());
        }
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_end_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, twoCTACard.getPrimary_cta_end_image_id());
        }
        int iEncodedSizeWithTag = StatusCard.PillItems.ADAPTER.asRepeated().encodedSizeWithTag(11, twoCTACard.getPill_items()) + iE;
        return !Intrinsics.e(twoCTACard.getPrimary_cta_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(12, twoCTACard.getPrimary_cta_color()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.TwoCTACard twoCTACard = (StatusCard.TwoCTACard) obj;
        Cta primary_cta = twoCTACard.getPrimary_cta();
        Cta ctaRedact = primary_cta != null ? Cta.ADAPTER.redact(primary_cta) : null;
        Analytics primary_cta_analytics = twoCTACard.getPrimary_cta_analytics();
        Analytics analyticsRedact = primary_cta_analytics != null ? Analytics.ADAPTER.redact(primary_cta_analytics) : null;
        Cta secondary_cta = twoCTACard.getSecondary_cta();
        Cta ctaRedact2 = secondary_cta != null ? Cta.ADAPTER.redact(secondary_cta) : null;
        Analytics secondary_cta_analytics = twoCTACard.getSecondary_cta_analytics();
        return StatusCard.TwoCTACard.a(twoCTACard, ctaRedact, analyticsRedact, ctaRedact2, secondary_cta_analytics != null ? Analytics.ADAPTER.redact(secondary_cta_analytics) : null, Internal.m256redactElements(twoCTACard.getPill_items(), StatusCard.PillItems.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.TwoCTACard twoCTACard = (StatusCard.TwoCTACard) obj;
        reverseProtoWriter.writeBytes(twoCTACard.unknownFields());
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, twoCTACard.getPrimary_cta_color());
        }
        StatusCard.PillItems.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 11, twoCTACard.getPill_items());
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_end_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, twoCTACard.getPrimary_cta_end_image_id());
        }
        if (twoCTACard.getSecondary_cta_analytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 9, twoCTACard.getSecondary_cta_analytics());
        }
        if (twoCTACard.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 8, twoCTACard.getSecondary_cta());
        }
        if (!Intrinsics.e(twoCTACard.getSecondary_cta_overlapping_image2(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, twoCTACard.getSecondary_cta_overlapping_image2());
        }
        if (!Intrinsics.e(twoCTACard.getSecondary_cta_overlapping_image1(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, twoCTACard.getSecondary_cta_overlapping_image1());
        }
        if (twoCTACard.getPrimary_cta_analytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, twoCTACard.getPrimary_cta_analytics());
        }
        if (twoCTACard.getPrimary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, twoCTACard.getPrimary_cta());
        }
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_subtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, twoCTACard.getPrimary_cta_subtitle());
        }
        if (!Intrinsics.e(twoCTACard.getPrimary_cta_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, twoCTACard.getPrimary_cta_title());
        }
        if (Intrinsics.e(twoCTACard.getPrimary_cta_start_image_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, twoCTACard.getPrimary_cta_start_image_id());
    }
}
