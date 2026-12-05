package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        BookingSlots.Header headerDecode = null;
        Cta ctaDecode = null;
        BookingSlots.SlotList slotListDecode = null;
        BookingSlots.EmptyState emptyStateDecode = null;
        Analytics analyticsDecode = null;
        BookingSlots.SlotStyle slotStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BookingSlots(headerDecode, arrayList, ctaDecode, slotListDecode, emptyStateDecode, analyticsDecode, slotStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    headerDecode = BookingSlots.Header.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    arrayList.add(BookingSlots.Slot.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    slotListDecode = BookingSlots.SlotList.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    emptyStateDecode = BookingSlots.EmptyState.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    slotStyleDecode = BookingSlots.SlotStyle.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BookingSlots bookingSlots = (BookingSlots) obj;
        if (bookingSlots.getHeader_() != null) {
            BookingSlots.Header.ADAPTER.encodeWithTag(protoWriter, 1, bookingSlots.getHeader_());
        }
        BookingSlots.Slot.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, bookingSlots.getSlots());
        if (bookingSlots.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, bookingSlots.getCta());
        }
        if (bookingSlots.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, bookingSlots.getAnalytics());
        }
        if (bookingSlots.getSlot_style() != null) {
            BookingSlots.SlotStyle.ADAPTER.encodeWithTag(protoWriter, 7, bookingSlots.getSlot_style());
        }
        BookingSlots.SlotList.ADAPTER.encodeWithTag(protoWriter, 4, bookingSlots.getSlot_list());
        BookingSlots.EmptyState.ADAPTER.encodeWithTag(protoWriter, 5, bookingSlots.getEmpty_state());
        protoWriter.writeBytes(bookingSlots.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BookingSlots bookingSlots = (BookingSlots) obj;
        int iE = bookingSlots.unknownFields().e();
        if (bookingSlots.getHeader_() != null) {
            iE += BookingSlots.Header.ADAPTER.encodedSizeWithTag(1, bookingSlots.getHeader_());
        }
        int iEncodedSizeWithTag = BookingSlots.Slot.ADAPTER.asRepeated().encodedSizeWithTag(2, bookingSlots.getSlots()) + iE;
        if (bookingSlots.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(3, bookingSlots.getCta());
        }
        int iEncodedSizeWithTag2 = BookingSlots.EmptyState.ADAPTER.encodedSizeWithTag(5, bookingSlots.getEmpty_state()) + BookingSlots.SlotList.ADAPTER.encodedSizeWithTag(4, bookingSlots.getSlot_list()) + iEncodedSizeWithTag;
        if (bookingSlots.getAnalytics() != null) {
            iEncodedSizeWithTag2 += Analytics.ADAPTER.encodedSizeWithTag(6, bookingSlots.getAnalytics());
        }
        return bookingSlots.getSlot_style() != null ? BookingSlots.SlotStyle.ADAPTER.encodedSizeWithTag(7, bookingSlots.getSlot_style()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BookingSlots bookingSlots = (BookingSlots) obj;
        BookingSlots.Header header_ = bookingSlots.getHeader_();
        BookingSlots.Header headerRedact = header_ != null ? BookingSlots.Header.ADAPTER.redact(header_) : null;
        List listM256redactElements = Internal.m256redactElements(bookingSlots.getSlots(), BookingSlots.Slot.ADAPTER);
        Cta cta = bookingSlots.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        BookingSlots.SlotList slot_list = bookingSlots.getSlot_list();
        BookingSlots.SlotList slotListRedact = slot_list != null ? BookingSlots.SlotList.ADAPTER.redact(slot_list) : null;
        BookingSlots.EmptyState empty_state = bookingSlots.getEmpty_state();
        BookingSlots.EmptyState emptyStateRedact = empty_state != null ? BookingSlots.EmptyState.ADAPTER.redact(empty_state) : null;
        Analytics analytics = bookingSlots.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        BookingSlots.SlotStyle slot_style = bookingSlots.getSlot_style();
        return new BookingSlots(headerRedact, listM256redactElements, ctaRedact, slotListRedact, emptyStateRedact, analyticsRedact, slot_style != null ? BookingSlots.SlotStyle.ADAPTER.redact(slot_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BookingSlots bookingSlots = (BookingSlots) obj;
        reverseProtoWriter.writeBytes(bookingSlots.unknownFields());
        BookingSlots.EmptyState.ADAPTER.encodeWithTag(reverseProtoWriter, 5, bookingSlots.getEmpty_state());
        BookingSlots.SlotList.ADAPTER.encodeWithTag(reverseProtoWriter, 4, bookingSlots.getSlot_list());
        if (bookingSlots.getSlot_style() != null) {
            BookingSlots.SlotStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 7, bookingSlots.getSlot_style());
        }
        if (bookingSlots.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, bookingSlots.getAnalytics());
        }
        if (bookingSlots.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, bookingSlots.getCta());
        }
        BookingSlots.Slot.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, bookingSlots.getSlots());
        if (bookingSlots.getHeader_() != null) {
            BookingSlots.Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, bookingSlots.getHeader_());
        }
    }
}
