package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        CalendarDropDownStrip calendarDropDownStripDecode = null;
        String strDecode = "";
        HelpCard helpCardDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CalendarHelpCard(calendarDropDownStripDecode, helpCardDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                calendarDropDownStripDecode = CalendarDropDownStrip.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                helpCardDecode = HelpCard.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CalendarHelpCard calendarHelpCard = (CalendarHelpCard) obj;
        if (calendarHelpCard.getCalendar_strip() != null) {
            CalendarDropDownStrip.ADAPTER.encodeWithTag(protoWriter, 1, calendarHelpCard.getCalendar_strip());
        }
        if (calendarHelpCard.getHelp_card() != null) {
            HelpCard.ADAPTER.encodeWithTag(protoWriter, 2, calendarHelpCard.getHelp_card());
        }
        if (!Intrinsics.e(calendarHelpCard.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, calendarHelpCard.getWidget_id());
        }
        protoWriter.writeBytes(calendarHelpCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CalendarHelpCard calendarHelpCard = (CalendarHelpCard) obj;
        int iE = calendarHelpCard.unknownFields().e();
        if (calendarHelpCard.getCalendar_strip() != null) {
            iE += CalendarDropDownStrip.ADAPTER.encodedSizeWithTag(1, calendarHelpCard.getCalendar_strip());
        }
        if (calendarHelpCard.getHelp_card() != null) {
            iE += HelpCard.ADAPTER.encodedSizeWithTag(2, calendarHelpCard.getHelp_card());
        }
        return !Intrinsics.e(calendarHelpCard.getWidget_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, calendarHelpCard.getWidget_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CalendarHelpCard calendarHelpCard = (CalendarHelpCard) obj;
        CalendarDropDownStrip calendar_strip = calendarHelpCard.getCalendar_strip();
        CalendarDropDownStrip calendarDropDownStripRedact = calendar_strip != null ? CalendarDropDownStrip.ADAPTER.redact(calendar_strip) : null;
        HelpCard help_card = calendarHelpCard.getHelp_card();
        return CalendarHelpCard.a(calendarHelpCard, calendarDropDownStripRedact, help_card != null ? HelpCard.ADAPTER.redact(help_card) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CalendarHelpCard calendarHelpCard = (CalendarHelpCard) obj;
        reverseProtoWriter.writeBytes(calendarHelpCard.unknownFields());
        if (!Intrinsics.e(calendarHelpCard.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, calendarHelpCard.getWidget_id());
        }
        if (calendarHelpCard.getHelp_card() != null) {
            HelpCard.ADAPTER.encodeWithTag(reverseProtoWriter, 2, calendarHelpCard.getHelp_card());
        }
        if (calendarHelpCard.getCalendar_strip() != null) {
            CalendarDropDownStrip.ADAPTER.encodeWithTag(reverseProtoWriter, 1, calendarHelpCard.getCalendar_strip());
        }
    }
}
