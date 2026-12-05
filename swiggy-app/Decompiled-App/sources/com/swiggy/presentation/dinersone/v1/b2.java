package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Availability.AVAILABILITY_INVALID availability_invalid = Availability.AVAILABILITY_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        LogoCtx logoCtxDecode = null;
        LogoCtx logoCtxDecode2 = null;
        Availability availabilityDecode = availability_invalid;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferPresentation(strDecode6, logoCtxDecode, strDecode, strDecode2, availabilityDecode, logoCtxDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
                    continue;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 5:
                    try {
                        availabilityDecode = Availability.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        strDecode6 = strDecode6;
                        availabilityDecode = availabilityDecode;
                    }
                    break;
                case 6:
                    logoCtxDecode2 = LogoCtx.ADAPTER.decode(protoReader);
                    continue;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 9:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode6 = strDecode6;
            availabilityDecode = availabilityDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferPresentation offerPresentation = (OfferPresentation) obj;
        if (!Intrinsics.e(offerPresentation.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerPresentation.getHeader_());
        }
        if (offerPresentation.getOffer_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 2, offerPresentation.getOffer_logo());
        }
        if (!Intrinsics.e(offerPresentation.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerPresentation.getType());
        }
        if (!Intrinsics.e(offerPresentation.getSub_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerPresentation.getSub_type());
        }
        if (!Intrinsics.e(offerPresentation.getAvailability(), Availability.AVAILABILITY_INVALID.INSTANCE)) {
            Availability.ADAPTER.encodeWithTag(protoWriter, 5, offerPresentation.getAvailability());
        }
        if (offerPresentation.getOther_offer_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 6, offerPresentation.getOther_offer_logo());
        }
        if (!Intrinsics.e(offerPresentation.getDeal_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, offerPresentation.getDeal_category());
        }
        if (!Intrinsics.e(offerPresentation.getAdditional_offer(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, offerPresentation.getAdditional_offer());
        }
        if (!Intrinsics.e(offerPresentation.getAvailability_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, offerPresentation.getAvailability_description());
        }
        protoWriter.writeBytes(offerPresentation.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferPresentation offerPresentation = (OfferPresentation) obj;
        int iE = offerPresentation.unknownFields().e();
        if (!Intrinsics.e(offerPresentation.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerPresentation.getHeader_());
        }
        if (offerPresentation.getOffer_logo() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(2, offerPresentation.getOffer_logo());
        }
        if (!Intrinsics.e(offerPresentation.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offerPresentation.getType());
        }
        if (!Intrinsics.e(offerPresentation.getSub_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, offerPresentation.getSub_type());
        }
        if (!Intrinsics.e(offerPresentation.getAvailability(), Availability.AVAILABILITY_INVALID.INSTANCE)) {
            iE += Availability.ADAPTER.encodedSizeWithTag(5, offerPresentation.getAvailability());
        }
        if (offerPresentation.getOther_offer_logo() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(6, offerPresentation.getOther_offer_logo());
        }
        if (!Intrinsics.e(offerPresentation.getDeal_category(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, offerPresentation.getDeal_category());
        }
        if (!Intrinsics.e(offerPresentation.getAdditional_offer(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, offerPresentation.getAdditional_offer());
        }
        return !Intrinsics.e(offerPresentation.getAvailability_description(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, offerPresentation.getAvailability_description()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferPresentation offerPresentation = (OfferPresentation) obj;
        LogoCtx offer_logo = offerPresentation.getOffer_logo();
        LogoCtx logoCtxRedact = offer_logo != null ? LogoCtx.ADAPTER.redact(offer_logo) : null;
        LogoCtx other_offer_logo = offerPresentation.getOther_offer_logo();
        return OfferPresentation.a(offerPresentation, logoCtxRedact, other_offer_logo != null ? LogoCtx.ADAPTER.redact(other_offer_logo) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferPresentation offerPresentation = (OfferPresentation) obj;
        reverseProtoWriter.writeBytes(offerPresentation.unknownFields());
        if (!Intrinsics.e(offerPresentation.getAvailability_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, offerPresentation.getAvailability_description());
        }
        if (!Intrinsics.e(offerPresentation.getAdditional_offer(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, offerPresentation.getAdditional_offer());
        }
        if (!Intrinsics.e(offerPresentation.getDeal_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, offerPresentation.getDeal_category());
        }
        if (offerPresentation.getOther_offer_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 6, offerPresentation.getOther_offer_logo());
        }
        if (!Intrinsics.e(offerPresentation.getAvailability(), Availability.AVAILABILITY_INVALID.INSTANCE)) {
            Availability.ADAPTER.encodeWithTag(reverseProtoWriter, 5, offerPresentation.getAvailability());
        }
        if (!Intrinsics.e(offerPresentation.getSub_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, offerPresentation.getSub_type());
        }
        if (!Intrinsics.e(offerPresentation.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offerPresentation.getType());
        }
        if (offerPresentation.getOffer_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offerPresentation.getOffer_logo());
        }
        if (Intrinsics.e(offerPresentation.getHeader_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerPresentation.getHeader_());
    }
}
