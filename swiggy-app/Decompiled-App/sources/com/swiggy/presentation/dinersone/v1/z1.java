package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        LogoCtx logoCtxDecode = null;
        OfferPresentation offerPresentationDecode = null;
        OfferPresentation offerPresentationDecode2 = null;
        OfferPresentation offerPresentationDecode3 = null;
        OffersWrapper offersWrapperDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferInfoV2(logoCtxDecode, offerPresentationDecode, offerPresentationDecode2, offerPresentationDecode3, offersWrapperDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                offerPresentationDecode = OfferPresentation.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                offerPresentationDecode2 = OfferPresentation.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                offerPresentationDecode3 = OfferPresentation.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                offersWrapperDecode = OffersWrapper.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferInfoV2 offerInfoV2 = (OfferInfoV2) obj;
        if (offerInfoV2.getOne_exclusive() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 1, offerInfoV2.getOne_exclusive());
        }
        if (offerInfoV2.getVendor_offer() != null) {
            OfferPresentation.ADAPTER.encodeWithTag(protoWriter, 2, offerInfoV2.getVendor_offer());
        }
        if (offerInfoV2.getExtra_offer() != null) {
            OfferPresentation.ADAPTER.encodeWithTag(protoWriter, 3, offerInfoV2.getExtra_offer());
        }
        if (offerInfoV2.getCustomer_offer() != null) {
            OfferPresentation.ADAPTER.encodeWithTag(protoWriter, 4, offerInfoV2.getCustomer_offer());
        }
        if (offerInfoV2.getOther_offers() != null) {
            OffersWrapper.ADAPTER.encodeWithTag(protoWriter, 5, offerInfoV2.getOther_offers());
        }
        protoWriter.writeBytes(offerInfoV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferInfoV2 offerInfoV2 = (OfferInfoV2) obj;
        int iE = offerInfoV2.unknownFields().e();
        if (offerInfoV2.getOne_exclusive() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(1, offerInfoV2.getOne_exclusive());
        }
        if (offerInfoV2.getVendor_offer() != null) {
            iE += OfferPresentation.ADAPTER.encodedSizeWithTag(2, offerInfoV2.getVendor_offer());
        }
        if (offerInfoV2.getExtra_offer() != null) {
            iE += OfferPresentation.ADAPTER.encodedSizeWithTag(3, offerInfoV2.getExtra_offer());
        }
        if (offerInfoV2.getCustomer_offer() != null) {
            iE += OfferPresentation.ADAPTER.encodedSizeWithTag(4, offerInfoV2.getCustomer_offer());
        }
        return offerInfoV2.getOther_offers() != null ? OffersWrapper.ADAPTER.encodedSizeWithTag(5, offerInfoV2.getOther_offers()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferInfoV2 offerInfoV2 = (OfferInfoV2) obj;
        LogoCtx one_exclusive = offerInfoV2.getOne_exclusive();
        LogoCtx logoCtxRedact = one_exclusive != null ? LogoCtx.ADAPTER.redact(one_exclusive) : null;
        OfferPresentation vendor_offer = offerInfoV2.getVendor_offer();
        OfferPresentation offerPresentationRedact = vendor_offer != null ? OfferPresentation.ADAPTER.redact(vendor_offer) : null;
        OfferPresentation extra_offer = offerInfoV2.getExtra_offer();
        OfferPresentation offerPresentationRedact2 = extra_offer != null ? OfferPresentation.ADAPTER.redact(extra_offer) : null;
        OfferPresentation customer_offer = offerInfoV2.getCustomer_offer();
        OfferPresentation offerPresentationRedact3 = customer_offer != null ? OfferPresentation.ADAPTER.redact(customer_offer) : null;
        OffersWrapper other_offers = offerInfoV2.getOther_offers();
        return new OfferInfoV2(logoCtxRedact, offerPresentationRedact, offerPresentationRedact2, offerPresentationRedact3, other_offers != null ? OffersWrapper.ADAPTER.redact(other_offers) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferInfoV2 offerInfoV2 = (OfferInfoV2) obj;
        reverseProtoWriter.writeBytes(offerInfoV2.unknownFields());
        if (offerInfoV2.getOther_offers() != null) {
            OffersWrapper.ADAPTER.encodeWithTag(reverseProtoWriter, 5, offerInfoV2.getOther_offers());
        }
        if (offerInfoV2.getCustomer_offer() != null) {
            OfferPresentation.ADAPTER.encodeWithTag(reverseProtoWriter, 4, offerInfoV2.getCustomer_offer());
        }
        if (offerInfoV2.getExtra_offer() != null) {
            OfferPresentation.ADAPTER.encodeWithTag(reverseProtoWriter, 3, offerInfoV2.getExtra_offer());
        }
        if (offerInfoV2.getVendor_offer() != null) {
            OfferPresentation.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offerInfoV2.getVendor_offer());
        }
        if (offerInfoV2.getOne_exclusive() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offerInfoV2.getOne_exclusive());
        }
    }
}
