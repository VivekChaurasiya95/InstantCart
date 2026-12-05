package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.Tab;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        DealTimingInfo.DisplayType displayTypeDecode = DealTimingInfo.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Styles stylesDecode = null;
        CombinedTicketListingInfo combinedTicketListingInfoDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        RichText richTextDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DealTimingInfo(richTextDecode, arrayList, stylesDecode, combinedTicketListingInfoDecode, zBooleanValue, arrayList2, zBooleanValue2, displayTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    richTextDecode = RichText.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    arrayList.add(DealDateInfo.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    stylesDecode = Styles.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    combinedTicketListingInfoDecode = CombinedTicketListingInfo.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    arrayList2.add(Tab.ADAPTER.decode(protoReader));
                    break;
                case 7:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 8:
                    try {
                        displayTypeDecode = DealTimingInfo.DisplayType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DealTimingInfo dealTimingInfo = (DealTimingInfo) obj;
        if (dealTimingInfo.getHeader_() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 1, dealTimingInfo.getHeader_());
        }
        DealDateInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, dealTimingInfo.getDates());
        if (dealTimingInfo.getSlot_styles() != null) {
            Styles.ADAPTER.encodeWithTag(protoWriter, 3, dealTimingInfo.getSlot_styles());
        }
        if (dealTimingInfo.getOffers() != null) {
            CombinedTicketListingInfo.ADAPTER.encodeWithTag(protoWriter, 4, dealTimingInfo.getOffers());
        }
        if (dealTimingInfo.getIs_slot_sold_out_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(dealTimingInfo.getIs_slot_sold_out_enabled()));
        }
        Tab.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, dealTimingInfo.getSlot_group_header());
        if (dealTimingInfo.getIs_offer_default_selection_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(dealTimingInfo.getIs_offer_default_selection_enabled()));
        }
        if (!Intrinsics.e(dealTimingInfo.getDisplay_type(), DealTimingInfo.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            DealTimingInfo.DisplayType.ADAPTER.encodeWithTag(protoWriter, 8, dealTimingInfo.getDisplay_type());
        }
        protoWriter.writeBytes(dealTimingInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DealTimingInfo dealTimingInfo = (DealTimingInfo) obj;
        int iE = dealTimingInfo.unknownFields().e();
        if (dealTimingInfo.getHeader_() != null) {
            iE += RichText.ADAPTER.encodedSizeWithTag(1, dealTimingInfo.getHeader_());
        }
        int iEncodedSizeWithTag = DealDateInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, dealTimingInfo.getDates()) + iE;
        if (dealTimingInfo.getSlot_styles() != null) {
            iEncodedSizeWithTag += Styles.ADAPTER.encodedSizeWithTag(3, dealTimingInfo.getSlot_styles());
        }
        if (dealTimingInfo.getOffers() != null) {
            iEncodedSizeWithTag += CombinedTicketListingInfo.ADAPTER.encodedSizeWithTag(4, dealTimingInfo.getOffers());
        }
        if (dealTimingInfo.getIs_slot_sold_out_enabled()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(dealTimingInfo.getIs_slot_sold_out_enabled()));
        }
        int iEncodedSizeWithTag2 = Tab.ADAPTER.asRepeated().encodedSizeWithTag(6, dealTimingInfo.getSlot_group_header()) + iEncodedSizeWithTag;
        if (dealTimingInfo.getIs_offer_default_selection_enabled()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(dealTimingInfo.getIs_offer_default_selection_enabled()));
        }
        return !Intrinsics.e(dealTimingInfo.getDisplay_type(), DealTimingInfo.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE) ? DealTimingInfo.DisplayType.ADAPTER.encodedSizeWithTag(8, dealTimingInfo.getDisplay_type()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DealTimingInfo dealTimingInfo = (DealTimingInfo) obj;
        RichText header_ = dealTimingInfo.getHeader_();
        RichText richTextRedact = header_ != null ? RichText.ADAPTER.redact(header_) : null;
        List listM256redactElements = Internal.m256redactElements(dealTimingInfo.getDates(), DealDateInfo.ADAPTER);
        Styles slot_styles = dealTimingInfo.getSlot_styles();
        Styles stylesRedact = slot_styles != null ? Styles.ADAPTER.redact(slot_styles) : null;
        CombinedTicketListingInfo offers = dealTimingInfo.getOffers();
        return DealTimingInfo.a(dealTimingInfo, richTextRedact, listM256redactElements, stylesRedact, offers != null ? CombinedTicketListingInfo.ADAPTER.redact(offers) : null, Internal.m256redactElements(dealTimingInfo.getSlot_group_header(), Tab.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DealTimingInfo dealTimingInfo = (DealTimingInfo) obj;
        reverseProtoWriter.writeBytes(dealTimingInfo.unknownFields());
        if (!Intrinsics.e(dealTimingInfo.getDisplay_type(), DealTimingInfo.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            DealTimingInfo.DisplayType.ADAPTER.encodeWithTag(reverseProtoWriter, 8, dealTimingInfo.getDisplay_type());
        }
        if (dealTimingInfo.getIs_offer_default_selection_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(dealTimingInfo.getIs_offer_default_selection_enabled()));
        }
        Tab.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, dealTimingInfo.getSlot_group_header());
        if (dealTimingInfo.getIs_slot_sold_out_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(dealTimingInfo.getIs_slot_sold_out_enabled()));
        }
        if (dealTimingInfo.getOffers() != null) {
            CombinedTicketListingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, dealTimingInfo.getOffers());
        }
        if (dealTimingInfo.getSlot_styles() != null) {
            Styles.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dealTimingInfo.getSlot_styles());
        }
        DealDateInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, dealTimingInfo.getDates());
        if (dealTimingInfo.getHeader_() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dealTimingInfo.getHeader_());
        }
    }
}
