package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.Header;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Header headerDecode = null;
        Footer footerDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CombinedTicketListingInfo(headerDecode, arrayList, footerDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                headerDecode = Header.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(TicketListing.ADAPTER.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                footerDecode = Footer.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CombinedTicketListingInfo combinedTicketListingInfo = (CombinedTicketListingInfo) obj;
        if (combinedTicketListingInfo.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 1, combinedTicketListingInfo.getHeader_());
        }
        TicketListing.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, combinedTicketListingInfo.getTicket_listings());
        if (combinedTicketListingInfo.getFooter() != null) {
            Footer.ADAPTER.encodeWithTag(protoWriter, 3, combinedTicketListingInfo.getFooter());
        }
        protoWriter.writeBytes(combinedTicketListingInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CombinedTicketListingInfo combinedTicketListingInfo = (CombinedTicketListingInfo) obj;
        int iE = combinedTicketListingInfo.unknownFields().e();
        if (combinedTicketListingInfo.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(1, combinedTicketListingInfo.getHeader_());
        }
        int iEncodedSizeWithTag = TicketListing.ADAPTER.asRepeated().encodedSizeWithTag(2, combinedTicketListingInfo.getTicket_listings()) + iE;
        return combinedTicketListingInfo.getFooter() != null ? Footer.ADAPTER.encodedSizeWithTag(3, combinedTicketListingInfo.getFooter()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CombinedTicketListingInfo combinedTicketListingInfo = (CombinedTicketListingInfo) obj;
        Header header_ = combinedTicketListingInfo.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        List listM256redactElements = Internal.m256redactElements(combinedTicketListingInfo.getTicket_listings(), TicketListing.ADAPTER);
        Footer footer = combinedTicketListingInfo.getFooter();
        return new CombinedTicketListingInfo(headerRedact, listM256redactElements, footer != null ? Footer.ADAPTER.redact(footer) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CombinedTicketListingInfo combinedTicketListingInfo = (CombinedTicketListingInfo) obj;
        reverseProtoWriter.writeBytes(combinedTicketListingInfo.unknownFields());
        if (combinedTicketListingInfo.getFooter() != null) {
            Footer.ADAPTER.encodeWithTag(reverseProtoWriter, 3, combinedTicketListingInfo.getFooter());
        }
        TicketListing.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, combinedTicketListingInfo.getTicket_listings());
        if (combinedTicketListingInfo.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, combinedTicketListingInfo.getHeader_());
        }
    }
}
