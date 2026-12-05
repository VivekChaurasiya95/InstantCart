package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class pp extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TicketListing(arrayList, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(OfferInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TicketListing ticketListing = (TicketListing) obj;
        OfferInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, ticketListing.getTickets());
        if (ticketListing.getIs_event_multiselect()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(ticketListing.getIs_event_multiselect()));
        }
        protoWriter.writeBytes(ticketListing.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TicketListing ticketListing = (TicketListing) obj;
        int iEncodedSizeWithTag = OfferInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, ticketListing.getTickets()) + ticketListing.unknownFields().e();
        return ticketListing.getIs_event_multiselect() ? ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(ticketListing.getIs_event_multiselect())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TicketListing ticketListing = (TicketListing) obj;
        return TicketListing.a(ticketListing, Internal.m256redactElements(ticketListing.getTickets(), OfferInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TicketListing ticketListing = (TicketListing) obj;
        reverseProtoWriter.writeBytes(ticketListing.unknownFields());
        if (ticketListing.getIs_event_multiselect()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(ticketListing.getIs_event_multiselect()));
        }
        OfferInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, ticketListing.getTickets());
    }
}
