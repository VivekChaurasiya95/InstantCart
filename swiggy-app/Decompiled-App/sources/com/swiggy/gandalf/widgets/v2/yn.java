package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class yn extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0025. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LotteCardInfo lotteCardInfoDecode;
        long jBeginMessage = protoReader.beginMessage();
        LotteCardInfo lotteCardInfo = null;
        Cta ctaDecode = null;
        FrequencyCappingInfo frequencyCappingInfoDecode = null;
        PlanDetails planDetailsDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode11;
            if (iNextTag == -1) {
                return new SwiggyOneNBAWidget(lotteCardInfo, str, strDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, ctaDecode, strDecode7, strDecode8, frequencyCappingInfoDecode, strDecode9, strDecode10, planDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    lotteCardInfoDecode = LotteCardInfo.ADAPTER.decode(protoReader);
                    strDecode11 = str;
                    break;
                case 2:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 7:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 8:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 9:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 10:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 11:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 12:
                    frequencyCappingInfoDecode = FrequencyCappingInfo.ADAPTER.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 13:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 14:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                case 15:
                    planDetailsDecode = PlanDetails.ADAPTER.decode(protoReader);
                    strDecode11 = str;
                    lotteCardInfoDecode = lotteCardInfo;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    lotteCardInfoDecode = lotteCardInfo;
                    strDecode11 = str;
                    break;
            }
            lotteCardInfo = lotteCardInfoDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SwiggyOneNBAWidget swiggyOneNBAWidget = (SwiggyOneNBAWidget) obj;
        if (!Intrinsics.e(swiggyOneNBAWidget.getHeader_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, swiggyOneNBAWidget.getHeader_text());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getHeader_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, swiggyOneNBAWidget.getHeader_text_color());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getBg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, swiggyOneNBAWidget.getBg_color());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, swiggyOneNBAWidget.getSub_text());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, swiggyOneNBAWidget.getSub_text_color());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getImage_button(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, swiggyOneNBAWidget.getImage_button());
        }
        if (swiggyOneNBAWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 9, swiggyOneNBAWidget.getCta());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, swiggyOneNBAWidget.getBanner_id());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getBg_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, swiggyOneNBAWidget.getBg_image());
        }
        if (swiggyOneNBAWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 12, swiggyOneNBAWidget.getFrequency_capping_info());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getPre_logo_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, swiggyOneNBAWidget.getPre_logo_text());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getPre_logo_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, swiggyOneNBAWidget.getPre_logo_text_color());
        }
        if (swiggyOneNBAWidget.getPlan_details() != null) {
            PlanDetails.ADAPTER.encodeWithTag(protoWriter, 15, swiggyOneNBAWidget.getPlan_details());
        }
        LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 1, swiggyOneNBAWidget.getLogo_lottie());
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, swiggyOneNBAWidget.getLogo_image());
        protoWriter.writeBytes(swiggyOneNBAWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SwiggyOneNBAWidget swiggyOneNBAWidget = (SwiggyOneNBAWidget) obj;
        int iEncodedSizeWithTag = LotteCardInfo.ADAPTER.encodedSizeWithTag(1, swiggyOneNBAWidget.getLogo_lottie()) + swiggyOneNBAWidget.unknownFields().e();
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag2 = protoAdapter.encodedSizeWithTag(2, swiggyOneNBAWidget.getLogo_image()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(swiggyOneNBAWidget.getHeader_text(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(3, swiggyOneNBAWidget.getHeader_text());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getHeader_text_color(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(4, swiggyOneNBAWidget.getHeader_text_color());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getBg_color(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(5, swiggyOneNBAWidget.getBg_color());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getSub_text(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(6, swiggyOneNBAWidget.getSub_text());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getSub_text_color(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(7, swiggyOneNBAWidget.getSub_text_color());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getImage_button(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(8, swiggyOneNBAWidget.getImage_button());
        }
        if (swiggyOneNBAWidget.getCta() != null) {
            iEncodedSizeWithTag2 += Cta.ADAPTER.encodedSizeWithTag(9, swiggyOneNBAWidget.getCta());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getBanner_id(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(10, swiggyOneNBAWidget.getBanner_id());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getBg_image(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(11, swiggyOneNBAWidget.getBg_image());
        }
        if (swiggyOneNBAWidget.getFrequency_capping_info() != null) {
            iEncodedSizeWithTag2 += FrequencyCappingInfo.ADAPTER.encodedSizeWithTag(12, swiggyOneNBAWidget.getFrequency_capping_info());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getPre_logo_text(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(13, swiggyOneNBAWidget.getPre_logo_text());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getPre_logo_text_color(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(14, swiggyOneNBAWidget.getPre_logo_text_color());
        }
        return swiggyOneNBAWidget.getPlan_details() != null ? PlanDetails.ADAPTER.encodedSizeWithTag(15, swiggyOneNBAWidget.getPlan_details()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SwiggyOneNBAWidget swiggyOneNBAWidget = (SwiggyOneNBAWidget) obj;
        LotteCardInfo logo_lottie = swiggyOneNBAWidget.getLogo_lottie();
        LotteCardInfo lotteCardInfoRedact = logo_lottie != null ? LotteCardInfo.ADAPTER.redact(logo_lottie) : null;
        Cta cta = swiggyOneNBAWidget.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        FrequencyCappingInfo frequency_capping_info = swiggyOneNBAWidget.getFrequency_capping_info();
        FrequencyCappingInfo frequencyCappingInfoRedact = frequency_capping_info != null ? FrequencyCappingInfo.ADAPTER.redact(frequency_capping_info) : null;
        PlanDetails plan_details = swiggyOneNBAWidget.getPlan_details();
        return SwiggyOneNBAWidget.a(swiggyOneNBAWidget, lotteCardInfoRedact, ctaRedact, frequencyCappingInfoRedact, plan_details != null ? PlanDetails.ADAPTER.redact(plan_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SwiggyOneNBAWidget swiggyOneNBAWidget = (SwiggyOneNBAWidget) obj;
        reverseProtoWriter.writeBytes(swiggyOneNBAWidget.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(reverseProtoWriter, 2, swiggyOneNBAWidget.getLogo_image());
        LotteCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, swiggyOneNBAWidget.getLogo_lottie());
        if (swiggyOneNBAWidget.getPlan_details() != null) {
            PlanDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 15, swiggyOneNBAWidget.getPlan_details());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getPre_logo_text_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 14, swiggyOneNBAWidget.getPre_logo_text_color());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getPre_logo_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 13, swiggyOneNBAWidget.getPre_logo_text());
        }
        if (swiggyOneNBAWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 12, swiggyOneNBAWidget.getFrequency_capping_info());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getBg_image(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 11, swiggyOneNBAWidget.getBg_image());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getBanner_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 10, swiggyOneNBAWidget.getBanner_id());
        }
        if (swiggyOneNBAWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 9, swiggyOneNBAWidget.getCta());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getImage_button(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 8, swiggyOneNBAWidget.getImage_button());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getSub_text_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 7, swiggyOneNBAWidget.getSub_text_color());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getSub_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, swiggyOneNBAWidget.getSub_text());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getBg_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, swiggyOneNBAWidget.getBg_color());
        }
        if (!Intrinsics.e(swiggyOneNBAWidget.getHeader_text_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, swiggyOneNBAWidget.getHeader_text_color());
        }
        if (Intrinsics.e(swiggyOneNBAWidget.getHeader_text(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 3, swiggyOneNBAWidget.getHeader_text());
    }
}
