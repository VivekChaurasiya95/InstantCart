package com.swiggy.sharedgateway.time.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import j$.time.Instant;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        long jBeginMessage = protoReader.beginMessage();
        Instant instantDecode = null;
        Instant instantDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TimeRange(instantDecode, instantDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                instantDecode = ProtoAdapter.INSTANT.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                instantDecode2 = ProtoAdapter.INSTANT.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TimeRange timeRange = (TimeRange) obj;
        protoWriter.getClass();
        timeRange.getClass();
        if (timeRange.getStart_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 1, timeRange.getStart_time());
        }
        if (timeRange.getEnd_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 2, timeRange.getEnd_time());
        }
        protoWriter.writeBytes(timeRange.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TimeRange timeRange = (TimeRange) obj;
        timeRange.getClass();
        int iE = timeRange.unknownFields().e();
        if (timeRange.getStart_time() != null) {
            iE += ProtoAdapter.INSTANT.encodedSizeWithTag(1, timeRange.getStart_time());
        }
        return timeRange.getEnd_time() != null ? ProtoAdapter.INSTANT.encodedSizeWithTag(2, timeRange.getEnd_time()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TimeRange timeRange = (TimeRange) obj;
        timeRange.getClass();
        Instant start_time = timeRange.getStart_time();
        Instant instantRedact = start_time != null ? ProtoAdapter.INSTANT.redact(start_time) : null;
        Instant end_time = timeRange.getEnd_time();
        Instant instantRedact2 = end_time != null ? ProtoAdapter.INSTANT.redact(end_time) : null;
        ByteString byteString = ByteString.f88811d;
        byteString.getClass();
        return new TimeRange(instantRedact, instantRedact2, byteString);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TimeRange timeRange = (TimeRange) obj;
        reverseProtoWriter.getClass();
        timeRange.getClass();
        reverseProtoWriter.writeBytes(timeRange.unknownFields());
        if (timeRange.getEnd_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 2, timeRange.getEnd_time());
        }
        if (timeRange.getStart_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 1, timeRange.getStart_time());
        }
    }
}
