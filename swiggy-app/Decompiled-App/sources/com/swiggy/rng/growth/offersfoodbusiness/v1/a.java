package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        HeaderTypeV2.HEADER_TYPE_V2_INVALID header_type_v2_invalid = HeaderTypeV2.HEADER_TYPE_V2_INVALID.INSTANCE;
        SecondaryHeaderType.SECONDARY_HEADER_TYPE_INVALID secondary_header_type_invalid = SecondaryHeaderType.SECONDARY_HEADER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        DiscountCalloutInfo discountCalloutInfoDecode = null;
        LogoCtx logoCtxDecode = null;
        SecondaryHeaderType secondaryHeaderTypeDecode = secondary_header_type_invalid;
        String strDecode5 = strDecode4;
        HeaderTypeV2 headerTypeV2Decode = header_type_v2_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AggregatedDiscountInfoV3(strDecode5, strDecode, strDecode2, headerTypeV2Decode, strDecode3, discountCalloutInfoDecode, logoCtxDecode, strDecode4, secondaryHeaderTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    secondaryHeaderTypeDecode = secondaryHeaderTypeDecode;
                    strDecode5 = strDecode5;
                    try {
                        strDecode5 = strDecode5;
                        headerTypeV2Decode = HeaderTypeV2.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        strDecode5 = strDecode5;
                        strDecode = strDecode;
                    }
                    secondaryHeaderTypeDecode = secondaryHeaderTypeDecode;
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    discountCalloutInfoDecode = DiscountCalloutInfo.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    try {
                        secondaryHeaderTypeDecode = SecondaryHeaderType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        strDecode5 = strDecode5;
                        strDecode = strDecode;
                        secondaryHeaderTypeDecode = secondaryHeaderTypeDecode;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode5 = strDecode5;
                    strDecode = strDecode;
                    secondaryHeaderTypeDecode = secondaryHeaderTypeDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) obj;
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, aggregatedDiscountInfoV3.getHeader_());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getSub_header(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, aggregatedDiscountInfoV3.getSub_header());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getDiscount_tag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, aggregatedDiscountInfoV3.getDiscount_tag());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getHeader_type_v2(), HeaderTypeV2.HEADER_TYPE_V2_INVALID.INSTANCE)) {
            HeaderTypeV2.ADAPTER.encodeWithTag(protoWriter, 4, aggregatedDiscountInfoV3.getHeader_type_v2());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getSecondary_discount_callout(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, aggregatedDiscountInfoV3.getSecondary_discount_callout());
        }
        if (aggregatedDiscountInfoV3.getDiscount_callout_info() != null) {
            DiscountCalloutInfo.ADAPTER.encodeWithTag(protoWriter, 6, aggregatedDiscountInfoV3.getDiscount_callout_info());
        }
        if (aggregatedDiscountInfoV3.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 7, aggregatedDiscountInfoV3.getLogo_ctx());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getFooter_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, aggregatedDiscountInfoV3.getFooter_text());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getSecondary_header_type(), SecondaryHeaderType.SECONDARY_HEADER_TYPE_INVALID.INSTANCE)) {
            SecondaryHeaderType.ADAPTER.encodeWithTag(protoWriter, 9, aggregatedDiscountInfoV3.getSecondary_header_type());
        }
        protoWriter.writeBytes(aggregatedDiscountInfoV3.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) obj;
        int iE = aggregatedDiscountInfoV3.unknownFields().e();
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, aggregatedDiscountInfoV3.getHeader_());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getSub_header(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, aggregatedDiscountInfoV3.getSub_header());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getDiscount_tag(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, aggregatedDiscountInfoV3.getDiscount_tag());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getHeader_type_v2(), HeaderTypeV2.HEADER_TYPE_V2_INVALID.INSTANCE)) {
            iE += HeaderTypeV2.ADAPTER.encodedSizeWithTag(4, aggregatedDiscountInfoV3.getHeader_type_v2());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getSecondary_discount_callout(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, aggregatedDiscountInfoV3.getSecondary_discount_callout());
        }
        if (aggregatedDiscountInfoV3.getDiscount_callout_info() != null) {
            iE += DiscountCalloutInfo.ADAPTER.encodedSizeWithTag(6, aggregatedDiscountInfoV3.getDiscount_callout_info());
        }
        if (aggregatedDiscountInfoV3.getLogo_ctx() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(7, aggregatedDiscountInfoV3.getLogo_ctx());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getFooter_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, aggregatedDiscountInfoV3.getFooter_text());
        }
        return !Intrinsics.e(aggregatedDiscountInfoV3.getSecondary_header_type(), SecondaryHeaderType.SECONDARY_HEADER_TYPE_INVALID.INSTANCE) ? SecondaryHeaderType.ADAPTER.encodedSizeWithTag(9, aggregatedDiscountInfoV3.getSecondary_header_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) obj;
        DiscountCalloutInfo discount_callout_info = aggregatedDiscountInfoV3.getDiscount_callout_info();
        DiscountCalloutInfo discountCalloutInfoRedact = discount_callout_info != null ? DiscountCalloutInfo.ADAPTER.redact(discount_callout_info) : null;
        LogoCtx logo_ctx = aggregatedDiscountInfoV3.getLogo_ctx();
        return AggregatedDiscountInfoV3.a(aggregatedDiscountInfoV3, discountCalloutInfoRedact, logo_ctx != null ? LogoCtx.ADAPTER.redact(logo_ctx) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) obj;
        reverseProtoWriter.writeBytes(aggregatedDiscountInfoV3.unknownFields());
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getSecondary_header_type(), SecondaryHeaderType.SECONDARY_HEADER_TYPE_INVALID.INSTANCE)) {
            SecondaryHeaderType.ADAPTER.encodeWithTag(reverseProtoWriter, 9, aggregatedDiscountInfoV3.getSecondary_header_type());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getFooter_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, aggregatedDiscountInfoV3.getFooter_text());
        }
        if (aggregatedDiscountInfoV3.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 7, aggregatedDiscountInfoV3.getLogo_ctx());
        }
        if (aggregatedDiscountInfoV3.getDiscount_callout_info() != null) {
            DiscountCalloutInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, aggregatedDiscountInfoV3.getDiscount_callout_info());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getSecondary_discount_callout(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, aggregatedDiscountInfoV3.getSecondary_discount_callout());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getHeader_type_v2(), HeaderTypeV2.HEADER_TYPE_V2_INVALID.INSTANCE)) {
            HeaderTypeV2.ADAPTER.encodeWithTag(reverseProtoWriter, 4, aggregatedDiscountInfoV3.getHeader_type_v2());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getDiscount_tag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, aggregatedDiscountInfoV3.getDiscount_tag());
        }
        if (!Intrinsics.e(aggregatedDiscountInfoV3.getSub_header(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, aggregatedDiscountInfoV3.getSub_header());
        }
        if (Intrinsics.e(aggregatedDiscountInfoV3.getHeader_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, aggregatedDiscountInfoV3.getHeader_());
    }
}
