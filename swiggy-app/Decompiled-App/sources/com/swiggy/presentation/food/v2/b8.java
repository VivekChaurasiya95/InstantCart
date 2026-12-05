package com.swiggy.presentation.food.v2;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.rng.growth.offersfoodbusiness.v1.OfferInfoV2;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        OfferInfoV2 offerInfoV2Decode = null;
        double dDoubleValue = 0.0d;
        NudgeDiscountValue nudgeDiscountValueDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferNudgeDetail(offerInfoV2Decode, nudgeDiscountValueDecode, dDoubleValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                offerInfoV2Decode = OfferInfoV2.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                nudgeDiscountValueDecode = NudgeDiscountValue.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferNudgeDetail offerNudgeDetail = (OfferNudgeDetail) obj;
        if (offerNudgeDetail.getOffers_info() != null) {
            OfferInfoV2.ADAPTER.encodeWithTag(protoWriter, 1, offerNudgeDetail.getOffers_info());
        }
        if (offerNudgeDetail.getDiscount_value() != null) {
            NudgeDiscountValue.ADAPTER.encodeWithTag(protoWriter, 2, offerNudgeDetail.getDiscount_value());
        }
        if (!Double.valueOf(offerNudgeDetail.getDeficit_mov_amount()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 3, Double.valueOf(offerNudgeDetail.getDeficit_mov_amount()));
        }
        protoWriter.writeBytes(offerNudgeDetail.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferNudgeDetail offerNudgeDetail = (OfferNudgeDetail) obj;
        int iE = offerNudgeDetail.unknownFields().e();
        if (offerNudgeDetail.getOffers_info() != null) {
            iE += OfferInfoV2.ADAPTER.encodedSizeWithTag(1, offerNudgeDetail.getOffers_info());
        }
        if (offerNudgeDetail.getDiscount_value() != null) {
            iE += NudgeDiscountValue.ADAPTER.encodedSizeWithTag(2, offerNudgeDetail.getDiscount_value());
        }
        return !Double.valueOf(offerNudgeDetail.getDeficit_mov_amount()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) ? ProtoAdapter.DOUBLE.encodedSizeWithTag(3, Double.valueOf(offerNudgeDetail.getDeficit_mov_amount())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferNudgeDetail offerNudgeDetail = (OfferNudgeDetail) obj;
        OfferInfoV2 offers_info = offerNudgeDetail.getOffers_info();
        OfferInfoV2 offerInfoV2Redact = offers_info != null ? OfferInfoV2.ADAPTER.redact(offers_info) : null;
        NudgeDiscountValue discount_value = offerNudgeDetail.getDiscount_value();
        return OfferNudgeDetail.a(offerNudgeDetail, offerInfoV2Redact, discount_value != null ? NudgeDiscountValue.ADAPTER.redact(discount_value) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferNudgeDetail offerNudgeDetail = (OfferNudgeDetail) obj;
        reverseProtoWriter.writeBytes(offerNudgeDetail.unknownFields());
        if (!Double.valueOf(offerNudgeDetail.getDeficit_mov_amount()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 3, Double.valueOf(offerNudgeDetail.getDeficit_mov_amount()));
        }
        if (offerNudgeDetail.getDiscount_value() != null) {
            NudgeDiscountValue.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offerNudgeDetail.getDiscount_value());
        }
        if (offerNudgeDetail.getOffers_info() != null) {
            OfferInfoV2.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offerNudgeDetail.getOffers_info());
        }
    }
}
