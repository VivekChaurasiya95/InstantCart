package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        OfferPresentationInfo offerPresentationInfoDecode = null;
        NoCostEmiInfo noCostEmiInfoDecode = null;
        boolean zBooleanValue = false;
        int iIntValue = 0;
        boolean zBooleanValue2 = false;
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutOfferPresentationInfoV2(offerPresentationInfoDecode, loyaltyDiscoverPresentationInfoDecode, zBooleanValue, arrayList, arrayList2, iIntValue, arrayList3, zBooleanValue2, arrayList4, arrayList5, noCostEmiInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    offerPresentationInfoDecode = OfferPresentationInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    loyaltyDiscoverPresentationInfoDecode = LoyaltyDiscoverPresentationInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 4:
                    arrayList.add(OfferPresentationInfo.ADAPTER.decode(protoReader));
                    break;
                case 5:
                    arrayList2.add(OfferPresentationInfo.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 7:
                    arrayList3.add(HighLights.ADAPTER.decode(protoReader));
                    break;
                case 8:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 9:
                    arrayList4.add(OfferPresentationInfo.ADAPTER.decode(protoReader));
                    break;
                case 10:
                    arrayList5.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 11:
                    noCostEmiInfoDecode = NoCostEmiInfo.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2 = (DineoutOfferPresentationInfoV2) obj;
        if (dineoutOfferPresentationInfoV2.getInfo() != null) {
            OfferPresentationInfo.ADAPTER.encodeWithTag(protoWriter, 1, dineoutOfferPresentationInfoV2.getInfo());
        }
        if (dineoutOfferPresentationInfoV2.getLoyalty_info() != null) {
            LoyaltyDiscoverPresentationInfo.ADAPTER.encodeWithTag(protoWriter, 2, dineoutOfferPresentationInfoV2.getLoyalty_info());
        }
        if (dineoutOfferPresentationInfoV2.getIs_one_exclusive()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(dineoutOfferPresentationInfoV2.getIs_one_exclusive()));
        }
        ProtoAdapter<OfferPresentationInfo> protoAdapter = OfferPresentationInfo.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, dineoutOfferPresentationInfoV2.getOther_offers_info());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, dineoutOfferPresentationInfoV2.getInfos());
        if (dineoutOfferPresentationInfoV2.getOffer_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(dineoutOfferPresentationInfoV2.getOffer_count()));
        }
        HighLights.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, dineoutOfferPresentationInfoV2.getOffer_highlights());
        if (dineoutOfferPresentationInfoV2.getIs_non_participating_restaurant()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(dineoutOfferPresentationInfoV2.getIs_non_participating_restaurant()));
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 9, dineoutOfferPresentationInfoV2.getVendor_offer_infos());
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 10, dineoutOfferPresentationInfoV2.getUpgraded_offers());
        if (dineoutOfferPresentationInfoV2.getNo_cost_emi_info() != null) {
            NoCostEmiInfo.ADAPTER.encodeWithTag(protoWriter, 11, dineoutOfferPresentationInfoV2.getNo_cost_emi_info());
        }
        protoWriter.writeBytes(dineoutOfferPresentationInfoV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2 = (DineoutOfferPresentationInfoV2) obj;
        int iE = dineoutOfferPresentationInfoV2.unknownFields().e();
        if (dineoutOfferPresentationInfoV2.getInfo() != null) {
            iE += OfferPresentationInfo.ADAPTER.encodedSizeWithTag(1, dineoutOfferPresentationInfoV2.getInfo());
        }
        if (dineoutOfferPresentationInfoV2.getLoyalty_info() != null) {
            iE += LoyaltyDiscoverPresentationInfo.ADAPTER.encodedSizeWithTag(2, dineoutOfferPresentationInfoV2.getLoyalty_info());
        }
        if (dineoutOfferPresentationInfoV2.getIs_one_exclusive()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(dineoutOfferPresentationInfoV2.getIs_one_exclusive()));
        }
        ProtoAdapter<OfferPresentationInfo> protoAdapter = OfferPresentationInfo.ADAPTER;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(5, dineoutOfferPresentationInfoV2.getInfos()) + protoAdapter.asRepeated().encodedSizeWithTag(4, dineoutOfferPresentationInfoV2.getOther_offers_info()) + iE;
        if (dineoutOfferPresentationInfoV2.getOffer_count() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(dineoutOfferPresentationInfoV2.getOffer_count()));
        }
        int iEncodedSizeWithTag2 = HighLights.ADAPTER.asRepeated().encodedSizeWithTag(7, dineoutOfferPresentationInfoV2.getOffer_highlights()) + iEncodedSizeWithTag;
        if (dineoutOfferPresentationInfoV2.getIs_non_participating_restaurant()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(dineoutOfferPresentationInfoV2.getIs_non_participating_restaurant()));
        }
        int iEncodedSizeWithTag3 = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(10, dineoutOfferPresentationInfoV2.getUpgraded_offers()) + protoAdapter.asRepeated().encodedSizeWithTag(9, dineoutOfferPresentationInfoV2.getVendor_offer_infos()) + iEncodedSizeWithTag2;
        return dineoutOfferPresentationInfoV2.getNo_cost_emi_info() != null ? NoCostEmiInfo.ADAPTER.encodedSizeWithTag(11, dineoutOfferPresentationInfoV2.getNo_cost_emi_info()) + iEncodedSizeWithTag3 : iEncodedSizeWithTag3;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2 = (DineoutOfferPresentationInfoV2) obj;
        OfferPresentationInfo info = dineoutOfferPresentationInfoV2.getInfo();
        OfferPresentationInfo offerPresentationInfoRedact = info != null ? OfferPresentationInfo.ADAPTER.redact(info) : null;
        LoyaltyDiscoverPresentationInfo loyalty_info = dineoutOfferPresentationInfoV2.getLoyalty_info();
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfoRedact = loyalty_info != null ? LoyaltyDiscoverPresentationInfo.ADAPTER.redact(loyalty_info) : null;
        List<OfferPresentationInfo> other_offers_info = dineoutOfferPresentationInfoV2.getOther_offers_info();
        ProtoAdapter<OfferPresentationInfo> protoAdapter = OfferPresentationInfo.ADAPTER;
        List listM256redactElements = Internal.m256redactElements(other_offers_info, protoAdapter);
        List listM256redactElements2 = Internal.m256redactElements(dineoutOfferPresentationInfoV2.getInfos(), protoAdapter);
        List listM256redactElements3 = Internal.m256redactElements(dineoutOfferPresentationInfoV2.getOffer_highlights(), HighLights.ADAPTER);
        List listM256redactElements4 = Internal.m256redactElements(dineoutOfferPresentationInfoV2.getVendor_offer_infos(), protoAdapter);
        NoCostEmiInfo no_cost_emi_info = dineoutOfferPresentationInfoV2.getNo_cost_emi_info();
        return DineoutOfferPresentationInfoV2.a(dineoutOfferPresentationInfoV2, offerPresentationInfoRedact, loyaltyDiscoverPresentationInfoRedact, listM256redactElements, listM256redactElements2, listM256redactElements3, listM256redactElements4, no_cost_emi_info != null ? NoCostEmiInfo.ADAPTER.redact(no_cost_emi_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2 = (DineoutOfferPresentationInfoV2) obj;
        reverseProtoWriter.writeBytes(dineoutOfferPresentationInfoV2.unknownFields());
        if (dineoutOfferPresentationInfoV2.getNo_cost_emi_info() != null) {
            NoCostEmiInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 11, dineoutOfferPresentationInfoV2.getNo_cost_emi_info());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 10, dineoutOfferPresentationInfoV2.getUpgraded_offers());
        ProtoAdapter<OfferPresentationInfo> protoAdapter = OfferPresentationInfo.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 9, dineoutOfferPresentationInfoV2.getVendor_offer_infos());
        if (dineoutOfferPresentationInfoV2.getIs_non_participating_restaurant()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(dineoutOfferPresentationInfoV2.getIs_non_participating_restaurant()));
        }
        HighLights.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, dineoutOfferPresentationInfoV2.getOffer_highlights());
        if (dineoutOfferPresentationInfoV2.getOffer_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(dineoutOfferPresentationInfoV2.getOffer_count()));
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 5, dineoutOfferPresentationInfoV2.getInfos());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 4, dineoutOfferPresentationInfoV2.getOther_offers_info());
        if (dineoutOfferPresentationInfoV2.getIs_one_exclusive()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(dineoutOfferPresentationInfoV2.getIs_one_exclusive()));
        }
        if (dineoutOfferPresentationInfoV2.getLoyalty_info() != null) {
            LoyaltyDiscoverPresentationInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dineoutOfferPresentationInfoV2.getLoyalty_info());
        }
        if (dineoutOfferPresentationInfoV2.getInfo() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 1, dineoutOfferPresentationInfoV2.getInfo());
        }
    }
}
