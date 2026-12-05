package com.swiggy.pos.service.grpc.v1;

import com.google.type.LatLng;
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
        LatLng latLngDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BatchedDestination(latLngDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                latLngDecode = LatLng.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BatchedDestination batchedDestination = (BatchedDestination) obj;
        if (batchedDestination.getLocation() != null) {
            LatLng.ADAPTER.encodeWithTag(protoWriter, 1, batchedDestination.getLocation());
        }
        if (!Intrinsics.e(batchedDestination.getStatus(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, batchedDestination.getStatus());
        }
        protoWriter.writeBytes(batchedDestination.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BatchedDestination batchedDestination = (BatchedDestination) obj;
        int iE = batchedDestination.unknownFields().e();
        if (batchedDestination.getLocation() != null) {
            iE += LatLng.ADAPTER.encodedSizeWithTag(1, batchedDestination.getLocation());
        }
        return !Intrinsics.e(batchedDestination.getStatus(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, batchedDestination.getStatus()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BatchedDestination batchedDestination = (BatchedDestination) obj;
        LatLng location = batchedDestination.getLocation();
        return BatchedDestination.a(batchedDestination, location != null ? LatLng.ADAPTER.redact(location) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BatchedDestination batchedDestination = (BatchedDestination) obj;
        reverseProtoWriter.writeBytes(batchedDestination.unknownFields());
        if (!Intrinsics.e(batchedDestination.getStatus(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, batchedDestination.getStatus());
        }
        if (batchedDestination.getLocation() != null) {
            LatLng.ADAPTER.encodeWithTag(reverseProtoWriter, 1, batchedDestination.getLocation());
        }
    }
}
