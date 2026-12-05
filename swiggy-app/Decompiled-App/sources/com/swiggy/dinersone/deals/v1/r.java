package com.swiggy.dinersone.deals.v1;

import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import j$.time.Instant;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        OfferSubType offerSubType;
        OfferAvailability offerAvailability;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        OfferTypeV2 offerTypeV2Decode = OfferTypeV2.OFFER_TYPE_V2_INVALID.INSTANCE;
        OfferSubType.OFFER_SUB_TYPE_INVALID offer_sub_type_invalid = OfferSubType.OFFER_SUB_TYPE_INVALID.INSTANCE;
        OfferAvailability.OFFER_AVAILABILITY_INVALID offer_availability_invalid = OfferAvailability.OFFER_AVAILABILITY_INVALID.INSTANCE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        OfferType.OFFER_TYPE_INVALID offer_type_invalid = OfferType.OFFER_TYPE_INVALID.INSTANCE;
        ArrayList arrayList7 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        boolean zBooleanValue = false;
        LogoCtx logoCtxDecode = null;
        Coupon couponDecode = null;
        LogoCtx logoCtxDecode2 = null;
        DiscountInfo discountInfoDecode = null;
        Instant instantDecode = null;
        Instant instantDecode2 = null;
        Instant instantDecode3 = null;
        long jLongValue = 0;
        OfferType offerTypeDecode = offer_type_invalid;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        OfferAvailability offerAvailabilityDecode = offer_availability_invalid;
        OfferSubType offerSubTypeDecode = offer_sub_type_invalid;
        while (true) {
            OfferTypeV2 offerTypeV2 = offerTypeV2Decode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferPresentationInfo(strDecode6, strDecode7, strDecode8, strDecode9, strDecode, zBooleanValue, logoCtxDecode, arrayList2, couponDecode, strDecode2, offerTypeV2, offerSubTypeDecode, offerAvailabilityDecode, logoCtxDecode2, strDecode3, strDecode4, arrayList3, discountInfoDecode, arrayList4, jLongValue, arrayList5, arrayList6, offerTypeDecode, instantDecode, instantDecode2, strDecode5, instantDecode3, arrayList7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList = arrayList7;
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 2:
                    arrayList = arrayList7;
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 3:
                    arrayList = arrayList7;
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 4:
                    arrayList = arrayList7;
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 5:
                    arrayList = arrayList7;
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 6:
                    arrayList = arrayList7;
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 7:
                    arrayList = arrayList7;
                    logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 8:
                default:
                    protoReader.readUnknownField(iNextTag);
                    offerSubType = offerSubTypeDecode;
                    offerAvailability = offerAvailabilityDecode;
                    arrayList = arrayList7;
                    offerTypeV2Decode = offerTypeV2;
                    offerSubTypeDecode = offerSubType;
                    offerAvailabilityDecode = offerAvailability;
                    break;
                case 9:
                    offerSubType = offerSubTypeDecode;
                    offerAvailability = offerAvailabilityDecode;
                    arrayList = arrayList7;
                    arrayList2.add(ProtoAdapter.STRING.decode(protoReader));
                    offerTypeV2Decode = offerTypeV2;
                    offerSubTypeDecode = offerSubType;
                    offerAvailabilityDecode = offerAvailability;
                    break;
                case 10:
                    arrayList = arrayList7;
                    couponDecode = Coupon.ADAPTER.decode(protoReader);
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 11:
                    arrayList = arrayList7;
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 12:
                    offerSubType = offerSubTypeDecode;
                    offerAvailability = offerAvailabilityDecode;
                    arrayList = arrayList7;
                    try {
                        offerTypeV2Decode = OfferTypeV2.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        offerTypeV2Decode = offerTypeV2;
                    }
                    offerSubTypeDecode = offerSubType;
                    offerAvailabilityDecode = offerAvailability;
                    break;
                case 13:
                    offerSubType = offerSubTypeDecode;
                    offerAvailability = offerAvailabilityDecode;
                    arrayList = arrayList7;
                    try {
                        offerSubTypeDecode = OfferSubType.ADAPTER.decode(protoReader);
                        offerAvailabilityDecode = offerAvailability;
                        offerTypeV2Decode = offerTypeV2;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        offerTypeV2Decode = offerTypeV2;
                        offerSubTypeDecode = offerSubType;
                        offerAvailabilityDecode = offerAvailability;
                    }
                    break;
                case 14:
                    offerSubType = offerSubTypeDecode;
                    offerAvailability = offerAvailabilityDecode;
                    arrayList = arrayList7;
                    try {
                        offerAvailabilityDecode = OfferAvailability.ADAPTER.decode(protoReader);
                        offerSubTypeDecode = offerSubType;
                        offerTypeV2Decode = offerTypeV2;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        offerTypeV2Decode = offerTypeV2;
                        offerSubTypeDecode = offerSubType;
                        offerAvailabilityDecode = offerAvailability;
                    }
                    break;
                case 15:
                    arrayList = arrayList7;
                    logoCtxDecode2 = LogoCtx.ADAPTER.decode(protoReader);
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 16:
                    arrayList = arrayList7;
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 17:
                    arrayList = arrayList7;
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 18:
                    offerSubType = offerSubTypeDecode;
                    offerAvailability = offerAvailabilityDecode;
                    arrayList = arrayList7;
                    arrayList3.add(LogoCtx.ADAPTER.decode(protoReader));
                    offerTypeV2Decode = offerTypeV2;
                    offerSubTypeDecode = offerSubType;
                    offerAvailabilityDecode = offerAvailability;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    arrayList = arrayList7;
                    discountInfoDecode = DiscountInfo.ADAPTER.decode(protoReader);
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 20:
                    offerSubType = offerSubTypeDecode;
                    offerAvailability = offerAvailabilityDecode;
                    arrayList = arrayList7;
                    arrayList4.add(ProtoAdapter.STRING.decode(protoReader));
                    offerTypeV2Decode = offerTypeV2;
                    offerSubTypeDecode = offerSubType;
                    offerAvailabilityDecode = offerAvailability;
                    break;
                case 21:
                    arrayList = arrayList7;
                    offerTypeV2Decode = offerTypeV2;
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    offerSubTypeDecode = offerSubTypeDecode;
                    break;
                case 22:
                    offerSubType = offerSubTypeDecode;
                    offerAvailability = offerAvailabilityDecode;
                    arrayList = arrayList7;
                    arrayList5.add(TimeSlot.ADAPTER.decode(protoReader));
                    offerTypeV2Decode = offerTypeV2;
                    offerSubTypeDecode = offerSubType;
                    offerAvailabilityDecode = offerAvailability;
                    break;
                case 23:
                    offerSubType = offerSubTypeDecode;
                    offerAvailability = offerAvailabilityDecode;
                    arrayList = arrayList7;
                    try {
                        OfferTag.ADAPTER.tryDecode(protoReader, arrayList6);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e5) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e5.value));
                    }
                    offerTypeV2Decode = offerTypeV2;
                    offerSubTypeDecode = offerSubType;
                    offerAvailabilityDecode = offerAvailability;
                    break;
                case 24:
                    try {
                        offerTypeDecode = OfferType.ADAPTER.decode(protoReader);
                        arrayList = arrayList7;
                        offerTypeV2Decode = offerTypeV2;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e6) {
                        offerSubType = offerSubTypeDecode;
                        offerAvailability = offerAvailabilityDecode;
                        arrayList = arrayList7;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e6.value));
                        offerTypeV2Decode = offerTypeV2;
                        offerSubTypeDecode = offerSubType;
                        offerAvailabilityDecode = offerAvailability;
                    }
                    break;
                case 25:
                    instantDecode = ProtoAdapter.INSTANT.decode(protoReader);
                    arrayList = arrayList7;
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 26:
                    instantDecode2 = ProtoAdapter.INSTANT.decode(protoReader);
                    arrayList = arrayList7;
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList7;
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 28:
                    instantDecode3 = ProtoAdapter.INSTANT.decode(protoReader);
                    arrayList = arrayList7;
                    offerTypeV2Decode = offerTypeV2;
                    break;
                case 29:
                    arrayList7.add(ProtoAdapter.STRING.decode(protoReader));
                    offerSubType = offerSubTypeDecode;
                    offerAvailability = offerAvailabilityDecode;
                    arrayList = arrayList7;
                    offerTypeV2Decode = offerTypeV2;
                    offerSubTypeDecode = offerSubType;
                    offerAvailabilityDecode = offerAvailability;
                    break;
            }
            arrayList7 = arrayList;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferPresentationInfo offerPresentationInfo = (OfferPresentationInfo) obj;
        if (!Intrinsics.e(offerPresentationInfo.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerPresentationInfo.getHeader_());
        }
        if (!Intrinsics.e(offerPresentationInfo.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerPresentationInfo.getType());
        }
        if (!Intrinsics.e(offerPresentationInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerPresentationInfo.getTitle());
        }
        if (!Intrinsics.e(offerPresentationInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerPresentationInfo.getSubtitle());
        }
        if (!Intrinsics.e(offerPresentationInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, offerPresentationInfo.getDescription());
        }
        if (offerPresentationInfo.getIs_offer_applicable_now()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(offerPresentationInfo.getIs_offer_applicable_now()));
        }
        if (offerPresentationInfo.getLogo_context() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 7, offerPresentationInfo.getLogo_context());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 9, offerPresentationInfo.getTnc());
        if (offerPresentationInfo.getCoupon() != null) {
            Coupon.ADAPTER.encodeWithTag(protoWriter, 10, offerPresentationInfo.getCoupon());
        }
        if (!Intrinsics.e(offerPresentationInfo.getAdjoining_subtext(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 11, offerPresentationInfo.getAdjoining_subtext());
        }
        if (!Intrinsics.e(offerPresentationInfo.getOffer_type(), OfferTypeV2.OFFER_TYPE_V2_INVALID.INSTANCE)) {
            OfferTypeV2.ADAPTER.encodeWithTag(protoWriter, 12, offerPresentationInfo.getOffer_type());
        }
        if (!Intrinsics.e(offerPresentationInfo.getOffer_sub_type(), OfferSubType.OFFER_SUB_TYPE_INVALID.INSTANCE)) {
            OfferSubType.ADAPTER.encodeWithTag(protoWriter, 13, offerPresentationInfo.getOffer_sub_type());
        }
        if (!Intrinsics.e(offerPresentationInfo.getAvailability(), OfferAvailability.OFFER_AVAILABILITY_INVALID.INSTANCE)) {
            OfferAvailability.ADAPTER.encodeWithTag(protoWriter, 14, offerPresentationInfo.getAvailability());
        }
        if (offerPresentationInfo.getOther_logo_context() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 15, offerPresentationInfo.getOther_logo_context());
        }
        if (!Intrinsics.e(offerPresentationInfo.getDeal_category(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 16, offerPresentationInfo.getDeal_category());
        }
        if (!Intrinsics.e(offerPresentationInfo.getAvailability_description(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 17, offerPresentationInfo.getAvailability_description());
        }
        LogoCtx.ADAPTER.asRepeated().encodeWithTag(protoWriter, 18, offerPresentationInfo.getOffers_logo_v2());
        if (offerPresentationInfo.getDiscount_info() != null) {
            DiscountInfo.ADAPTER.encodeWithTag(protoWriter, 19, offerPresentationInfo.getDiscount_info());
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 20, offerPresentationInfo.getOffer_ids());
        if (offerPresentationInfo.getAvailable_inventory() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 21, Long.valueOf(offerPresentationInfo.getAvailable_inventory()));
        }
        TimeSlot.ADAPTER.asRepeated().encodeWithTag(protoWriter, 22, offerPresentationInfo.getApplicable_time_slots());
        OfferTag.ADAPTER.asRepeated().encodeWithTag(protoWriter, 23, offerPresentationInfo.getTags());
        if (!Intrinsics.e(offerPresentationInfo.getOffer_type_v1(), OfferType.OFFER_TYPE_INVALID.INSTANCE)) {
            OfferType.ADAPTER.encodeWithTag(protoWriter, 24, offerPresentationInfo.getOffer_type_v1());
        }
        if (offerPresentationInfo.getValid_from_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 25, offerPresentationInfo.getValid_from_time());
        }
        if (offerPresentationInfo.getValid_till_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 26, offerPresentationInfo.getValid_till_time());
        }
        if (!Intrinsics.e(offerPresentationInfo.getCampaign_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 27, offerPresentationInfo.getCampaign_id());
        }
        if (offerPresentationInfo.getCreated_at_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 28, offerPresentationInfo.getCreated_at_time());
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 29, offerPresentationInfo.getEntities());
        protoWriter.writeBytes(offerPresentationInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferPresentationInfo offerPresentationInfo = (OfferPresentationInfo) obj;
        int iE = offerPresentationInfo.unknownFields().e();
        if (!Intrinsics.e(offerPresentationInfo.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerPresentationInfo.getHeader_());
        }
        if (!Intrinsics.e(offerPresentationInfo.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerPresentationInfo.getType());
        }
        if (!Intrinsics.e(offerPresentationInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offerPresentationInfo.getTitle());
        }
        if (!Intrinsics.e(offerPresentationInfo.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, offerPresentationInfo.getSubtitle());
        }
        if (!Intrinsics.e(offerPresentationInfo.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, offerPresentationInfo.getDescription());
        }
        if (offerPresentationInfo.getIs_offer_applicable_now()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(offerPresentationInfo.getIs_offer_applicable_now()));
        }
        if (offerPresentationInfo.getLogo_context() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(7, offerPresentationInfo.getLogo_context());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(9, offerPresentationInfo.getTnc()) + iE;
        if (offerPresentationInfo.getCoupon() != null) {
            iEncodedSizeWithTag += Coupon.ADAPTER.encodedSizeWithTag(10, offerPresentationInfo.getCoupon());
        }
        if (!Intrinsics.e(offerPresentationInfo.getAdjoining_subtext(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(11, offerPresentationInfo.getAdjoining_subtext());
        }
        if (!Intrinsics.e(offerPresentationInfo.getOffer_type(), OfferTypeV2.OFFER_TYPE_V2_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += OfferTypeV2.ADAPTER.encodedSizeWithTag(12, offerPresentationInfo.getOffer_type());
        }
        if (!Intrinsics.e(offerPresentationInfo.getOffer_sub_type(), OfferSubType.OFFER_SUB_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += OfferSubType.ADAPTER.encodedSizeWithTag(13, offerPresentationInfo.getOffer_sub_type());
        }
        if (!Intrinsics.e(offerPresentationInfo.getAvailability(), OfferAvailability.OFFER_AVAILABILITY_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += OfferAvailability.ADAPTER.encodedSizeWithTag(14, offerPresentationInfo.getAvailability());
        }
        if (offerPresentationInfo.getOther_logo_context() != null) {
            iEncodedSizeWithTag += LogoCtx.ADAPTER.encodedSizeWithTag(15, offerPresentationInfo.getOther_logo_context());
        }
        if (!Intrinsics.e(offerPresentationInfo.getDeal_category(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(16, offerPresentationInfo.getDeal_category());
        }
        if (!Intrinsics.e(offerPresentationInfo.getAvailability_description(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(17, offerPresentationInfo.getAvailability_description());
        }
        int iEncodedSizeWithTag2 = LogoCtx.ADAPTER.asRepeated().encodedSizeWithTag(18, offerPresentationInfo.getOffers_logo_v2()) + iEncodedSizeWithTag;
        if (offerPresentationInfo.getDiscount_info() != null) {
            iEncodedSizeWithTag2 += DiscountInfo.ADAPTER.encodedSizeWithTag(19, offerPresentationInfo.getDiscount_info());
        }
        int iEncodedSizeWithTag3 = protoAdapter.asRepeated().encodedSizeWithTag(20, offerPresentationInfo.getOffer_ids()) + iEncodedSizeWithTag2;
        if (offerPresentationInfo.getAvailable_inventory() != 0) {
            iEncodedSizeWithTag3 += ProtoAdapter.INT64.encodedSizeWithTag(21, Long.valueOf(offerPresentationInfo.getAvailable_inventory()));
        }
        int iEncodedSizeWithTag4 = OfferTag.ADAPTER.asRepeated().encodedSizeWithTag(23, offerPresentationInfo.getTags()) + TimeSlot.ADAPTER.asRepeated().encodedSizeWithTag(22, offerPresentationInfo.getApplicable_time_slots()) + iEncodedSizeWithTag3;
        if (!Intrinsics.e(offerPresentationInfo.getOffer_type_v1(), OfferType.OFFER_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag4 += OfferType.ADAPTER.encodedSizeWithTag(24, offerPresentationInfo.getOffer_type_v1());
        }
        if (offerPresentationInfo.getValid_from_time() != null) {
            iEncodedSizeWithTag4 += ProtoAdapter.INSTANT.encodedSizeWithTag(25, offerPresentationInfo.getValid_from_time());
        }
        if (offerPresentationInfo.getValid_till_time() != null) {
            iEncodedSizeWithTag4 += ProtoAdapter.INSTANT.encodedSizeWithTag(26, offerPresentationInfo.getValid_till_time());
        }
        if (!Intrinsics.e(offerPresentationInfo.getCampaign_id(), "")) {
            iEncodedSizeWithTag4 += protoAdapter.encodedSizeWithTag(27, offerPresentationInfo.getCampaign_id());
        }
        if (offerPresentationInfo.getCreated_at_time() != null) {
            iEncodedSizeWithTag4 += ProtoAdapter.INSTANT.encodedSizeWithTag(28, offerPresentationInfo.getCreated_at_time());
        }
        return protoAdapter.asRepeated().encodedSizeWithTag(29, offerPresentationInfo.getEntities()) + iEncodedSizeWithTag4;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferPresentationInfo offerPresentationInfo = (OfferPresentationInfo) obj;
        LogoCtx logo_context = offerPresentationInfo.getLogo_context();
        LogoCtx logoCtxRedact = logo_context != null ? LogoCtx.ADAPTER.redact(logo_context) : null;
        Coupon coupon = offerPresentationInfo.getCoupon();
        Coupon couponRedact = coupon != null ? Coupon.ADAPTER.redact(coupon) : null;
        LogoCtx other_logo_context = offerPresentationInfo.getOther_logo_context();
        LogoCtx logoCtxRedact2 = other_logo_context != null ? LogoCtx.ADAPTER.redact(other_logo_context) : null;
        List listM256redactElements = Internal.m256redactElements(offerPresentationInfo.getOffers_logo_v2(), LogoCtx.ADAPTER);
        DiscountInfo discount_info = offerPresentationInfo.getDiscount_info();
        DiscountInfo discountInfoRedact = discount_info != null ? DiscountInfo.ADAPTER.redact(discount_info) : null;
        List listM256redactElements2 = Internal.m256redactElements(offerPresentationInfo.getApplicable_time_slots(), TimeSlot.ADAPTER);
        Instant valid_from_time = offerPresentationInfo.getValid_from_time();
        Instant instantRedact = valid_from_time != null ? ProtoAdapter.INSTANT.redact(valid_from_time) : null;
        Instant valid_till_time = offerPresentationInfo.getValid_till_time();
        Instant instantRedact2 = valid_till_time != null ? ProtoAdapter.INSTANT.redact(valid_till_time) : null;
        Instant created_at_time = offerPresentationInfo.getCreated_at_time();
        return OfferPresentationInfo.a(offerPresentationInfo, logoCtxRedact, couponRedact, logoCtxRedact2, listM256redactElements, discountInfoRedact, listM256redactElements2, instantRedact, instantRedact2, created_at_time != null ? ProtoAdapter.INSTANT.redact(created_at_time) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferPresentationInfo offerPresentationInfo = (OfferPresentationInfo) obj;
        reverseProtoWriter.writeBytes(offerPresentationInfo.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 29, offerPresentationInfo.getEntities());
        if (offerPresentationInfo.getCreated_at_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 28, offerPresentationInfo.getCreated_at_time());
        }
        if (!Intrinsics.e(offerPresentationInfo.getCampaign_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 27, offerPresentationInfo.getCampaign_id());
        }
        if (offerPresentationInfo.getValid_till_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 26, offerPresentationInfo.getValid_till_time());
        }
        if (offerPresentationInfo.getValid_from_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 25, offerPresentationInfo.getValid_from_time());
        }
        if (!Intrinsics.e(offerPresentationInfo.getOffer_type_v1(), OfferType.OFFER_TYPE_INVALID.INSTANCE)) {
            OfferType.ADAPTER.encodeWithTag(reverseProtoWriter, 24, offerPresentationInfo.getOffer_type_v1());
        }
        OfferTag.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 23, offerPresentationInfo.getTags());
        TimeSlot.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 22, offerPresentationInfo.getApplicable_time_slots());
        if (offerPresentationInfo.getAvailable_inventory() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 21, Long.valueOf(offerPresentationInfo.getAvailable_inventory()));
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 20, offerPresentationInfo.getOffer_ids());
        if (offerPresentationInfo.getDiscount_info() != null) {
            DiscountInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 19, offerPresentationInfo.getDiscount_info());
        }
        ProtoAdapter<LogoCtx> protoAdapter2 = LogoCtx.ADAPTER;
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 18, offerPresentationInfo.getOffers_logo_v2());
        if (!Intrinsics.e(offerPresentationInfo.getAvailability_description(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 17, offerPresentationInfo.getAvailability_description());
        }
        if (!Intrinsics.e(offerPresentationInfo.getDeal_category(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 16, offerPresentationInfo.getDeal_category());
        }
        if (offerPresentationInfo.getOther_logo_context() != null) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 15, offerPresentationInfo.getOther_logo_context());
        }
        if (!Intrinsics.e(offerPresentationInfo.getAvailability(), OfferAvailability.OFFER_AVAILABILITY_INVALID.INSTANCE)) {
            OfferAvailability.ADAPTER.encodeWithTag(reverseProtoWriter, 14, offerPresentationInfo.getAvailability());
        }
        if (!Intrinsics.e(offerPresentationInfo.getOffer_sub_type(), OfferSubType.OFFER_SUB_TYPE_INVALID.INSTANCE)) {
            OfferSubType.ADAPTER.encodeWithTag(reverseProtoWriter, 13, offerPresentationInfo.getOffer_sub_type());
        }
        if (!Intrinsics.e(offerPresentationInfo.getOffer_type(), OfferTypeV2.OFFER_TYPE_V2_INVALID.INSTANCE)) {
            OfferTypeV2.ADAPTER.encodeWithTag(reverseProtoWriter, 12, offerPresentationInfo.getOffer_type());
        }
        if (!Intrinsics.e(offerPresentationInfo.getAdjoining_subtext(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 11, offerPresentationInfo.getAdjoining_subtext());
        }
        if (offerPresentationInfo.getCoupon() != null) {
            Coupon.ADAPTER.encodeWithTag(reverseProtoWriter, 10, offerPresentationInfo.getCoupon());
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 9, offerPresentationInfo.getTnc());
        if (offerPresentationInfo.getLogo_context() != null) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 7, offerPresentationInfo.getLogo_context());
        }
        if (offerPresentationInfo.getIs_offer_applicable_now()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(offerPresentationInfo.getIs_offer_applicable_now()));
        }
        if (!Intrinsics.e(offerPresentationInfo.getDescription(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, offerPresentationInfo.getDescription());
        }
        if (!Intrinsics.e(offerPresentationInfo.getSubtitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, offerPresentationInfo.getSubtitle());
        }
        if (!Intrinsics.e(offerPresentationInfo.getTitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, offerPresentationInfo.getTitle());
        }
        if (!Intrinsics.e(offerPresentationInfo.getType(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, offerPresentationInfo.getType());
        }
        if (Intrinsics.e(offerPresentationInfo.getHeader_(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, offerPresentationInfo.getHeader_());
    }
}
