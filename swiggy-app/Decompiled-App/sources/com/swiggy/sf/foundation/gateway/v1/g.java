package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DownstreamDebugResponse(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DownstreamDebugResponse downstreamDebugResponse = (DownstreamDebugResponse) obj;
        if (!Intrinsics.e(downstreamDebugResponse.getDown_stream(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, downstreamDebugResponse.getDown_stream());
        }
        if (!Intrinsics.e(downstreamDebugResponse.getDownstream_response(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, downstreamDebugResponse.getDownstream_response());
        }
        if (!Intrinsics.e(downstreamDebugResponse.getDownstream_err(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, downstreamDebugResponse.getDownstream_err());
        }
        if (!Intrinsics.e(downstreamDebugResponse.getDown_stream_req(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, downstreamDebugResponse.getDown_stream_req());
        }
        protoWriter.writeBytes(downstreamDebugResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DownstreamDebugResponse downstreamDebugResponse = (DownstreamDebugResponse) obj;
        int iE = downstreamDebugResponse.unknownFields().e();
        if (!Intrinsics.e(downstreamDebugResponse.getDown_stream(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, downstreamDebugResponse.getDown_stream());
        }
        if (!Intrinsics.e(downstreamDebugResponse.getDownstream_response(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, downstreamDebugResponse.getDownstream_response());
        }
        if (!Intrinsics.e(downstreamDebugResponse.getDownstream_err(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, downstreamDebugResponse.getDownstream_err());
        }
        return !Intrinsics.e(downstreamDebugResponse.getDown_stream_req(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, downstreamDebugResponse.getDown_stream_req()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DownstreamDebugResponse.a((DownstreamDebugResponse) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DownstreamDebugResponse downstreamDebugResponse = (DownstreamDebugResponse) obj;
        reverseProtoWriter.writeBytes(downstreamDebugResponse.unknownFields());
        if (!Intrinsics.e(downstreamDebugResponse.getDown_stream_req(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, downstreamDebugResponse.getDown_stream_req());
        }
        if (!Intrinsics.e(downstreamDebugResponse.getDownstream_err(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, downstreamDebugResponse.getDownstream_err());
        }
        if (!Intrinsics.e(downstreamDebugResponse.getDownstream_response(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, downstreamDebugResponse.getDownstream_response());
        }
        if (Intrinsics.e(downstreamDebugResponse.getDown_stream(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, downstreamDebugResponse.getDown_stream());
    }
}
