package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        BookingDetails bookingDetailsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReminderNudgeWidget.Analytics(strDecode, bookingDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                bookingDetailsDecode = BookingDetails.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReminderNudgeWidget.Analytics analytics = (ReminderNudgeWidget.Analytics) obj;
        if (!Intrinsics.e(analytics.getBusiness_line(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, analytics.getBusiness_line());
        }
        if (analytics.getBooking_details() != null) {
            BookingDetails.ADAPTER.encodeWithTag(protoWriter, 2, analytics.getBooking_details());
        }
        protoWriter.writeBytes(analytics.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReminderNudgeWidget.Analytics analytics = (ReminderNudgeWidget.Analytics) obj;
        int iE = analytics.unknownFields().e();
        if (!Intrinsics.e(analytics.getBusiness_line(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, analytics.getBusiness_line());
        }
        return analytics.getBooking_details() != null ? BookingDetails.ADAPTER.encodedSizeWithTag(2, analytics.getBooking_details()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReminderNudgeWidget.Analytics analytics = (ReminderNudgeWidget.Analytics) obj;
        BookingDetails booking_details = analytics.getBooking_details();
        return ReminderNudgeWidget.Analytics.a(analytics, booking_details != null ? BookingDetails.ADAPTER.redact(booking_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReminderNudgeWidget.Analytics analytics = (ReminderNudgeWidget.Analytics) obj;
        reverseProtoWriter.writeBytes(analytics.unknownFields());
        if (analytics.getBooking_details() != null) {
            BookingDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 2, analytics.getBooking_details());
        }
        if (Intrinsics.e(analytics.getBusiness_line(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, analytics.getBusiness_line());
    }
}
