package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import j$.time.Duration;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Duration durationDecode = null;
        Duration durationDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PollingIntervals(durationDecode, durationDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                durationDecode = ProtoAdapter.DURATION.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                durationDecode2 = ProtoAdapter.DURATION.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PollingIntervals pollingIntervals = (PollingIntervals) obj;
        if (pollingIntervals.getTrack_order_duration() != null) {
            ProtoAdapter.DURATION.encodeWithTag(protoWriter, 1, pollingIntervals.getTrack_order_duration());
        }
        if (pollingIntervals.getTrack_de_duration() != null) {
            ProtoAdapter.DURATION.encodeWithTag(protoWriter, 2, pollingIntervals.getTrack_de_duration());
        }
        protoWriter.writeBytes(pollingIntervals.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PollingIntervals pollingIntervals = (PollingIntervals) obj;
        int iE = pollingIntervals.unknownFields().e();
        if (pollingIntervals.getTrack_order_duration() != null) {
            iE += ProtoAdapter.DURATION.encodedSizeWithTag(1, pollingIntervals.getTrack_order_duration());
        }
        return pollingIntervals.getTrack_de_duration() != null ? ProtoAdapter.DURATION.encodedSizeWithTag(2, pollingIntervals.getTrack_de_duration()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PollingIntervals pollingIntervals = (PollingIntervals) obj;
        Duration track_order_duration = pollingIntervals.getTrack_order_duration();
        Duration durationRedact = track_order_duration != null ? ProtoAdapter.DURATION.redact(track_order_duration) : null;
        Duration track_de_duration = pollingIntervals.getTrack_de_duration();
        return new PollingIntervals(durationRedact, track_de_duration != null ? ProtoAdapter.DURATION.redact(track_de_duration) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PollingIntervals pollingIntervals = (PollingIntervals) obj;
        reverseProtoWriter.writeBytes(pollingIntervals.unknownFields());
        if (pollingIntervals.getTrack_de_duration() != null) {
            ProtoAdapter.DURATION.encodeWithTag(reverseProtoWriter, 2, pollingIntervals.getTrack_de_duration());
        }
        if (pollingIntervals.getTrack_order_duration() != null) {
            ProtoAdapter.DURATION.encodeWithTag(reverseProtoWriter, 1, pollingIntervals.getTrack_order_duration());
        }
    }
}
