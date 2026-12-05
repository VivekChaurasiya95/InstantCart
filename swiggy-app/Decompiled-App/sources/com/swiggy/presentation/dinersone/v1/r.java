package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TicketDetail ticketDetailDecode = null;
        DealTimingInfo dealTimingInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DateAndGuestWidget(ticketDetailDecode, dealTimingInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                ticketDetailDecode = TicketDetail.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dealTimingInfoDecode = DealTimingInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DateAndGuestWidget dateAndGuestWidget = (DateAndGuestWidget) obj;
        if (dateAndGuestWidget.getTicket_detail() != null) {
            TicketDetail.ADAPTER.encodeWithTag(protoWriter, 1, dateAndGuestWidget.getTicket_detail());
        }
        if (dateAndGuestWidget.getDeal_timing_info() != null) {
            DealTimingInfo.ADAPTER.encodeWithTag(protoWriter, 2, dateAndGuestWidget.getDeal_timing_info());
        }
        protoWriter.writeBytes(dateAndGuestWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DateAndGuestWidget dateAndGuestWidget = (DateAndGuestWidget) obj;
        int iE = dateAndGuestWidget.unknownFields().e();
        if (dateAndGuestWidget.getTicket_detail() != null) {
            iE += TicketDetail.ADAPTER.encodedSizeWithTag(1, dateAndGuestWidget.getTicket_detail());
        }
        return dateAndGuestWidget.getDeal_timing_info() != null ? DealTimingInfo.ADAPTER.encodedSizeWithTag(2, dateAndGuestWidget.getDeal_timing_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DateAndGuestWidget dateAndGuestWidget = (DateAndGuestWidget) obj;
        TicketDetail ticket_detail = dateAndGuestWidget.getTicket_detail();
        TicketDetail ticketDetailRedact = ticket_detail != null ? TicketDetail.ADAPTER.redact(ticket_detail) : null;
        DealTimingInfo deal_timing_info = dateAndGuestWidget.getDeal_timing_info();
        return new DateAndGuestWidget(ticketDetailRedact, deal_timing_info != null ? DealTimingInfo.ADAPTER.redact(deal_timing_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DateAndGuestWidget dateAndGuestWidget = (DateAndGuestWidget) obj;
        reverseProtoWriter.writeBytes(dateAndGuestWidget.unknownFields());
        if (dateAndGuestWidget.getDeal_timing_info() != null) {
            DealTimingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dateAndGuestWidget.getDeal_timing_info());
        }
        if (dateAndGuestWidget.getTicket_detail() != null) {
            TicketDetail.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dateAndGuestWidget.getTicket_detail());
        }
    }
}
