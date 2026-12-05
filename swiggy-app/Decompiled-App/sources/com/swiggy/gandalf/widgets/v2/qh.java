package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class qh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PeriodicFrequencyCapping(iIntValue, iIntValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PeriodicFrequencyCapping periodicFrequencyCapping = (PeriodicFrequencyCapping) obj;
        if (periodicFrequencyCapping.getFrequency() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(periodicFrequencyCapping.getFrequency()));
        }
        if (periodicFrequencyCapping.getDuration_days() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(periodicFrequencyCapping.getDuration_days()));
        }
        protoWriter.writeBytes(periodicFrequencyCapping.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PeriodicFrequencyCapping periodicFrequencyCapping = (PeriodicFrequencyCapping) obj;
        int iE = periodicFrequencyCapping.unknownFields().e();
        if (periodicFrequencyCapping.getFrequency() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(periodicFrequencyCapping.getFrequency()));
        }
        return periodicFrequencyCapping.getDuration_days() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(periodicFrequencyCapping.getDuration_days())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PeriodicFrequencyCapping.a((PeriodicFrequencyCapping) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PeriodicFrequencyCapping periodicFrequencyCapping = (PeriodicFrequencyCapping) obj;
        reverseProtoWriter.writeBytes(periodicFrequencyCapping.unknownFields());
        if (periodicFrequencyCapping.getDuration_days() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(periodicFrequencyCapping.getDuration_days()));
        }
        if (periodicFrequencyCapping.getFrequency() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(periodicFrequencyCapping.getFrequency()));
        }
    }
}
