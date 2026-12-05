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
public final class m extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        BenefitType benefitTypeDecode = BenefitType.BENEFIT_TYPE_INVALID.INSTANCE;
        DiscountType discountTypeDecode = DiscountType.DISCOUNT_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        while (true) {
            DiscountType discountType = discountTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new OfferInfoV2(strDecode, benefitTypeDecode, discountType, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag == 2) {
                    try {
                        benefitTypeDecode = BenefitType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag == 3) {
                    try {
                        discountTypeDecode = DiscountType.ADAPTER.decode(protoReader);
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                } else if (iNextTag != 4) {
                    protoReader.readUnknownField(iNextTag);
                } else {
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferInfoV2 offerInfoV2 = (OfferInfoV2) obj;
        if (!Intrinsics.e(offerInfoV2.getOffer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerInfoV2.getOffer_id());
        }
        if (!Intrinsics.e(offerInfoV2.getBenefit_type(), BenefitType.BENEFIT_TYPE_INVALID.INSTANCE)) {
            BenefitType.ADAPTER.encodeWithTag(protoWriter, 2, offerInfoV2.getBenefit_type());
        }
        if (!Intrinsics.e(offerInfoV2.getDiscount_type(), DiscountType.DISCOUNT_TYPE_INVALID.INSTANCE)) {
            DiscountType.ADAPTER.encodeWithTag(protoWriter, 3, offerInfoV2.getDiscount_type());
        }
        if (!Intrinsics.e(offerInfoV2.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerInfoV2.getCoupon_code());
        }
        protoWriter.writeBytes(offerInfoV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferInfoV2 offerInfoV2 = (OfferInfoV2) obj;
        int iE = offerInfoV2.unknownFields().e();
        if (!Intrinsics.e(offerInfoV2.getOffer_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerInfoV2.getOffer_id());
        }
        if (!Intrinsics.e(offerInfoV2.getBenefit_type(), BenefitType.BENEFIT_TYPE_INVALID.INSTANCE)) {
            iE += BenefitType.ADAPTER.encodedSizeWithTag(2, offerInfoV2.getBenefit_type());
        }
        if (!Intrinsics.e(offerInfoV2.getDiscount_type(), DiscountType.DISCOUNT_TYPE_INVALID.INSTANCE)) {
            iE += DiscountType.ADAPTER.encodedSizeWithTag(3, offerInfoV2.getDiscount_type());
        }
        return !Intrinsics.e(offerInfoV2.getCoupon_code(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, offerInfoV2.getCoupon_code()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OfferInfoV2.a((OfferInfoV2) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferInfoV2 offerInfoV2 = (OfferInfoV2) obj;
        reverseProtoWriter.writeBytes(offerInfoV2.unknownFields());
        if (!Intrinsics.e(offerInfoV2.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, offerInfoV2.getCoupon_code());
        }
        if (!Intrinsics.e(offerInfoV2.getDiscount_type(), DiscountType.DISCOUNT_TYPE_INVALID.INSTANCE)) {
            DiscountType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, offerInfoV2.getDiscount_type());
        }
        if (!Intrinsics.e(offerInfoV2.getBenefit_type(), BenefitType.BENEFIT_TYPE_INVALID.INSTANCE)) {
            BenefitType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offerInfoV2.getBenefit_type());
        }
        if (Intrinsics.e(offerInfoV2.getOffer_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerInfoV2.getOffer_id());
    }
}
