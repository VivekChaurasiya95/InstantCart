package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ak extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Style styleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReminderNudgeWidgetListWithStyle(arrayList, styleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ReminderNudgeWidget.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                styleDecode = Style.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReminderNudgeWidgetListWithStyle reminderNudgeWidgetListWithStyle = (ReminderNudgeWidgetListWithStyle) obj;
        ReminderNudgeWidget.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, reminderNudgeWidgetListWithStyle.getUpcoming_bookings());
        if (reminderNudgeWidgetListWithStyle.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 2, reminderNudgeWidgetListWithStyle.getStyle());
        }
        protoWriter.writeBytes(reminderNudgeWidgetListWithStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReminderNudgeWidgetListWithStyle reminderNudgeWidgetListWithStyle = (ReminderNudgeWidgetListWithStyle) obj;
        int iEncodedSizeWithTag = ReminderNudgeWidget.ADAPTER.asRepeated().encodedSizeWithTag(1, reminderNudgeWidgetListWithStyle.getUpcoming_bookings()) + reminderNudgeWidgetListWithStyle.unknownFields().e();
        return reminderNudgeWidgetListWithStyle.getStyle() != null ? Style.ADAPTER.encodedSizeWithTag(2, reminderNudgeWidgetListWithStyle.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReminderNudgeWidgetListWithStyle reminderNudgeWidgetListWithStyle = (ReminderNudgeWidgetListWithStyle) obj;
        List listM256redactElements = Internal.m256redactElements(reminderNudgeWidgetListWithStyle.getUpcoming_bookings(), ReminderNudgeWidget.ADAPTER);
        Style style = reminderNudgeWidgetListWithStyle.getStyle();
        return new ReminderNudgeWidgetListWithStyle(listM256redactElements, style != null ? Style.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReminderNudgeWidgetListWithStyle reminderNudgeWidgetListWithStyle = (ReminderNudgeWidgetListWithStyle) obj;
        reverseProtoWriter.writeBytes(reminderNudgeWidgetListWithStyle.unknownFields());
        if (reminderNudgeWidgetListWithStyle.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 2, reminderNudgeWidgetListWithStyle.getStyle());
        }
        ReminderNudgeWidget.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, reminderNudgeWidgetListWithStyle.getUpcoming_bookings());
    }
}
