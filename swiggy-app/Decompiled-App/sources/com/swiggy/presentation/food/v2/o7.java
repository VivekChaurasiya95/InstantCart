package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.rng.growth.offersfoodbusiness.v1.BadgeType;
import com.swiggy.rng.growth.offersfoodbusiness.v1.MovComputationType;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o7 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0029. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        MovComputationType movComputationType;
        String str;
        int i2;
        BadgeType badgeTypeDecode = BadgeType.BADGE_TYPE_INVALID.INSTANCE;
        MovComputationType.MOV_COMPUTATION_TYPE_INVALID mov_computation_type_invalid = MovComputationType.MOV_COMPUTATION_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        DiscountInfo discountInfoDecode = null;
        NudgeTagInfo nudgeTagInfoDecode = null;
        NudgeBannerStyling nudgeBannerStylingDecode = null;
        NudgeBannerStyling nudgeBannerStylingDecode2 = null;
        com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx logoCtxDecode = null;
        MovComputationType movComputationTypeDecode = mov_computation_type_invalid;
        int iIntValue5 = 0;
        while (true) {
            BadgeType badgeType = badgeTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NudgeBanner(iIntValue5, iIntValue, iIntValue2, strDecode, discountInfoDecode, strDecode2, strDecode3, iIntValue3, iIntValue4, strDecode4, nudgeTagInfoDecode, nudgeBannerStylingDecode, nudgeBannerStylingDecode2, logoCtxDecode, badgeType, movComputationTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue5 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    badgeTypeDecode = badgeType;
                    break;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    badgeTypeDecode = badgeType;
                    break;
                case 3:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    badgeTypeDecode = badgeType;
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    badgeTypeDecode = badgeType;
                    break;
                case 5:
                    discountInfoDecode = DiscountInfo.ADAPTER.decode(protoReader);
                    badgeTypeDecode = badgeType;
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    badgeTypeDecode = badgeType;
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    badgeTypeDecode = badgeType;
                    break;
                case 8:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    badgeTypeDecode = badgeType;
                    break;
                case 9:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    badgeTypeDecode = badgeType;
                    break;
                case 10:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    badgeTypeDecode = badgeType;
                    break;
                case 11:
                    nudgeTagInfoDecode = NudgeTagInfo.ADAPTER.decode(protoReader);
                    badgeTypeDecode = badgeType;
                    break;
                case 12:
                    nudgeBannerStylingDecode = NudgeBannerStyling.ADAPTER.decode(protoReader);
                    badgeTypeDecode = badgeType;
                    break;
                case 13:
                    nudgeBannerStylingDecode2 = NudgeBannerStyling.ADAPTER.decode(protoReader);
                    badgeTypeDecode = badgeType;
                    break;
                case 14:
                    logoCtxDecode = com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx.ADAPTER.decode(protoReader);
                    badgeTypeDecode = badgeType;
                    break;
                case 15:
                    movComputationType = movComputationTypeDecode;
                    str = strDecode;
                    i2 = iIntValue5;
                    try {
                        badgeTypeDecode = BadgeType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        badgeTypeDecode = badgeType;
                    }
                    movComputationTypeDecode = movComputationType;
                    iIntValue5 = i2;
                    strDecode = str;
                    break;
                case 16:
                    try {
                        movComputationTypeDecode = MovComputationType.ADAPTER.decode(protoReader);
                        badgeTypeDecode = badgeType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        movComputationType = movComputationTypeDecode;
                        str = strDecode;
                        i2 = iIntValue5;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        badgeTypeDecode = badgeType;
                        movComputationTypeDecode = movComputationType;
                        iIntValue5 = i2;
                        strDecode = str;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    movComputationType = movComputationTypeDecode;
                    str = strDecode;
                    i2 = iIntValue5;
                    badgeTypeDecode = badgeType;
                    movComputationTypeDecode = movComputationType;
                    iIntValue5 = i2;
                    strDecode = str;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NudgeBanner nudgeBanner = (NudgeBanner) obj;
        if (nudgeBanner.getMin_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(nudgeBanner.getMin_value()));
        }
        if (nudgeBanner.getMax_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(nudgeBanner.getMax_value()));
        }
        if (nudgeBanner.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(nudgeBanner.getPriority()));
        }
        if (!Intrinsics.e(nudgeBanner.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, nudgeBanner.getCoupon_code());
        }
        if (nudgeBanner.getDiscount_info() != null) {
            DiscountInfo.ADAPTER.encodeWithTag(protoWriter, 5, nudgeBanner.getDiscount_info());
        }
        if (!Intrinsics.e(nudgeBanner.getLocked_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, nudgeBanner.getLocked_message());
        }
        if (!Intrinsics.e(nudgeBanner.getUnlocked_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, nudgeBanner.getUnlocked_message());
        }
        if (nudgeBanner.getMin_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(nudgeBanner.getMin_item_count()));
        }
        if (nudgeBanner.getMax_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 9, Integer.valueOf(nudgeBanner.getMax_item_count()));
        }
        if (!Intrinsics.e(nudgeBanner.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, nudgeBanner.getType());
        }
        if (nudgeBanner.getNudge_tag_info() != null) {
            NudgeTagInfo.ADAPTER.encodeWithTag(protoWriter, 11, nudgeBanner.getNudge_tag_info());
        }
        if (nudgeBanner.getStyling() != null) {
            NudgeBannerStyling.ADAPTER.encodeWithTag(protoWriter, 12, nudgeBanner.getStyling());
        }
        if (nudgeBanner.getUnlocked_styling() != null) {
            NudgeBannerStyling.ADAPTER.encodeWithTag(protoWriter, 13, nudgeBanner.getUnlocked_styling());
        }
        if (nudgeBanner.getLogo_ctx() != null) {
            com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx.ADAPTER.encodeWithTag(protoWriter, 14, nudgeBanner.getLogo_ctx());
        }
        if (!Intrinsics.e(nudgeBanner.getBadge_type(), BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            BadgeType.ADAPTER.encodeWithTag(protoWriter, 15, nudgeBanner.getBadge_type());
        }
        if (!Intrinsics.e(nudgeBanner.getMov_computation_type(), MovComputationType.MOV_COMPUTATION_TYPE_INVALID.INSTANCE)) {
            MovComputationType.ADAPTER.encodeWithTag(protoWriter, 16, nudgeBanner.getMov_computation_type());
        }
        protoWriter.writeBytes(nudgeBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NudgeBanner nudgeBanner = (NudgeBanner) obj;
        int iE = nudgeBanner.unknownFields().e();
        if (nudgeBanner.getMin_value() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(nudgeBanner.getMin_value()));
        }
        if (nudgeBanner.getMax_value() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(nudgeBanner.getMax_value()));
        }
        if (nudgeBanner.getPriority() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(nudgeBanner.getPriority()));
        }
        if (!Intrinsics.e(nudgeBanner.getCoupon_code(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, nudgeBanner.getCoupon_code());
        }
        if (nudgeBanner.getDiscount_info() != null) {
            iE += DiscountInfo.ADAPTER.encodedSizeWithTag(5, nudgeBanner.getDiscount_info());
        }
        if (!Intrinsics.e(nudgeBanner.getLocked_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, nudgeBanner.getLocked_message());
        }
        if (!Intrinsics.e(nudgeBanner.getUnlocked_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, nudgeBanner.getUnlocked_message());
        }
        if (nudgeBanner.getMin_item_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(nudgeBanner.getMin_item_count()));
        }
        if (nudgeBanner.getMax_item_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(9, Integer.valueOf(nudgeBanner.getMax_item_count()));
        }
        if (!Intrinsics.e(nudgeBanner.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, nudgeBanner.getType());
        }
        if (nudgeBanner.getNudge_tag_info() != null) {
            iE += NudgeTagInfo.ADAPTER.encodedSizeWithTag(11, nudgeBanner.getNudge_tag_info());
        }
        if (nudgeBanner.getStyling() != null) {
            iE += NudgeBannerStyling.ADAPTER.encodedSizeWithTag(12, nudgeBanner.getStyling());
        }
        if (nudgeBanner.getUnlocked_styling() != null) {
            iE += NudgeBannerStyling.ADAPTER.encodedSizeWithTag(13, nudgeBanner.getUnlocked_styling());
        }
        if (nudgeBanner.getLogo_ctx() != null) {
            iE += com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx.ADAPTER.encodedSizeWithTag(14, nudgeBanner.getLogo_ctx());
        }
        if (!Intrinsics.e(nudgeBanner.getBadge_type(), BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            iE += BadgeType.ADAPTER.encodedSizeWithTag(15, nudgeBanner.getBadge_type());
        }
        return !Intrinsics.e(nudgeBanner.getMov_computation_type(), MovComputationType.MOV_COMPUTATION_TYPE_INVALID.INSTANCE) ? MovComputationType.ADAPTER.encodedSizeWithTag(16, nudgeBanner.getMov_computation_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NudgeBanner nudgeBanner = (NudgeBanner) obj;
        DiscountInfo discount_info = nudgeBanner.getDiscount_info();
        DiscountInfo discountInfoRedact = discount_info != null ? DiscountInfo.ADAPTER.redact(discount_info) : null;
        NudgeTagInfo nudge_tag_info = nudgeBanner.getNudge_tag_info();
        NudgeTagInfo nudgeTagInfoRedact = nudge_tag_info != null ? NudgeTagInfo.ADAPTER.redact(nudge_tag_info) : null;
        NudgeBannerStyling styling = nudgeBanner.getStyling();
        NudgeBannerStyling nudgeBannerStylingRedact = styling != null ? NudgeBannerStyling.ADAPTER.redact(styling) : null;
        NudgeBannerStyling unlocked_styling = nudgeBanner.getUnlocked_styling();
        NudgeBannerStyling nudgeBannerStylingRedact2 = unlocked_styling != null ? NudgeBannerStyling.ADAPTER.redact(unlocked_styling) : null;
        com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx logo_ctx = nudgeBanner.getLogo_ctx();
        return NudgeBanner.a(nudgeBanner, discountInfoRedact, nudgeTagInfoRedact, nudgeBannerStylingRedact, nudgeBannerStylingRedact2, logo_ctx != null ? com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx.ADAPTER.redact(logo_ctx) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NudgeBanner nudgeBanner = (NudgeBanner) obj;
        reverseProtoWriter.writeBytes(nudgeBanner.unknownFields());
        if (!Intrinsics.e(nudgeBanner.getMov_computation_type(), MovComputationType.MOV_COMPUTATION_TYPE_INVALID.INSTANCE)) {
            MovComputationType.ADAPTER.encodeWithTag(reverseProtoWriter, 16, nudgeBanner.getMov_computation_type());
        }
        if (!Intrinsics.e(nudgeBanner.getBadge_type(), BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            BadgeType.ADAPTER.encodeWithTag(reverseProtoWriter, 15, nudgeBanner.getBadge_type());
        }
        if (nudgeBanner.getLogo_ctx() != null) {
            com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 14, nudgeBanner.getLogo_ctx());
        }
        if (nudgeBanner.getUnlocked_styling() != null) {
            NudgeBannerStyling.ADAPTER.encodeWithTag(reverseProtoWriter, 13, nudgeBanner.getUnlocked_styling());
        }
        if (nudgeBanner.getStyling() != null) {
            NudgeBannerStyling.ADAPTER.encodeWithTag(reverseProtoWriter, 12, nudgeBanner.getStyling());
        }
        if (nudgeBanner.getNudge_tag_info() != null) {
            NudgeTagInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 11, nudgeBanner.getNudge_tag_info());
        }
        if (!Intrinsics.e(nudgeBanner.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, nudgeBanner.getType());
        }
        if (nudgeBanner.getMax_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 9, Integer.valueOf(nudgeBanner.getMax_item_count()));
        }
        if (nudgeBanner.getMin_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(nudgeBanner.getMin_item_count()));
        }
        if (!Intrinsics.e(nudgeBanner.getUnlocked_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, nudgeBanner.getUnlocked_message());
        }
        if (!Intrinsics.e(nudgeBanner.getLocked_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, nudgeBanner.getLocked_message());
        }
        if (nudgeBanner.getDiscount_info() != null) {
            DiscountInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, nudgeBanner.getDiscount_info());
        }
        if (!Intrinsics.e(nudgeBanner.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, nudgeBanner.getCoupon_code());
        }
        if (nudgeBanner.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(nudgeBanner.getPriority()));
        }
        if (nudgeBanner.getMax_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(nudgeBanner.getMax_value()));
        }
        if (nudgeBanner.getMin_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(nudgeBanner.getMin_value()));
        }
    }
}
