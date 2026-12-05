package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ff extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        Cta ctaDecode = null;
        Cta ctaDecode2 = null;
        RibbonAsset ribbonAssetDecode = null;
        DismissButton dismissButtonDecode = null;
        FrequencyCappingInfo frequencyCappingInfoDecode = null;
        Analytics analyticsDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiCTAPopUp(strDecode, strDecode2, textInfoDecode, textInfoDecode2, ctaDecode, ctaDecode2, ribbonAssetDecode, dismissButtonDecode, frequencyCappingInfoDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    ribbonAssetDecode = RibbonAsset.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    dismissButtonDecode = DismissButton.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    frequencyCappingInfoDecode = FrequencyCappingInfo.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiCTAPopUp multiCTAPopUp = (MultiCTAPopUp) obj;
        if (!Intrinsics.e(multiCTAPopUp.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, multiCTAPopUp.getWidget_id());
        }
        if (!Intrinsics.e(multiCTAPopUp.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, multiCTAPopUp.getBanner_id());
        }
        if (multiCTAPopUp.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, multiCTAPopUp.getTitle());
        }
        if (multiCTAPopUp.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 4, multiCTAPopUp.getSubtitle());
        }
        if (multiCTAPopUp.getPrimary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, multiCTAPopUp.getPrimary_cta());
        }
        if (multiCTAPopUp.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, multiCTAPopUp.getSecondary_cta());
        }
        if (multiCTAPopUp.getBanner_asset() != null) {
            RibbonAsset.ADAPTER.encodeWithTag(protoWriter, 7, multiCTAPopUp.getBanner_asset());
        }
        if (multiCTAPopUp.getDismiss_button() != null) {
            DismissButton.ADAPTER.encodeWithTag(protoWriter, 8, multiCTAPopUp.getDismiss_button());
        }
        if (multiCTAPopUp.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 9, multiCTAPopUp.getFrequency_capping_info());
        }
        if (multiCTAPopUp.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 10, multiCTAPopUp.getAnalytics());
        }
        protoWriter.writeBytes(multiCTAPopUp.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiCTAPopUp multiCTAPopUp = (MultiCTAPopUp) obj;
        int iE = multiCTAPopUp.unknownFields().e();
        if (!Intrinsics.e(multiCTAPopUp.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, multiCTAPopUp.getWidget_id());
        }
        if (!Intrinsics.e(multiCTAPopUp.getBanner_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, multiCTAPopUp.getBanner_id());
        }
        if (multiCTAPopUp.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, multiCTAPopUp.getTitle());
        }
        if (multiCTAPopUp.getSubtitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(4, multiCTAPopUp.getSubtitle());
        }
        if (multiCTAPopUp.getPrimary_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, multiCTAPopUp.getPrimary_cta());
        }
        if (multiCTAPopUp.getSecondary_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(6, multiCTAPopUp.getSecondary_cta());
        }
        if (multiCTAPopUp.getBanner_asset() != null) {
            iE += RibbonAsset.ADAPTER.encodedSizeWithTag(7, multiCTAPopUp.getBanner_asset());
        }
        if (multiCTAPopUp.getDismiss_button() != null) {
            iE += DismissButton.ADAPTER.encodedSizeWithTag(8, multiCTAPopUp.getDismiss_button());
        }
        if (multiCTAPopUp.getFrequency_capping_info() != null) {
            iE += FrequencyCappingInfo.ADAPTER.encodedSizeWithTag(9, multiCTAPopUp.getFrequency_capping_info());
        }
        return multiCTAPopUp.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(10, multiCTAPopUp.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiCTAPopUp multiCTAPopUp = (MultiCTAPopUp) obj;
        TextInfo title = multiCTAPopUp.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo subtitle = multiCTAPopUp.getSubtitle();
        TextInfo textInfoRedact2 = subtitle != null ? TextInfo.ADAPTER.redact(subtitle) : null;
        Cta primary_cta = multiCTAPopUp.getPrimary_cta();
        Cta ctaRedact = primary_cta != null ? Cta.ADAPTER.redact(primary_cta) : null;
        Cta secondary_cta = multiCTAPopUp.getSecondary_cta();
        Cta ctaRedact2 = secondary_cta != null ? Cta.ADAPTER.redact(secondary_cta) : null;
        RibbonAsset banner_asset = multiCTAPopUp.getBanner_asset();
        RibbonAsset ribbonAssetRedact = banner_asset != null ? RibbonAsset.ADAPTER.redact(banner_asset) : null;
        DismissButton dismiss_button = multiCTAPopUp.getDismiss_button();
        DismissButton dismissButtonRedact = dismiss_button != null ? DismissButton.ADAPTER.redact(dismiss_button) : null;
        FrequencyCappingInfo frequency_capping_info = multiCTAPopUp.getFrequency_capping_info();
        FrequencyCappingInfo frequencyCappingInfoRedact = frequency_capping_info != null ? FrequencyCappingInfo.ADAPTER.redact(frequency_capping_info) : null;
        Analytics analytics = multiCTAPopUp.getAnalytics();
        return MultiCTAPopUp.a(multiCTAPopUp, textInfoRedact, textInfoRedact2, ctaRedact, ctaRedact2, ribbonAssetRedact, dismissButtonRedact, frequencyCappingInfoRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiCTAPopUp multiCTAPopUp = (MultiCTAPopUp) obj;
        reverseProtoWriter.writeBytes(multiCTAPopUp.unknownFields());
        if (multiCTAPopUp.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 10, multiCTAPopUp.getAnalytics());
        }
        if (multiCTAPopUp.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 9, multiCTAPopUp.getFrequency_capping_info());
        }
        if (multiCTAPopUp.getDismiss_button() != null) {
            DismissButton.ADAPTER.encodeWithTag(reverseProtoWriter, 8, multiCTAPopUp.getDismiss_button());
        }
        if (multiCTAPopUp.getBanner_asset() != null) {
            RibbonAsset.ADAPTER.encodeWithTag(reverseProtoWriter, 7, multiCTAPopUp.getBanner_asset());
        }
        if (multiCTAPopUp.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, multiCTAPopUp.getSecondary_cta());
        }
        if (multiCTAPopUp.getPrimary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, multiCTAPopUp.getPrimary_cta());
        }
        if (multiCTAPopUp.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, multiCTAPopUp.getSubtitle());
        }
        if (multiCTAPopUp.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, multiCTAPopUp.getTitle());
        }
        if (!Intrinsics.e(multiCTAPopUp.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, multiCTAPopUp.getBanner_id());
        }
        if (Intrinsics.e(multiCTAPopUp.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, multiCTAPopUp.getWidget_id());
    }
}
