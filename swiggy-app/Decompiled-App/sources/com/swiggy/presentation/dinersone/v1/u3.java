package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.Header;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Header headerDecode = null;
        Footer footerDecode = null;
        Header headerDecode2 = null;
        Styles stylesDecode = null;
        String strDecode = "";
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TicketListing(headerDecode, arrayList, ctaDecode, strDecode, footerDecode, headerDecode2, stylesDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    headerDecode = Header.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    arrayList.add(TicketDetail.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    footerDecode = Footer.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    headerDecode2 = Header.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    stylesDecode = Styles.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TicketListing ticketListing = (TicketListing) obj;
        if (ticketListing.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 1, ticketListing.getHeader_());
        }
        TicketDetail.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, ticketListing.getTicket_details());
        if (ticketListing.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, ticketListing.getCta());
        }
        if (!Intrinsics.e(ticketListing.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, ticketListing.getBackground_color());
        }
        if (ticketListing.getFooter() != null) {
            Footer.ADAPTER.encodeWithTag(protoWriter, 5, ticketListing.getFooter());
        }
        if (ticketListing.getDisabled_header() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 6, ticketListing.getDisabled_header());
        }
        if (ticketListing.getSlot_styles() != null) {
            Styles.ADAPTER.encodeWithTag(protoWriter, 7, ticketListing.getSlot_styles());
        }
        protoWriter.writeBytes(ticketListing.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TicketListing ticketListing = (TicketListing) obj;
        int iE = ticketListing.unknownFields().e();
        if (ticketListing.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(1, ticketListing.getHeader_());
        }
        int iEncodedSizeWithTag = TicketDetail.ADAPTER.asRepeated().encodedSizeWithTag(2, ticketListing.getTicket_details()) + iE;
        if (ticketListing.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(3, ticketListing.getCta());
        }
        if (!Intrinsics.e(ticketListing.getBackground_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, ticketListing.getBackground_color());
        }
        if (ticketListing.getFooter() != null) {
            iEncodedSizeWithTag += Footer.ADAPTER.encodedSizeWithTag(5, ticketListing.getFooter());
        }
        if (ticketListing.getDisabled_header() != null) {
            iEncodedSizeWithTag += Header.ADAPTER.encodedSizeWithTag(6, ticketListing.getDisabled_header());
        }
        return ticketListing.getSlot_styles() != null ? Styles.ADAPTER.encodedSizeWithTag(7, ticketListing.getSlot_styles()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TicketListing ticketListing = (TicketListing) obj;
        Header header_ = ticketListing.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        List listM256redactElements = Internal.m256redactElements(ticketListing.getTicket_details(), TicketDetail.ADAPTER);
        Cta cta = ticketListing.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Footer footer = ticketListing.getFooter();
        Footer footerRedact = footer != null ? Footer.ADAPTER.redact(footer) : null;
        Header disabled_header = ticketListing.getDisabled_header();
        Header headerRedact2 = disabled_header != null ? Header.ADAPTER.redact(disabled_header) : null;
        Styles slot_styles = ticketListing.getSlot_styles();
        return TicketListing.a(ticketListing, headerRedact, listM256redactElements, ctaRedact, footerRedact, headerRedact2, slot_styles != null ? Styles.ADAPTER.redact(slot_styles) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TicketListing ticketListing = (TicketListing) obj;
        reverseProtoWriter.writeBytes(ticketListing.unknownFields());
        if (ticketListing.getSlot_styles() != null) {
            Styles.ADAPTER.encodeWithTag(reverseProtoWriter, 7, ticketListing.getSlot_styles());
        }
        if (ticketListing.getDisabled_header() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 6, ticketListing.getDisabled_header());
        }
        if (ticketListing.getFooter() != null) {
            Footer.ADAPTER.encodeWithTag(reverseProtoWriter, 5, ticketListing.getFooter());
        }
        if (!Intrinsics.e(ticketListing.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, ticketListing.getBackground_color());
        }
        if (ticketListing.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, ticketListing.getCta());
        }
        TicketDetail.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, ticketListing.getTicket_details());
        if (ticketListing.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ticketListing.getHeader_());
        }
    }
}
