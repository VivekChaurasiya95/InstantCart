package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BookingSlots.SlotList(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(BookingSlots.Slot.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BookingSlots.SlotList slotList = (BookingSlots.SlotList) obj;
        BookingSlots.Slot.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, slotList.getSlots());
        protoWriter.writeBytes(slotList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BookingSlots.SlotList slotList = (BookingSlots.SlotList) obj;
        return BookingSlots.Slot.ADAPTER.asRepeated().encodedSizeWithTag(1, slotList.getSlots()) + slotList.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new BookingSlots.SlotList(Internal.m256redactElements(((BookingSlots.SlotList) obj).getSlots(), BookingSlots.Slot.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BookingSlots.SlotList slotList = (BookingSlots.SlotList) obj;
        reverseProtoWriter.writeBytes(slotList.unknownFields());
        BookingSlots.Slot.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, slotList.getSlots());
    }
}
