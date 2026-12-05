package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        TimeSlot timeSlotDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PreOrderSlot(jLongValue, timeSlotDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                timeSlotDecode = TimeSlot.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PreOrderSlot preOrderSlot = (PreOrderSlot) obj;
        if (preOrderSlot.getDate() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(preOrderSlot.getDate()));
        }
        if (preOrderSlot.getTime_slot() != null) {
            TimeSlot.ADAPTER.encodeWithTag(protoWriter, 2, preOrderSlot.getTime_slot());
        }
        protoWriter.writeBytes(preOrderSlot.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PreOrderSlot preOrderSlot = (PreOrderSlot) obj;
        int iE = preOrderSlot.unknownFields().e();
        if (preOrderSlot.getDate() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(preOrderSlot.getDate()));
        }
        return preOrderSlot.getTime_slot() != null ? TimeSlot.ADAPTER.encodedSizeWithTag(2, preOrderSlot.getTime_slot()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PreOrderSlot preOrderSlot = (PreOrderSlot) obj;
        TimeSlot time_slot = preOrderSlot.getTime_slot();
        return PreOrderSlot.a(preOrderSlot, time_slot != null ? TimeSlot.ADAPTER.redact(time_slot) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PreOrderSlot preOrderSlot = (PreOrderSlot) obj;
        reverseProtoWriter.writeBytes(preOrderSlot.unknownFields());
        if (preOrderSlot.getTime_slot() != null) {
            TimeSlot.ADAPTER.encodeWithTag(reverseProtoWriter, 2, preOrderSlot.getTime_slot());
        }
        if (preOrderSlot.getDate() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(preOrderSlot.getDate()));
        }
    }
}
