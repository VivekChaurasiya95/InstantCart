package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        LogoCtx logoCtxDecode = null;
        OfferPresentationV2 offerPresentationV2Decode = null;
        OfferPresentationV2 offerPresentationV2Decode2 = null;
        OfferPresentationV2 offerPresentationV2Decode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferInfoV3(logoCtxDecode, offerPresentationV2Decode, offerPresentationV2Decode2, offerPresentationV2Decode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                offerPresentationV2Decode = OfferPresentationV2.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                offerPresentationV2Decode2 = OfferPresentationV2.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                offerPresentationV2Decode3 = OfferPresentationV2.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferInfoV3 offerInfoV3 = (OfferInfoV3) obj;
        if (offerInfoV3.getOffer_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 1, offerInfoV3.getOffer_logo());
        }
        if (offerInfoV3.getVendor_offer() != null) {
            OfferPresentationV2.ADAPTER.encodeWithTag(protoWriter, 2, offerInfoV3.getVendor_offer());
        }
        if (offerInfoV3.getPayment_offer() != null) {
            OfferPresentationV2.ADAPTER.encodeWithTag(protoWriter, 3, offerInfoV3.getPayment_offer());
        }
        if (offerInfoV3.getCoupon_offer() != null) {
            OfferPresentationV2.ADAPTER.encodeWithTag(protoWriter, 4, offerInfoV3.getCoupon_offer());
        }
        protoWriter.writeBytes(offerInfoV3.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferInfoV3 offerInfoV3 = (OfferInfoV3) obj;
        int iE = offerInfoV3.unknownFields().e();
        if (offerInfoV3.getOffer_logo() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(1, offerInfoV3.getOffer_logo());
        }
        if (offerInfoV3.getVendor_offer() != null) {
            iE += OfferPresentationV2.ADAPTER.encodedSizeWithTag(2, offerInfoV3.getVendor_offer());
        }
        if (offerInfoV3.getPayment_offer() != null) {
            iE += OfferPresentationV2.ADAPTER.encodedSizeWithTag(3, offerInfoV3.getPayment_offer());
        }
        return offerInfoV3.getCoupon_offer() != null ? OfferPresentationV2.ADAPTER.encodedSizeWithTag(4, offerInfoV3.getCoupon_offer()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferInfoV3 offerInfoV3 = (OfferInfoV3) obj;
        LogoCtx offer_logo = offerInfoV3.getOffer_logo();
        LogoCtx logoCtxRedact = offer_logo != null ? LogoCtx.ADAPTER.redact(offer_logo) : null;
        OfferPresentationV2 vendor_offer = offerInfoV3.getVendor_offer();
        OfferPresentationV2 offerPresentationV2Redact = vendor_offer != null ? OfferPresentationV2.ADAPTER.redact(vendor_offer) : null;
        OfferPresentationV2 payment_offer = offerInfoV3.getPayment_offer();
        OfferPresentationV2 offerPresentationV2Redact2 = payment_offer != null ? OfferPresentationV2.ADAPTER.redact(payment_offer) : null;
        OfferPresentationV2 coupon_offer = offerInfoV3.getCoupon_offer();
        return new OfferInfoV3(logoCtxRedact, offerPresentationV2Redact, offerPresentationV2Redact2, coupon_offer != null ? OfferPresentationV2.ADAPTER.redact(coupon_offer) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferInfoV3 offerInfoV3 = (OfferInfoV3) obj;
        reverseProtoWriter.writeBytes(offerInfoV3.unknownFields());
        if (offerInfoV3.getCoupon_offer() != null) {
            OfferPresentationV2.ADAPTER.encodeWithTag(reverseProtoWriter, 4, offerInfoV3.getCoupon_offer());
        }
        if (offerInfoV3.getPayment_offer() != null) {
            OfferPresentationV2.ADAPTER.encodeWithTag(reverseProtoWriter, 3, offerInfoV3.getPayment_offer());
        }
        if (offerInfoV3.getVendor_offer() != null) {
            OfferPresentationV2.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offerInfoV3.getVendor_offer());
        }
        if (offerInfoV3.getOffer_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offerInfoV3.getOffer_logo());
        }
    }
}
