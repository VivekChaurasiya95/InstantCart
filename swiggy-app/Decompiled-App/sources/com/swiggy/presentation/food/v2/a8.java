package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.rng.growth.offersfoodbusiness.v1.LoyaltyDiscoverPresentationInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        HabitMilestoneInfo habitMilestoneInfoDecode = null;
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferInfoWithStyle(arrayList, ctaDecode, habitMilestoneInfoDecode, loyaltyDiscoverPresentationInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Offer.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                habitMilestoneInfoDecode = HabitMilestoneInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                loyaltyDiscoverPresentationInfoDecode = LoyaltyDiscoverPresentationInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferInfoWithStyle offerInfoWithStyle = (OfferInfoWithStyle) obj;
        Offer.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, offerInfoWithStyle.getOffers());
        if (offerInfoWithStyle.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, offerInfoWithStyle.getCta());
        }
        if (offerInfoWithStyle.getHabit_milestone_info() != null) {
            HabitMilestoneInfo.ADAPTER.encodeWithTag(protoWriter, 3, offerInfoWithStyle.getHabit_milestone_info());
        }
        if (offerInfoWithStyle.getLoyalty_discover_presentation_info() != null) {
            LoyaltyDiscoverPresentationInfo.ADAPTER.encodeWithTag(protoWriter, 4, offerInfoWithStyle.getLoyalty_discover_presentation_info());
        }
        protoWriter.writeBytes(offerInfoWithStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferInfoWithStyle offerInfoWithStyle = (OfferInfoWithStyle) obj;
        int iEncodedSizeWithTag = Offer.ADAPTER.asRepeated().encodedSizeWithTag(1, offerInfoWithStyle.getOffers()) + offerInfoWithStyle.unknownFields().e();
        if (offerInfoWithStyle.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(2, offerInfoWithStyle.getCta());
        }
        if (offerInfoWithStyle.getHabit_milestone_info() != null) {
            iEncodedSizeWithTag += HabitMilestoneInfo.ADAPTER.encodedSizeWithTag(3, offerInfoWithStyle.getHabit_milestone_info());
        }
        return offerInfoWithStyle.getLoyalty_discover_presentation_info() != null ? LoyaltyDiscoverPresentationInfo.ADAPTER.encodedSizeWithTag(4, offerInfoWithStyle.getLoyalty_discover_presentation_info()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferInfoWithStyle offerInfoWithStyle = (OfferInfoWithStyle) obj;
        List listM256redactElements = Internal.m256redactElements(offerInfoWithStyle.getOffers(), Offer.ADAPTER);
        Cta cta = offerInfoWithStyle.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        HabitMilestoneInfo habit_milestone_info = offerInfoWithStyle.getHabit_milestone_info();
        HabitMilestoneInfo habitMilestoneInfoRedact = habit_milestone_info != null ? HabitMilestoneInfo.ADAPTER.redact(habit_milestone_info) : null;
        LoyaltyDiscoverPresentationInfo loyalty_discover_presentation_info = offerInfoWithStyle.getLoyalty_discover_presentation_info();
        return new OfferInfoWithStyle(listM256redactElements, ctaRedact, habitMilestoneInfoRedact, loyalty_discover_presentation_info != null ? LoyaltyDiscoverPresentationInfo.ADAPTER.redact(loyalty_discover_presentation_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferInfoWithStyle offerInfoWithStyle = (OfferInfoWithStyle) obj;
        reverseProtoWriter.writeBytes(offerInfoWithStyle.unknownFields());
        if (offerInfoWithStyle.getLoyalty_discover_presentation_info() != null) {
            LoyaltyDiscoverPresentationInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, offerInfoWithStyle.getLoyalty_discover_presentation_info());
        }
        if (offerInfoWithStyle.getHabit_milestone_info() != null) {
            HabitMilestoneInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, offerInfoWithStyle.getHabit_milestone_info());
        }
        if (offerInfoWithStyle.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offerInfoWithStyle.getCta());
        }
        Offer.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, offerInfoWithStyle.getOffers());
    }
}
