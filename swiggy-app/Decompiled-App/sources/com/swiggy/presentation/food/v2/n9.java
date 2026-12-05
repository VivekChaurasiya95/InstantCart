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
public final class n9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Recordings(arrayList, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Sequence.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList2.add(Record.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Recordings recordings = (Recordings) obj;
        Sequence.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, recordings.getSequences());
        Record.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, recordings.getRecords());
        protoWriter.writeBytes(recordings.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Recordings recordings = (Recordings) obj;
        return Record.ADAPTER.asRepeated().encodedSizeWithTag(2, recordings.getRecords()) + Sequence.ADAPTER.asRepeated().encodedSizeWithTag(1, recordings.getSequences()) + recordings.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Recordings recordings = (Recordings) obj;
        return new Recordings(Internal.m256redactElements(recordings.getSequences(), Sequence.ADAPTER), Internal.m256redactElements(recordings.getRecords(), Record.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Recordings recordings = (Recordings) obj;
        reverseProtoWriter.writeBytes(recordings.unknownFields());
        Record.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, recordings.getRecords());
        Sequence.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, recordings.getSequences());
    }
}
