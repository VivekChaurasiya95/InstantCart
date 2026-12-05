package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LogoCtx logoCtxDecode = null;
        Cta ctaDecode = null;
        OfferPresentationInfo offerPresentationInfoDecode = null;
        LogoCtx logoCtxDecode2 = null;
        boolean zBooleanValue = false;
        LogoCtx logoCtxDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LoyaltyDiscoverPresentationInfo(strDecode, logoCtxDecode, zBooleanValue, logoCtxDecode3, ctaDecode, offerPresentationInfoDecode, logoCtxDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 4:
                    logoCtxDecode3 = LogoCtx.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    offerPresentationInfoDecode = OfferPresentationInfo.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    logoCtxDecode2 = LogoCtx.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = (LoyaltyDiscoverPresentationInfo) obj;
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getExclusive_offer_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, loyaltyDiscoverPresentationInfo.getExclusive_offer_message());
        }
        if (loyaltyDiscoverPresentationInfo.getLogo_context() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 2, loyaltyDiscoverPresentationInfo.getLogo_context());
        }
        if (loyaltyDiscoverPresentationInfo.getIs_one_exclusive()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(loyaltyDiscoverPresentationInfo.getIs_one_exclusive()));
        }
        if (loyaltyDiscoverPresentationInfo.getOne_exclusive() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 4, loyaltyDiscoverPresentationInfo.getOne_exclusive());
        }
        if (loyaltyDiscoverPresentationInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, loyaltyDiscoverPresentationInfo.getCta());
        }
        if (loyaltyDiscoverPresentationInfo.getOffer_detail() != null) {
            OfferPresentationInfo.ADAPTER.encodeWithTag(protoWriter, 6, loyaltyDiscoverPresentationInfo.getOffer_detail());
        }
        if (loyaltyDiscoverPresentationInfo.getOne_benefit() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 7, loyaltyDiscoverPresentationInfo.getOne_benefit());
        }
        protoWriter.writeBytes(loyaltyDiscoverPresentationInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = (LoyaltyDiscoverPresentationInfo) obj;
        int iE = loyaltyDiscoverPresentationInfo.unknownFields().e();
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getExclusive_offer_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, loyaltyDiscoverPresentationInfo.getExclusive_offer_message());
        }
        if (loyaltyDiscoverPresentationInfo.getLogo_context() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(2, loyaltyDiscoverPresentationInfo.getLogo_context());
        }
        if (loyaltyDiscoverPresentationInfo.getIs_one_exclusive()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(loyaltyDiscoverPresentationInfo.getIs_one_exclusive()));
        }
        if (loyaltyDiscoverPresentationInfo.getOne_exclusive() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(4, loyaltyDiscoverPresentationInfo.getOne_exclusive());
        }
        if (loyaltyDiscoverPresentationInfo.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, loyaltyDiscoverPresentationInfo.getCta());
        }
        if (loyaltyDiscoverPresentationInfo.getOffer_detail() != null) {
            iE += OfferPresentationInfo.ADAPTER.encodedSizeWithTag(6, loyaltyDiscoverPresentationInfo.getOffer_detail());
        }
        return loyaltyDiscoverPresentationInfo.getOne_benefit() != null ? LogoCtx.ADAPTER.encodedSizeWithTag(7, loyaltyDiscoverPresentationInfo.getOne_benefit()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = (LoyaltyDiscoverPresentationInfo) obj;
        LogoCtx logo_context = loyaltyDiscoverPresentationInfo.getLogo_context();
        LogoCtx logoCtxRedact = logo_context != null ? LogoCtx.ADAPTER.redact(logo_context) : null;
        LogoCtx one_exclusive = loyaltyDiscoverPresentationInfo.getOne_exclusive();
        LogoCtx logoCtxRedact2 = one_exclusive != null ? LogoCtx.ADAPTER.redact(one_exclusive) : null;
        Cta cta = loyaltyDiscoverPresentationInfo.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        OfferPresentationInfo offer_detail = loyaltyDiscoverPresentationInfo.getOffer_detail();
        OfferPresentationInfo offerPresentationInfoRedact = offer_detail != null ? OfferPresentationInfo.ADAPTER.redact(offer_detail) : null;
        LogoCtx one_benefit = loyaltyDiscoverPresentationInfo.getOne_benefit();
        return LoyaltyDiscoverPresentationInfo.a(loyaltyDiscoverPresentationInfo, logoCtxRedact, logoCtxRedact2, ctaRedact, offerPresentationInfoRedact, one_benefit != null ? LogoCtx.ADAPTER.redact(one_benefit) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = (LoyaltyDiscoverPresentationInfo) obj;
        reverseProtoWriter.writeBytes(loyaltyDiscoverPresentationInfo.unknownFields());
        if (loyaltyDiscoverPresentationInfo.getOne_benefit() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 7, loyaltyDiscoverPresentationInfo.getOne_benefit());
        }
        if (loyaltyDiscoverPresentationInfo.getOffer_detail() != null) {
            OfferPresentationInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, loyaltyDiscoverPresentationInfo.getOffer_detail());
        }
        if (loyaltyDiscoverPresentationInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, loyaltyDiscoverPresentationInfo.getCta());
        }
        if (loyaltyDiscoverPresentationInfo.getOne_exclusive() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 4, loyaltyDiscoverPresentationInfo.getOne_exclusive());
        }
        if (loyaltyDiscoverPresentationInfo.getIs_one_exclusive()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(loyaltyDiscoverPresentationInfo.getIs_one_exclusive()));
        }
        if (loyaltyDiscoverPresentationInfo.getLogo_context() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 2, loyaltyDiscoverPresentationInfo.getLogo_context());
        }
        if (Intrinsics.e(loyaltyDiscoverPresentationInfo.getExclusive_offer_message(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, loyaltyDiscoverPresentationInfo.getExclusive_offer_message());
    }
}
