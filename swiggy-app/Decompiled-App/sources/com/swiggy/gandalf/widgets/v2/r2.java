package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        long jLongValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CalendarDetails(jLongValue, jLongValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CalendarDetails calendarDetails = (CalendarDetails) obj;
        if (calendarDetails.getStart_date() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(calendarDetails.getStart_date()));
        }
        if (calendarDetails.getEnd_date() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(calendarDetails.getEnd_date()));
        }
        protoWriter.writeBytes(calendarDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CalendarDetails calendarDetails = (CalendarDetails) obj;
        int iE = calendarDetails.unknownFields().e();
        if (calendarDetails.getStart_date() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(calendarDetails.getStart_date()));
        }
        return calendarDetails.getEnd_date() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(calendarDetails.getEnd_date())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CalendarDetails.a((CalendarDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CalendarDetails calendarDetails = (CalendarDetails) obj;
        reverseProtoWriter.writeBytes(calendarDetails.unknownFields());
        if (calendarDetails.getEnd_date() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(calendarDetails.getEnd_date()));
        }
        if (calendarDetails.getStart_date() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(calendarDetails.getStart_date()));
        }
    }
}
