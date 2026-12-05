package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class jh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        PastOrderCTAEnum pastOrderCTAEnumDecode = PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        boolean zBooleanValue = false;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        Map<String, ?> mapDecode = null;
        ReorderCTAMeta reorderCTAMetaDecode = null;
        RatingCTAMeta ratingCTAMetaDecode = null;
        RatingCTAMeta ratingCTAMetaDecode2 = null;
        RatingCTAMeta ratingCTAMetaDecode3 = null;
        RefundDetailsCTAMeta refundDetailsCTAMetaDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            PastOrderCTAEnum pastOrderCTAEnum = pastOrderCTAEnumDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PastOrderCTA(pastOrderCTAEnum, iIntValue, strDecode, strDecode4, strDecode2, zBooleanValue, strDecode3, mapDecode, reorderCTAMetaDecode, ratingCTAMetaDecode, ratingCTAMetaDecode2, ratingCTAMetaDecode3, refundDetailsCTAMetaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    try {
                        pastOrderCTAEnumDecode = PastOrderCTAEnum.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        pastOrderCTAEnumDecode = pastOrderCTAEnum;
                        strDecode = strDecode;
                        strDecode4 = strDecode4;
                        iIntValue = iIntValue;
                    }
                    break;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    break;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    break;
                case 8:
                    mapDecode = ProtoAdapter.STRUCT_MAP.decode(protoReader);
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    break;
                case 9:
                    reorderCTAMetaDecode = ReorderCTAMeta.ADAPTER.decode(protoReader);
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    break;
                case 10:
                    ratingCTAMetaDecode = RatingCTAMeta.ADAPTER.decode(protoReader);
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    break;
                case 11:
                    ratingCTAMetaDecode2 = RatingCTAMeta.ADAPTER.decode(protoReader);
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    break;
                case 12:
                    ratingCTAMetaDecode3 = RatingCTAMeta.ADAPTER.decode(protoReader);
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    break;
                case 13:
                    refundDetailsCTAMetaDecode = RefundDetailsCTAMeta.ADAPTER.decode(protoReader);
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    pastOrderCTAEnumDecode = pastOrderCTAEnum;
                    strDecode = strDecode;
                    strDecode4 = strDecode4;
                    iIntValue = iIntValue;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PastOrderCTA pastOrderCTA = (PastOrderCTA) obj;
        if (!Intrinsics.e(pastOrderCTA.getType(), PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_INVALID.INSTANCE)) {
            PastOrderCTAEnum.ADAPTER.encodeWithTag(protoWriter, 1, pastOrderCTA.getType());
        }
        if (pastOrderCTA.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(pastOrderCTA.getPriority()));
        }
        if (!Intrinsics.e(pastOrderCTA.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, pastOrderCTA.getTitle());
        }
        if (!Intrinsics.e(pastOrderCTA.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, pastOrderCTA.getSub_title());
        }
        if (!Intrinsics.e(pastOrderCTA.getSuper_script_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, pastOrderCTA.getSuper_script_text());
        }
        if (pastOrderCTA.getIs_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(pastOrderCTA.getIs_enabled()));
        }
        if (!Intrinsics.e(pastOrderCTA.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, pastOrderCTA.getLink());
        }
        if (pastOrderCTA.getCta_meta() != null) {
            ProtoAdapter.STRUCT_MAP.encodeWithTag(protoWriter, 8, pastOrderCTA.getCta_meta());
        }
        ReorderCTAMeta.ADAPTER.encodeWithTag(protoWriter, 9, pastOrderCTA.getReorder_meta());
        ProtoAdapter<RatingCTAMeta> protoAdapter = RatingCTAMeta.ADAPTER;
        protoAdapter.encodeWithTag(protoWriter, 10, pastOrderCTA.getRate_order_meta());
        protoAdapter.encodeWithTag(protoWriter, 11, pastOrderCTA.getRate_food_meta());
        protoAdapter.encodeWithTag(protoWriter, 12, pastOrderCTA.getRate_delivery_meta());
        RefundDetailsCTAMeta.ADAPTER.encodeWithTag(protoWriter, 13, pastOrderCTA.getRefund_details_meta());
        protoWriter.writeBytes(pastOrderCTA.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PastOrderCTA pastOrderCTA = (PastOrderCTA) obj;
        int iE = pastOrderCTA.unknownFields().e();
        if (!Intrinsics.e(pastOrderCTA.getType(), PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_INVALID.INSTANCE)) {
            iE += PastOrderCTAEnum.ADAPTER.encodedSizeWithTag(1, pastOrderCTA.getType());
        }
        if (pastOrderCTA.getPriority() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(pastOrderCTA.getPriority()));
        }
        if (!Intrinsics.e(pastOrderCTA.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, pastOrderCTA.getTitle());
        }
        if (!Intrinsics.e(pastOrderCTA.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, pastOrderCTA.getSub_title());
        }
        if (!Intrinsics.e(pastOrderCTA.getSuper_script_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, pastOrderCTA.getSuper_script_text());
        }
        if (pastOrderCTA.getIs_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(pastOrderCTA.getIs_enabled()));
        }
        if (!Intrinsics.e(pastOrderCTA.getLink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, pastOrderCTA.getLink());
        }
        if (pastOrderCTA.getCta_meta() != null) {
            iE += ProtoAdapter.STRUCT_MAP.encodedSizeWithTag(8, pastOrderCTA.getCta_meta());
        }
        int iEncodedSizeWithTag = ReorderCTAMeta.ADAPTER.encodedSizeWithTag(9, pastOrderCTA.getReorder_meta()) + iE;
        ProtoAdapter<RatingCTAMeta> protoAdapter = RatingCTAMeta.ADAPTER;
        return RefundDetailsCTAMeta.ADAPTER.encodedSizeWithTag(13, pastOrderCTA.getRefund_details_meta()) + protoAdapter.encodedSizeWithTag(12, pastOrderCTA.getRate_delivery_meta()) + protoAdapter.encodedSizeWithTag(11, pastOrderCTA.getRate_food_meta()) + protoAdapter.encodedSizeWithTag(10, pastOrderCTA.getRate_order_meta()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PastOrderCTA pastOrderCTA = (PastOrderCTA) obj;
        Map<String, ?> cta_meta = pastOrderCTA.getCta_meta();
        Map<String, ?> mapRedact = cta_meta != null ? ProtoAdapter.STRUCT_MAP.redact(cta_meta) : null;
        ReorderCTAMeta reorder_meta = pastOrderCTA.getReorder_meta();
        ReorderCTAMeta reorderCTAMetaRedact = reorder_meta != null ? ReorderCTAMeta.ADAPTER.redact(reorder_meta) : null;
        RatingCTAMeta rate_order_meta = pastOrderCTA.getRate_order_meta();
        RatingCTAMeta ratingCTAMetaRedact = rate_order_meta != null ? RatingCTAMeta.ADAPTER.redact(rate_order_meta) : null;
        RatingCTAMeta rate_food_meta = pastOrderCTA.getRate_food_meta();
        RatingCTAMeta ratingCTAMetaRedact2 = rate_food_meta != null ? RatingCTAMeta.ADAPTER.redact(rate_food_meta) : null;
        RatingCTAMeta rate_delivery_meta = pastOrderCTA.getRate_delivery_meta();
        RatingCTAMeta ratingCTAMetaRedact3 = rate_delivery_meta != null ? RatingCTAMeta.ADAPTER.redact(rate_delivery_meta) : null;
        RefundDetailsCTAMeta refund_details_meta = pastOrderCTA.getRefund_details_meta();
        return PastOrderCTA.a(pastOrderCTA, mapRedact, reorderCTAMetaRedact, ratingCTAMetaRedact, ratingCTAMetaRedact2, ratingCTAMetaRedact3, refund_details_meta != null ? RefundDetailsCTAMeta.ADAPTER.redact(refund_details_meta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PastOrderCTA pastOrderCTA = (PastOrderCTA) obj;
        reverseProtoWriter.writeBytes(pastOrderCTA.unknownFields());
        RefundDetailsCTAMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 13, pastOrderCTA.getRefund_details_meta());
        ProtoAdapter<RatingCTAMeta> protoAdapter = RatingCTAMeta.ADAPTER;
        protoAdapter.encodeWithTag(reverseProtoWriter, 12, pastOrderCTA.getRate_delivery_meta());
        protoAdapter.encodeWithTag(reverseProtoWriter, 11, pastOrderCTA.getRate_food_meta());
        protoAdapter.encodeWithTag(reverseProtoWriter, 10, pastOrderCTA.getRate_order_meta());
        ReorderCTAMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 9, pastOrderCTA.getReorder_meta());
        if (pastOrderCTA.getCta_meta() != null) {
            ProtoAdapter.STRUCT_MAP.encodeWithTag(reverseProtoWriter, 8, pastOrderCTA.getCta_meta());
        }
        if (!Intrinsics.e(pastOrderCTA.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, pastOrderCTA.getLink());
        }
        if (pastOrderCTA.getIs_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(pastOrderCTA.getIs_enabled()));
        }
        if (!Intrinsics.e(pastOrderCTA.getSuper_script_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, pastOrderCTA.getSuper_script_text());
        }
        if (!Intrinsics.e(pastOrderCTA.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, pastOrderCTA.getSub_title());
        }
        if (!Intrinsics.e(pastOrderCTA.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, pastOrderCTA.getTitle());
        }
        if (pastOrderCTA.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(pastOrderCTA.getPriority()));
        }
        if (Intrinsics.e(pastOrderCTA.getType(), PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_INVALID.INSTANCE)) {
            return;
        }
        PastOrderCTAEnum.ADAPTER.encodeWithTag(reverseProtoWriter, 1, pastOrderCTA.getType());
    }
}
