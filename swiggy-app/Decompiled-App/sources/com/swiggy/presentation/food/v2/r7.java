package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NudgeOfferDetails(arrayList, strDecode, zBooleanValue, arrayList2, strDecode2, arrayList3, arrayList4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(OfferNudgePresentationInfo.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 4:
                    arrayList2.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    arrayList3.add(OfferNudgeDetail.ADAPTER.decode(protoReader));
                    break;
                case 7:
                    arrayList4.add(OfferNudgeDetail.ADAPTER.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NudgeOfferDetails nudgeOfferDetails = (NudgeOfferDetails) obj;
        OfferNudgePresentationInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, nudgeOfferDetails.getOffer_nudge_presentation_info());
        if (!Intrinsics.e(nudgeOfferDetails.getNudge_offers_meta(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, nudgeOfferDetails.getNudge_offers_meta());
        }
        if (nudgeOfferDetails.getIs_forward_progress()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(nudgeOfferDetails.getIs_forward_progress()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, nudgeOfferDetails.getUnlocked_offer_id());
        if (!Intrinsics.e(nudgeOfferDetails.getLocked_offer_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 5, nudgeOfferDetails.getLocked_offer_id());
        }
        ProtoAdapter<OfferNudgeDetail> protoAdapter2 = OfferNudgeDetail.ADAPTER;
        protoAdapter2.asRepeated().encodeWithTag(protoWriter, 6, nudgeOfferDetails.getUnlocked_offer_details());
        protoAdapter2.asRepeated().encodeWithTag(protoWriter, 7, nudgeOfferDetails.getLocked_offer_details());
        protoWriter.writeBytes(nudgeOfferDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NudgeOfferDetails nudgeOfferDetails = (NudgeOfferDetails) obj;
        int iEncodedSizeWithTag = OfferNudgePresentationInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, nudgeOfferDetails.getOffer_nudge_presentation_info()) + nudgeOfferDetails.unknownFields().e();
        if (!Intrinsics.e(nudgeOfferDetails.getNudge_offers_meta(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, nudgeOfferDetails.getNudge_offers_meta());
        }
        if (nudgeOfferDetails.getIs_forward_progress()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(nudgeOfferDetails.getIs_forward_progress()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag2 = protoAdapter.asRepeated().encodedSizeWithTag(4, nudgeOfferDetails.getUnlocked_offer_id()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(nudgeOfferDetails.getLocked_offer_id(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(5, nudgeOfferDetails.getLocked_offer_id());
        }
        ProtoAdapter<OfferNudgeDetail> protoAdapter2 = OfferNudgeDetail.ADAPTER;
        return protoAdapter2.asRepeated().encodedSizeWithTag(7, nudgeOfferDetails.getLocked_offer_details()) + protoAdapter2.asRepeated().encodedSizeWithTag(6, nudgeOfferDetails.getUnlocked_offer_details()) + iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NudgeOfferDetails nudgeOfferDetails = (NudgeOfferDetails) obj;
        List listM256redactElements = Internal.m256redactElements(nudgeOfferDetails.getOffer_nudge_presentation_info(), OfferNudgePresentationInfo.ADAPTER);
        List<OfferNudgeDetail> unlocked_offer_details = nudgeOfferDetails.getUnlocked_offer_details();
        ProtoAdapter<OfferNudgeDetail> protoAdapter = OfferNudgeDetail.ADAPTER;
        return NudgeOfferDetails.a(nudgeOfferDetails, listM256redactElements, Internal.m256redactElements(unlocked_offer_details, protoAdapter), Internal.m256redactElements(nudgeOfferDetails.getLocked_offer_details(), protoAdapter), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NudgeOfferDetails nudgeOfferDetails = (NudgeOfferDetails) obj;
        reverseProtoWriter.writeBytes(nudgeOfferDetails.unknownFields());
        ProtoAdapter<OfferNudgeDetail> protoAdapter = OfferNudgeDetail.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 7, nudgeOfferDetails.getLocked_offer_details());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 6, nudgeOfferDetails.getUnlocked_offer_details());
        if (!Intrinsics.e(nudgeOfferDetails.getLocked_offer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, nudgeOfferDetails.getLocked_offer_id());
        }
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 4, nudgeOfferDetails.getUnlocked_offer_id());
        if (nudgeOfferDetails.getIs_forward_progress()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(nudgeOfferDetails.getIs_forward_progress()));
        }
        if (!Intrinsics.e(nudgeOfferDetails.getNudge_offers_meta(), "")) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 2, nudgeOfferDetails.getNudge_offers_meta());
        }
        OfferNudgePresentationInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, nudgeOfferDetails.getOffer_nudge_presentation_info());
    }
}
