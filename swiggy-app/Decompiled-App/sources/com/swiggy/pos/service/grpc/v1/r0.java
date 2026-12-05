package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        TrackOrderV3 trackOrderV3Decode = null;
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackServiceResponseV3(jLongValue, strDecode, trackOrderV3Decode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                trackOrderV3Decode = TrackOrderV3.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackServiceResponseV3 trackServiceResponseV3 = (TrackServiceResponseV3) obj;
        if (trackServiceResponseV3.getStatus_code() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(trackServiceResponseV3.getStatus_code()));
        }
        if (!Intrinsics.e(trackServiceResponseV3.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, trackServiceResponseV3.getStatus_message());
        }
        if (trackServiceResponseV3.getInfo() != null) {
            TrackOrderV3.ADAPTER.encodeWithTag(protoWriter, 3, trackServiceResponseV3.getInfo());
        }
        protoWriter.writeBytes(trackServiceResponseV3.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackServiceResponseV3 trackServiceResponseV3 = (TrackServiceResponseV3) obj;
        int iE = trackServiceResponseV3.unknownFields().e();
        if (trackServiceResponseV3.getStatus_code() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(trackServiceResponseV3.getStatus_code()));
        }
        if (!Intrinsics.e(trackServiceResponseV3.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, trackServiceResponseV3.getStatus_message());
        }
        return trackServiceResponseV3.getInfo() != null ? TrackOrderV3.ADAPTER.encodedSizeWithTag(3, trackServiceResponseV3.getInfo()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TrackServiceResponseV3 trackServiceResponseV3 = (TrackServiceResponseV3) obj;
        TrackOrderV3 info = trackServiceResponseV3.getInfo();
        return TrackServiceResponseV3.copy$default(trackServiceResponseV3, 0L, null, info != null ? TrackOrderV3.ADAPTER.redact(info) : null, ByteString.f88811d, 3, null);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackServiceResponseV3 trackServiceResponseV3 = (TrackServiceResponseV3) obj;
        reverseProtoWriter.writeBytes(trackServiceResponseV3.unknownFields());
        if (trackServiceResponseV3.getInfo() != null) {
            TrackOrderV3.ADAPTER.encodeWithTag(reverseProtoWriter, 3, trackServiceResponseV3.getInfo());
        }
        if (!Intrinsics.e(trackServiceResponseV3.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, trackServiceResponseV3.getStatus_message());
        }
        if (trackServiceResponseV3.getStatus_code() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(trackServiceResponseV3.getStatus_code()));
        }
    }
}
