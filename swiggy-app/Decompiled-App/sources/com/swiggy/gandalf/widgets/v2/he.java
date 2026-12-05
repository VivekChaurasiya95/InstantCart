package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class he extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        MastheadCalendar.ItemStyle itemStyleDecode = null;
        AnyMessage anyMessageDecode = null;
        Header headerDecode = null;
        CalendarHelpCard calendarHelpCardDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MastheadCalendar(itemStyleDecode, anyMessageDecode, headerDecode, calendarHelpCardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                itemStyleDecode = MastheadCalendar.ItemStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                headerDecode = Header.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                calendarHelpCardDecode = CalendarHelpCard.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MastheadCalendar mastheadCalendar = (MastheadCalendar) obj;
        if (mastheadCalendar.getItem_style() != null) {
            MastheadCalendar.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 1, mastheadCalendar.getItem_style());
        }
        if (mastheadCalendar.getCard() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 2, mastheadCalendar.getCard());
        }
        if (mastheadCalendar.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 3, mastheadCalendar.getHeader_());
        }
        if (mastheadCalendar.getHelp_card() != null) {
            CalendarHelpCard.ADAPTER.encodeWithTag(protoWriter, 4, mastheadCalendar.getHelp_card());
        }
        protoWriter.writeBytes(mastheadCalendar.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MastheadCalendar mastheadCalendar = (MastheadCalendar) obj;
        int iE = mastheadCalendar.unknownFields().e();
        if (mastheadCalendar.getItem_style() != null) {
            iE += MastheadCalendar.ItemStyle.ADAPTER.encodedSizeWithTag(1, mastheadCalendar.getItem_style());
        }
        if (mastheadCalendar.getCard() != null) {
            iE += AnyMessage.ADAPTER.encodedSizeWithTag(2, mastheadCalendar.getCard());
        }
        if (mastheadCalendar.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(3, mastheadCalendar.getHeader_());
        }
        return mastheadCalendar.getHelp_card() != null ? CalendarHelpCard.ADAPTER.encodedSizeWithTag(4, mastheadCalendar.getHelp_card()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MastheadCalendar mastheadCalendar = (MastheadCalendar) obj;
        MastheadCalendar.ItemStyle item_style = mastheadCalendar.getItem_style();
        MastheadCalendar.ItemStyle itemStyleRedact = item_style != null ? MastheadCalendar.ItemStyle.ADAPTER.redact(item_style) : null;
        AnyMessage card = mastheadCalendar.getCard();
        AnyMessage anyMessageRedact = card != null ? AnyMessage.ADAPTER.redact(card) : null;
        Header header_ = mastheadCalendar.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        CalendarHelpCard help_card = mastheadCalendar.getHelp_card();
        return new MastheadCalendar(itemStyleRedact, anyMessageRedact, headerRedact, help_card != null ? CalendarHelpCard.ADAPTER.redact(help_card) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MastheadCalendar mastheadCalendar = (MastheadCalendar) obj;
        reverseProtoWriter.writeBytes(mastheadCalendar.unknownFields());
        if (mastheadCalendar.getHelp_card() != null) {
            CalendarHelpCard.ADAPTER.encodeWithTag(reverseProtoWriter, 4, mastheadCalendar.getHelp_card());
        }
        if (mastheadCalendar.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 3, mastheadCalendar.getHeader_());
        }
        if (mastheadCalendar.getCard() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 2, mastheadCalendar.getCard());
        }
        if (mastheadCalendar.getItem_style() != null) {
            MastheadCalendar.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 1, mastheadCalendar.getItem_style());
        }
    }
}
