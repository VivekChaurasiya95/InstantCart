package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StackedWidgetLogoCtx stackedWidgetLogoCtxDecode = null;
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2Decode = null;
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2Decode2 = null;
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2Decode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetOfferInfoV3(stackedWidgetLogoCtxDecode, stackedWidgetOfferPresentationV2Decode, stackedWidgetOfferPresentationV2Decode2, stackedWidgetOfferPresentationV2Decode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stackedWidgetLogoCtxDecode = StackedWidgetLogoCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                stackedWidgetOfferPresentationV2Decode = StackedWidgetOfferPresentationV2.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                stackedWidgetOfferPresentationV2Decode2 = StackedWidgetOfferPresentationV2.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                stackedWidgetOfferPresentationV2Decode3 = StackedWidgetOfferPresentationV2.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidgetOfferInfoV3 stackedWidgetOfferInfoV3 = (StackedWidgetOfferInfoV3) obj;
        if (stackedWidgetOfferInfoV3.getOffer_logo() != null) {
            StackedWidgetLogoCtx.ADAPTER.encodeWithTag(protoWriter, 1, stackedWidgetOfferInfoV3.getOffer_logo());
        }
        if (stackedWidgetOfferInfoV3.getVendor_offer() != null) {
            StackedWidgetOfferPresentationV2.ADAPTER.encodeWithTag(protoWriter, 2, stackedWidgetOfferInfoV3.getVendor_offer());
        }
        if (stackedWidgetOfferInfoV3.getPayment_offer() != null) {
            StackedWidgetOfferPresentationV2.ADAPTER.encodeWithTag(protoWriter, 3, stackedWidgetOfferInfoV3.getPayment_offer());
        }
        if (stackedWidgetOfferInfoV3.getCoupon_offer() != null) {
            StackedWidgetOfferPresentationV2.ADAPTER.encodeWithTag(protoWriter, 4, stackedWidgetOfferInfoV3.getCoupon_offer());
        }
        protoWriter.writeBytes(stackedWidgetOfferInfoV3.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetOfferInfoV3 stackedWidgetOfferInfoV3 = (StackedWidgetOfferInfoV3) obj;
        int iE = stackedWidgetOfferInfoV3.unknownFields().e();
        if (stackedWidgetOfferInfoV3.getOffer_logo() != null) {
            iE += StackedWidgetLogoCtx.ADAPTER.encodedSizeWithTag(1, stackedWidgetOfferInfoV3.getOffer_logo());
        }
        if (stackedWidgetOfferInfoV3.getVendor_offer() != null) {
            iE += StackedWidgetOfferPresentationV2.ADAPTER.encodedSizeWithTag(2, stackedWidgetOfferInfoV3.getVendor_offer());
        }
        if (stackedWidgetOfferInfoV3.getPayment_offer() != null) {
            iE += StackedWidgetOfferPresentationV2.ADAPTER.encodedSizeWithTag(3, stackedWidgetOfferInfoV3.getPayment_offer());
        }
        return stackedWidgetOfferInfoV3.getCoupon_offer() != null ? StackedWidgetOfferPresentationV2.ADAPTER.encodedSizeWithTag(4, stackedWidgetOfferInfoV3.getCoupon_offer()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidgetOfferInfoV3 stackedWidgetOfferInfoV3 = (StackedWidgetOfferInfoV3) obj;
        StackedWidgetLogoCtx offer_logo = stackedWidgetOfferInfoV3.getOffer_logo();
        StackedWidgetLogoCtx stackedWidgetLogoCtxRedact = offer_logo != null ? StackedWidgetLogoCtx.ADAPTER.redact(offer_logo) : null;
        StackedWidgetOfferPresentationV2 vendor_offer = stackedWidgetOfferInfoV3.getVendor_offer();
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2Redact = vendor_offer != null ? StackedWidgetOfferPresentationV2.ADAPTER.redact(vendor_offer) : null;
        StackedWidgetOfferPresentationV2 payment_offer = stackedWidgetOfferInfoV3.getPayment_offer();
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2Redact2 = payment_offer != null ? StackedWidgetOfferPresentationV2.ADAPTER.redact(payment_offer) : null;
        StackedWidgetOfferPresentationV2 coupon_offer = stackedWidgetOfferInfoV3.getCoupon_offer();
        return new StackedWidgetOfferInfoV3(stackedWidgetLogoCtxRedact, stackedWidgetOfferPresentationV2Redact, stackedWidgetOfferPresentationV2Redact2, coupon_offer != null ? StackedWidgetOfferPresentationV2.ADAPTER.redact(coupon_offer) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetOfferInfoV3 stackedWidgetOfferInfoV3 = (StackedWidgetOfferInfoV3) obj;
        reverseProtoWriter.writeBytes(stackedWidgetOfferInfoV3.unknownFields());
        if (stackedWidgetOfferInfoV3.getCoupon_offer() != null) {
            StackedWidgetOfferPresentationV2.ADAPTER.encodeWithTag(reverseProtoWriter, 4, stackedWidgetOfferInfoV3.getCoupon_offer());
        }
        if (stackedWidgetOfferInfoV3.getPayment_offer() != null) {
            StackedWidgetOfferPresentationV2.ADAPTER.encodeWithTag(reverseProtoWriter, 3, stackedWidgetOfferInfoV3.getPayment_offer());
        }
        if (stackedWidgetOfferInfoV3.getVendor_offer() != null) {
            StackedWidgetOfferPresentationV2.ADAPTER.encodeWithTag(reverseProtoWriter, 2, stackedWidgetOfferInfoV3.getVendor_offer());
        }
        if (stackedWidgetOfferInfoV3.getOffer_logo() != null) {
            StackedWidgetLogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, stackedWidgetOfferInfoV3.getOffer_logo());
        }
    }
}
