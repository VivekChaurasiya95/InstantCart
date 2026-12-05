package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        SegmentInfo segmentInfoDecode = null;
        TabsOfferInfo tabsOfferInfoDecode = null;
        OffersInfo offersInfoDecode = null;
        OffersInfo offersInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DayWiseOfferInfo(segmentInfoDecode, tabsOfferInfoDecode, offersInfoDecode, offersInfoDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                segmentInfoDecode = SegmentInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                tabsOfferInfoDecode = TabsOfferInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                offersInfoDecode = OffersInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                offersInfoDecode2 = OffersInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) obj;
        if (dayWiseOfferInfo.getSegment() != null) {
            SegmentInfo.ADAPTER.encodeWithTag(protoWriter, 1, dayWiseOfferInfo.getSegment());
        }
        if (dayWiseOfferInfo.getTabs_offer_info() != null) {
            TabsOfferInfo.ADAPTER.encodeWithTag(protoWriter, 2, dayWiseOfferInfo.getTabs_offer_info());
        }
        if (dayWiseOfferInfo.getAdd_on_offer() != null) {
            OffersInfo.ADAPTER.encodeWithTag(protoWriter, 3, dayWiseOfferInfo.getAdd_on_offer());
        }
        if (dayWiseOfferInfo.getDine_cash_info() != null) {
            OffersInfo.ADAPTER.encodeWithTag(protoWriter, 4, dayWiseOfferInfo.getDine_cash_info());
        }
        protoWriter.writeBytes(dayWiseOfferInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) obj;
        int iE = dayWiseOfferInfo.unknownFields().e();
        if (dayWiseOfferInfo.getSegment() != null) {
            iE += SegmentInfo.ADAPTER.encodedSizeWithTag(1, dayWiseOfferInfo.getSegment());
        }
        if (dayWiseOfferInfo.getTabs_offer_info() != null) {
            iE += TabsOfferInfo.ADAPTER.encodedSizeWithTag(2, dayWiseOfferInfo.getTabs_offer_info());
        }
        if (dayWiseOfferInfo.getAdd_on_offer() != null) {
            iE += OffersInfo.ADAPTER.encodedSizeWithTag(3, dayWiseOfferInfo.getAdd_on_offer());
        }
        return dayWiseOfferInfo.getDine_cash_info() != null ? OffersInfo.ADAPTER.encodedSizeWithTag(4, dayWiseOfferInfo.getDine_cash_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) obj;
        SegmentInfo segment = dayWiseOfferInfo.getSegment();
        SegmentInfo segmentInfoRedact = segment != null ? SegmentInfo.ADAPTER.redact(segment) : null;
        TabsOfferInfo tabs_offer_info = dayWiseOfferInfo.getTabs_offer_info();
        TabsOfferInfo tabsOfferInfoRedact = tabs_offer_info != null ? TabsOfferInfo.ADAPTER.redact(tabs_offer_info) : null;
        OffersInfo add_on_offer = dayWiseOfferInfo.getAdd_on_offer();
        OffersInfo offersInfoRedact = add_on_offer != null ? OffersInfo.ADAPTER.redact(add_on_offer) : null;
        OffersInfo dine_cash_info = dayWiseOfferInfo.getDine_cash_info();
        return new DayWiseOfferInfo(segmentInfoRedact, tabsOfferInfoRedact, offersInfoRedact, dine_cash_info != null ? OffersInfo.ADAPTER.redact(dine_cash_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) obj;
        reverseProtoWriter.writeBytes(dayWiseOfferInfo.unknownFields());
        if (dayWiseOfferInfo.getDine_cash_info() != null) {
            OffersInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, dayWiseOfferInfo.getDine_cash_info());
        }
        if (dayWiseOfferInfo.getAdd_on_offer() != null) {
            OffersInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dayWiseOfferInfo.getAdd_on_offer());
        }
        if (dayWiseOfferInfo.getTabs_offer_info() != null) {
            TabsOfferInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dayWiseOfferInfo.getTabs_offer_info());
        }
        if (dayWiseOfferInfo.getSegment() != null) {
            SegmentInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dayWiseOfferInfo.getSegment());
        }
    }
}
