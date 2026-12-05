package com.swiggy.dinersone.deals.v1;

import com.google.type.DayOfWeek;
import com.google.type.TimeOfDay;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        DayOfWeek dayOfWeekDecode = DayOfWeek.DAY_OF_WEEK_UNSPECIFIED;
        long jBeginMessage = protoReader.beginMessage();
        TimeOfDay timeOfDayDecode = null;
        TimeOfDay timeOfDayDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TimeSlot(dayOfWeekDecode, timeOfDayDecode, timeOfDayDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    dayOfWeekDecode = DayOfWeek.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                timeOfDayDecode = TimeOfDay.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                timeOfDayDecode2 = TimeOfDay.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TimeSlot timeSlot = (TimeSlot) obj;
        if (timeSlot.getDay_of_week() != DayOfWeek.DAY_OF_WEEK_UNSPECIFIED) {
            DayOfWeek.ADAPTER.encodeWithTag(protoWriter, 1, timeSlot.getDay_of_week());
        }
        if (timeSlot.getStart_time() != null) {
            TimeOfDay.ADAPTER.encodeWithTag(protoWriter, 2, timeSlot.getStart_time());
        }
        if (timeSlot.getEnd_time() != null) {
            TimeOfDay.ADAPTER.encodeWithTag(protoWriter, 3, timeSlot.getEnd_time());
        }
        protoWriter.writeBytes(timeSlot.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TimeSlot timeSlot = (TimeSlot) obj;
        int iE = timeSlot.unknownFields().e();
        if (timeSlot.getDay_of_week() != DayOfWeek.DAY_OF_WEEK_UNSPECIFIED) {
            iE += DayOfWeek.ADAPTER.encodedSizeWithTag(1, timeSlot.getDay_of_week());
        }
        if (timeSlot.getStart_time() != null) {
            iE += TimeOfDay.ADAPTER.encodedSizeWithTag(2, timeSlot.getStart_time());
        }
        return timeSlot.getEnd_time() != null ? TimeOfDay.ADAPTER.encodedSizeWithTag(3, timeSlot.getEnd_time()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TimeSlot timeSlot = (TimeSlot) obj;
        TimeOfDay start_time = timeSlot.getStart_time();
        TimeOfDay timeOfDayRedact = start_time != null ? TimeOfDay.ADAPTER.redact(start_time) : null;
        TimeOfDay end_time = timeSlot.getEnd_time();
        return TimeSlot.a(timeSlot, timeOfDayRedact, end_time != null ? TimeOfDay.ADAPTER.redact(end_time) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TimeSlot timeSlot = (TimeSlot) obj;
        reverseProtoWriter.writeBytes(timeSlot.unknownFields());
        if (timeSlot.getEnd_time() != null) {
            TimeOfDay.ADAPTER.encodeWithTag(reverseProtoWriter, 3, timeSlot.getEnd_time());
        }
        if (timeSlot.getStart_time() != null) {
            TimeOfDay.ADAPTER.encodeWithTag(reverseProtoWriter, 2, timeSlot.getStart_time());
        }
        if (timeSlot.getDay_of_week() != DayOfWeek.DAY_OF_WEEK_UNSPECIFIED) {
            DayOfWeek.ADAPTER.encodeWithTag(reverseProtoWriter, 1, timeSlot.getDay_of_week());
        }
    }
}
