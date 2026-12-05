package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class dj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        TextMessage textMessageDecode = null;
        TextMessage textMessageDecode2 = null;
        Cta ctaDecode = null;
        Cta ctaDecode2 = null;
        FrequencyCapping frequencyCappingDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ProgressiveBannerInfoWidget.Banner(strDecode, strDecode4, strDecode2, textMessageDecode, textMessageDecode2, ctaDecode, ctaDecode2, frequencyCappingDecode, accessibilityDecode, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    textMessageDecode = TextMessage.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    textMessageDecode2 = TextMessage.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ProgressiveBannerInfoWidget.Banner banner = (ProgressiveBannerInfoWidget.Banner) obj;
        if (!Intrinsics.e(banner.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, banner.getEntity_id());
        }
        if (!Intrinsics.e(banner.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, banner.getEntity_type());
        }
        if (!Intrinsics.e(banner.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, banner.getIcon_id());
        }
        if (banner.getTitle() != null) {
            TextMessage.ADAPTER.encodeWithTag(protoWriter, 4, banner.getTitle());
        }
        if (banner.getSubtitle() != null) {
            TextMessage.ADAPTER.encodeWithTag(protoWriter, 5, banner.getSubtitle());
        }
        if (banner.getPrimary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, banner.getPrimary_cta());
        }
        if (banner.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 7, banner.getSecondary_cta());
        }
        if (banner.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 8, banner.getFrequency_capping());
        }
        if (banner.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 9, banner.getAccessibility());
        }
        if (!Intrinsics.e(banner.getBackground_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, banner.getBackground_image_id());
        }
        protoWriter.writeBytes(banner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ProgressiveBannerInfoWidget.Banner banner = (ProgressiveBannerInfoWidget.Banner) obj;
        int iE = banner.unknownFields().e();
        if (!Intrinsics.e(banner.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, banner.getEntity_id());
        }
        if (!Intrinsics.e(banner.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, banner.getEntity_type());
        }
        if (!Intrinsics.e(banner.getIcon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, banner.getIcon_id());
        }
        if (banner.getTitle() != null) {
            iE += TextMessage.ADAPTER.encodedSizeWithTag(4, banner.getTitle());
        }
        if (banner.getSubtitle() != null) {
            iE += TextMessage.ADAPTER.encodedSizeWithTag(5, banner.getSubtitle());
        }
        if (banner.getPrimary_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(6, banner.getPrimary_cta());
        }
        if (banner.getSecondary_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(7, banner.getSecondary_cta());
        }
        if (banner.getFrequency_capping() != null) {
            iE += FrequencyCapping.ADAPTER.encodedSizeWithTag(8, banner.getFrequency_capping());
        }
        if (banner.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(9, banner.getAccessibility());
        }
        return !Intrinsics.e(banner.getBackground_image_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(10, banner.getBackground_image_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ProgressiveBannerInfoWidget.Banner banner = (ProgressiveBannerInfoWidget.Banner) obj;
        TextMessage title = banner.getTitle();
        TextMessage textMessageRedact = title != null ? TextMessage.ADAPTER.redact(title) : null;
        TextMessage subtitle = banner.getSubtitle();
        TextMessage textMessageRedact2 = subtitle != null ? TextMessage.ADAPTER.redact(subtitle) : null;
        Cta primary_cta = banner.getPrimary_cta();
        Cta ctaRedact = primary_cta != null ? Cta.ADAPTER.redact(primary_cta) : null;
        Cta secondary_cta = banner.getSecondary_cta();
        Cta ctaRedact2 = secondary_cta != null ? Cta.ADAPTER.redact(secondary_cta) : null;
        FrequencyCapping frequency_capping = banner.getFrequency_capping();
        FrequencyCapping frequencyCappingRedact = frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null;
        ImageInfoLayoutCard.Accessibility accessibility = banner.getAccessibility();
        return ProgressiveBannerInfoWidget.Banner.a(banner, textMessageRedact, textMessageRedact2, ctaRedact, ctaRedact2, frequencyCappingRedact, accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ProgressiveBannerInfoWidget.Banner banner = (ProgressiveBannerInfoWidget.Banner) obj;
        reverseProtoWriter.writeBytes(banner.unknownFields());
        if (!Intrinsics.e(banner.getBackground_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, banner.getBackground_image_id());
        }
        if (banner.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 9, banner.getAccessibility());
        }
        if (banner.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 8, banner.getFrequency_capping());
        }
        if (banner.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 7, banner.getSecondary_cta());
        }
        if (banner.getPrimary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, banner.getPrimary_cta());
        }
        if (banner.getSubtitle() != null) {
            TextMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 5, banner.getSubtitle());
        }
        if (banner.getTitle() != null) {
            TextMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 4, banner.getTitle());
        }
        if (!Intrinsics.e(banner.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, banner.getIcon_id());
        }
        if (!Intrinsics.e(banner.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, banner.getEntity_type());
        }
        if (Intrinsics.e(banner.getEntity_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, banner.getEntity_id());
    }
}
