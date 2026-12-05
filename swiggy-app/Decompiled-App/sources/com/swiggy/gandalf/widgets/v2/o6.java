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
public final class o6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FYIBannerType fYIBannerTypeDecode = FYIBannerType.FYI_BANNER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        FYIBanner.RenderableInfo renderableInfoDecode = null;
        FYIBanner.RenderableInfo renderableInfoDecode2 = null;
        FreeDeliveryInfo freeDeliveryInfoDecode = null;
        Cta ctaDecode = null;
        FrequencyCappingInfo frequencyCappingInfoDecode = null;
        Analytics analyticsDecode = null;
        boolean zBooleanValue = false;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            FYIBannerType fYIBannerType = fYIBannerTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FYIBanner(strDecode5, fYIBannerType, renderableInfoDecode, renderableInfoDecode2, zBooleanValue, freeDeliveryInfoDecode, ctaDecode, strDecode6, strDecode, frequencyCappingInfoDecode, strDecode2, analyticsDecode, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                case 2:
                    try {
                        fYIBannerTypeDecode = FYIBannerType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        fYIBannerTypeDecode = fYIBannerType;
                        strDecode5 = strDecode5;
                        strDecode = strDecode;
                        strDecode6 = strDecode6;
                    }
                    break;
                case 3:
                    renderableInfoDecode = FYIBanner.RenderableInfo.ADAPTER.decode(protoReader);
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                case 4:
                    renderableInfoDecode2 = FYIBanner.RenderableInfo.ADAPTER.decode(protoReader);
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                case 6:
                    freeDeliveryInfoDecode = FreeDeliveryInfo.ADAPTER.decode(protoReader);
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                case 7:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                case 8:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                case 9:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                case 10:
                    frequencyCappingInfoDecode = FrequencyCappingInfo.ADAPTER.decode(protoReader);
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                case 11:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                case 12:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                case 13:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                case 14:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    fYIBannerTypeDecode = fYIBannerType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    fYIBannerTypeDecode = fYIBannerType;
                    strDecode5 = strDecode5;
                    strDecode = strDecode;
                    strDecode6 = strDecode6;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FYIBanner fYIBanner = (FYIBanner) obj;
        if (!Intrinsics.e(fYIBanner.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, fYIBanner.getColor());
        }
        if (!Intrinsics.e(fYIBanner.getBanner_type(), FYIBannerType.FYI_BANNER_TYPE_INVALID.INSTANCE)) {
            FYIBannerType.ADAPTER.encodeWithTag(protoWriter, 2, fYIBanner.getBanner_type());
        }
        if (fYIBanner.getTitle() != null) {
            FYIBanner.RenderableInfo.ADAPTER.encodeWithTag(protoWriter, 3, fYIBanner.getTitle());
        }
        if (fYIBanner.getSubtitle() != null) {
            FYIBanner.RenderableInfo.ADAPTER.encodeWithTag(protoWriter, 4, fYIBanner.getSubtitle());
        }
        if (fYIBanner.getCross_button()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(fYIBanner.getCross_button()));
        }
        if (fYIBanner.getInfo() != null) {
            FreeDeliveryInfo.ADAPTER.encodeWithTag(protoWriter, 6, fYIBanner.getInfo());
        }
        if (fYIBanner.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 7, fYIBanner.getCta());
        }
        if (!Intrinsics.e(fYIBanner.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, fYIBanner.getImage_id());
        }
        if (!Intrinsics.e(fYIBanner.getRight_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, fYIBanner.getRight_image_id());
        }
        if (fYIBanner.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 10, fYIBanner.getFrequency_capping_info());
        }
        if (!Intrinsics.e(fYIBanner.getLeft_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, fYIBanner.getLeft_image_id());
        }
        if (fYIBanner.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 12, fYIBanner.getAnalytics());
        }
        if (!Intrinsics.e(fYIBanner.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, fYIBanner.getId());
        }
        if (!Intrinsics.e(fYIBanner.getInline_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, fYIBanner.getInline_image_id());
        }
        protoWriter.writeBytes(fYIBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FYIBanner fYIBanner = (FYIBanner) obj;
        int iE = fYIBanner.unknownFields().e();
        if (!Intrinsics.e(fYIBanner.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, fYIBanner.getColor());
        }
        if (!Intrinsics.e(fYIBanner.getBanner_type(), FYIBannerType.FYI_BANNER_TYPE_INVALID.INSTANCE)) {
            iE += FYIBannerType.ADAPTER.encodedSizeWithTag(2, fYIBanner.getBanner_type());
        }
        if (fYIBanner.getTitle() != null) {
            iE += FYIBanner.RenderableInfo.ADAPTER.encodedSizeWithTag(3, fYIBanner.getTitle());
        }
        if (fYIBanner.getSubtitle() != null) {
            iE += FYIBanner.RenderableInfo.ADAPTER.encodedSizeWithTag(4, fYIBanner.getSubtitle());
        }
        if (fYIBanner.getCross_button()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(fYIBanner.getCross_button()));
        }
        if (fYIBanner.getInfo() != null) {
            iE += FreeDeliveryInfo.ADAPTER.encodedSizeWithTag(6, fYIBanner.getInfo());
        }
        if (fYIBanner.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(7, fYIBanner.getCta());
        }
        if (!Intrinsics.e(fYIBanner.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, fYIBanner.getImage_id());
        }
        if (!Intrinsics.e(fYIBanner.getRight_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, fYIBanner.getRight_image_id());
        }
        if (fYIBanner.getFrequency_capping_info() != null) {
            iE += FrequencyCappingInfo.ADAPTER.encodedSizeWithTag(10, fYIBanner.getFrequency_capping_info());
        }
        if (!Intrinsics.e(fYIBanner.getLeft_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, fYIBanner.getLeft_image_id());
        }
        if (fYIBanner.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(12, fYIBanner.getAnalytics());
        }
        if (!Intrinsics.e(fYIBanner.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, fYIBanner.getId());
        }
        return !Intrinsics.e(fYIBanner.getInline_image_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(14, fYIBanner.getInline_image_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FYIBanner fYIBanner = (FYIBanner) obj;
        FYIBanner.RenderableInfo title = fYIBanner.getTitle();
        FYIBanner.RenderableInfo renderableInfoRedact = title != null ? FYIBanner.RenderableInfo.ADAPTER.redact(title) : null;
        FYIBanner.RenderableInfo subtitle = fYIBanner.getSubtitle();
        FYIBanner.RenderableInfo renderableInfoRedact2 = subtitle != null ? FYIBanner.RenderableInfo.ADAPTER.redact(subtitle) : null;
        FreeDeliveryInfo info = fYIBanner.getInfo();
        FreeDeliveryInfo freeDeliveryInfoRedact = info != null ? FreeDeliveryInfo.ADAPTER.redact(info) : null;
        Cta cta = fYIBanner.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        FrequencyCappingInfo frequency_capping_info = fYIBanner.getFrequency_capping_info();
        FrequencyCappingInfo frequencyCappingInfoRedact = frequency_capping_info != null ? FrequencyCappingInfo.ADAPTER.redact(frequency_capping_info) : null;
        Analytics analytics = fYIBanner.getAnalytics();
        return FYIBanner.a(fYIBanner, renderableInfoRedact, renderableInfoRedact2, freeDeliveryInfoRedact, ctaRedact, frequencyCappingInfoRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FYIBanner fYIBanner = (FYIBanner) obj;
        reverseProtoWriter.writeBytes(fYIBanner.unknownFields());
        if (!Intrinsics.e(fYIBanner.getInline_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, fYIBanner.getInline_image_id());
        }
        if (!Intrinsics.e(fYIBanner.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, fYIBanner.getId());
        }
        if (fYIBanner.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 12, fYIBanner.getAnalytics());
        }
        if (!Intrinsics.e(fYIBanner.getLeft_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, fYIBanner.getLeft_image_id());
        }
        if (fYIBanner.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 10, fYIBanner.getFrequency_capping_info());
        }
        if (!Intrinsics.e(fYIBanner.getRight_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, fYIBanner.getRight_image_id());
        }
        if (!Intrinsics.e(fYIBanner.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, fYIBanner.getImage_id());
        }
        if (fYIBanner.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 7, fYIBanner.getCta());
        }
        if (fYIBanner.getInfo() != null) {
            FreeDeliveryInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, fYIBanner.getInfo());
        }
        if (fYIBanner.getCross_button()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(fYIBanner.getCross_button()));
        }
        if (fYIBanner.getSubtitle() != null) {
            FYIBanner.RenderableInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, fYIBanner.getSubtitle());
        }
        if (fYIBanner.getTitle() != null) {
            FYIBanner.RenderableInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, fYIBanner.getTitle());
        }
        if (!Intrinsics.e(fYIBanner.getBanner_type(), FYIBannerType.FYI_BANNER_TYPE_INVALID.INSTANCE)) {
            FYIBannerType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, fYIBanner.getBanner_type());
        }
        if (Intrinsics.e(fYIBanner.getColor(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, fYIBanner.getColor());
    }
}
