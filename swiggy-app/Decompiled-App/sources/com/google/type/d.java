package com.google.type;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TimeOfDay(iIntValue, iIntValue2, iIntValue3, iIntValue4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TimeOfDay timeOfDay = (TimeOfDay) obj;
        if (timeOfDay.getHours() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(timeOfDay.getHours()));
        }
        if (timeOfDay.getMinutes() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(timeOfDay.getMinutes()));
        }
        if (timeOfDay.getSeconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(timeOfDay.getSeconds()));
        }
        if (timeOfDay.getNanos() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(timeOfDay.getNanos()));
        }
        protoWriter.writeBytes(timeOfDay.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TimeOfDay timeOfDay = (TimeOfDay) obj;
        int iE = timeOfDay.unknownFields().e();
        if (timeOfDay.getHours() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(timeOfDay.getHours()));
        }
        if (timeOfDay.getMinutes() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(timeOfDay.getMinutes()));
        }
        if (timeOfDay.getSeconds() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(timeOfDay.getSeconds()));
        }
        return timeOfDay.getNanos() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(timeOfDay.getNanos())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TimeOfDay.a((TimeOfDay) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TimeOfDay timeOfDay = (TimeOfDay) obj;
        reverseProtoWriter.writeBytes(timeOfDay.unknownFields());
        if (timeOfDay.getNanos() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(timeOfDay.getNanos()));
        }
        if (timeOfDay.getSeconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(timeOfDay.getSeconds()));
        }
        if (timeOfDay.getMinutes() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(timeOfDay.getMinutes()));
        }
        if (timeOfDay.getHours() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(timeOfDay.getHours()));
        }
    }
}
