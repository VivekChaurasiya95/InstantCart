package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        CalendarPopUp calendarPopUpDecode = null;
        ToolTip toolTipDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CalendarDropDownStrip(strDecode, calendarPopUpDecode, toolTipDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                calendarPopUpDecode = CalendarPopUp.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                toolTipDecode = ToolTip.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CalendarDropDownStrip calendarDropDownStrip = (CalendarDropDownStrip) obj;
        if (!Intrinsics.e(calendarDropDownStrip.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, calendarDropDownStrip.getTitle());
        }
        if (calendarDropDownStrip.getCalendar_popup() != null) {
            CalendarPopUp.ADAPTER.encodeWithTag(protoWriter, 2, calendarDropDownStrip.getCalendar_popup());
        }
        if (calendarDropDownStrip.getTooltip() != null) {
            ToolTip.ADAPTER.encodeWithTag(protoWriter, 3, calendarDropDownStrip.getTooltip());
        }
        protoWriter.writeBytes(calendarDropDownStrip.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CalendarDropDownStrip calendarDropDownStrip = (CalendarDropDownStrip) obj;
        int iE = calendarDropDownStrip.unknownFields().e();
        if (!Intrinsics.e(calendarDropDownStrip.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, calendarDropDownStrip.getTitle());
        }
        if (calendarDropDownStrip.getCalendar_popup() != null) {
            iE += CalendarPopUp.ADAPTER.encodedSizeWithTag(2, calendarDropDownStrip.getCalendar_popup());
        }
        return calendarDropDownStrip.getTooltip() != null ? ToolTip.ADAPTER.encodedSizeWithTag(3, calendarDropDownStrip.getTooltip()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CalendarDropDownStrip calendarDropDownStrip = (CalendarDropDownStrip) obj;
        CalendarPopUp calendar_popup = calendarDropDownStrip.getCalendar_popup();
        CalendarPopUp calendarPopUpRedact = calendar_popup != null ? CalendarPopUp.ADAPTER.redact(calendar_popup) : null;
        ToolTip tooltip = calendarDropDownStrip.getTooltip();
        return CalendarDropDownStrip.a(calendarDropDownStrip, calendarPopUpRedact, tooltip != null ? ToolTip.ADAPTER.redact(tooltip) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CalendarDropDownStrip calendarDropDownStrip = (CalendarDropDownStrip) obj;
        reverseProtoWriter.writeBytes(calendarDropDownStrip.unknownFields());
        if (calendarDropDownStrip.getTooltip() != null) {
            ToolTip.ADAPTER.encodeWithTag(reverseProtoWriter, 3, calendarDropDownStrip.getTooltip());
        }
        if (calendarDropDownStrip.getCalendar_popup() != null) {
            CalendarPopUp.ADAPTER.encodeWithTag(reverseProtoWriter, 2, calendarDropDownStrip.getCalendar_popup());
        }
        if (Intrinsics.e(calendarDropDownStrip.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, calendarDropDownStrip.getTitle());
    }
}
