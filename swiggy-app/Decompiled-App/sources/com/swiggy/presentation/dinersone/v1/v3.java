package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TicketDetail ticketDetailDecode = null;
        TicketListing ticketListingDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TicketListingInfo(ticketDetailDecode, ticketListingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                ticketDetailDecode = TicketDetail.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ticketListingDecode = TicketListing.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TicketListingInfo ticketListingInfo = (TicketListingInfo) obj;
        if (ticketListingInfo.getTicket_detail() != null) {
            TicketDetail.ADAPTER.encodeWithTag(protoWriter, 1, ticketListingInfo.getTicket_detail());
        }
        if (ticketListingInfo.getTicket_listing() != null) {
            TicketListing.ADAPTER.encodeWithTag(protoWriter, 2, ticketListingInfo.getTicket_listing());
        }
        protoWriter.writeBytes(ticketListingInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TicketListingInfo ticketListingInfo = (TicketListingInfo) obj;
        int iE = ticketListingInfo.unknownFields().e();
        if (ticketListingInfo.getTicket_detail() != null) {
            iE += TicketDetail.ADAPTER.encodedSizeWithTag(1, ticketListingInfo.getTicket_detail());
        }
        return ticketListingInfo.getTicket_listing() != null ? TicketListing.ADAPTER.encodedSizeWithTag(2, ticketListingInfo.getTicket_listing()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TicketListingInfo ticketListingInfo = (TicketListingInfo) obj;
        TicketDetail ticket_detail = ticketListingInfo.getTicket_detail();
        TicketDetail ticketDetailRedact = ticket_detail != null ? TicketDetail.ADAPTER.redact(ticket_detail) : null;
        TicketListing ticket_listing = ticketListingInfo.getTicket_listing();
        return new TicketListingInfo(ticketDetailRedact, ticket_listing != null ? TicketListing.ADAPTER.redact(ticket_listing) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TicketListingInfo ticketListingInfo = (TicketListingInfo) obj;
        reverseProtoWriter.writeBytes(ticketListingInfo.unknownFields());
        if (ticketListingInfo.getTicket_listing() != null) {
            TicketListing.ADAPTER.encodeWithTag(reverseProtoWriter, 2, ticketListingInfo.getTicket_listing());
        }
        if (ticketListingInfo.getTicket_detail() != null) {
            TicketDetail.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ticketListingInfo.getTicket_detail());
        }
    }
}
