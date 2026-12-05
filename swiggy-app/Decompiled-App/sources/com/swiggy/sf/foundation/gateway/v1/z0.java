package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackableOrder(strDecode, iIntValue, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackableOrder trackableOrder = (TrackableOrder) obj;
        if (!Intrinsics.e(trackableOrder.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, trackableOrder.getOrder_id());
        }
        if (trackableOrder.getTrackable() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(trackableOrder.getTrackable()));
        }
        if (!Intrinsics.e(trackableOrder.getOrder_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, trackableOrder.getOrder_type());
        }
        protoWriter.writeBytes(trackableOrder.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackableOrder trackableOrder = (TrackableOrder) obj;
        int iE = trackableOrder.unknownFields().e();
        if (!Intrinsics.e(trackableOrder.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, trackableOrder.getOrder_id());
        }
        if (trackableOrder.getTrackable() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(trackableOrder.getTrackable()));
        }
        return !Intrinsics.e(trackableOrder.getOrder_type(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, trackableOrder.getOrder_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TrackableOrder.a((TrackableOrder) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackableOrder trackableOrder = (TrackableOrder) obj;
        reverseProtoWriter.writeBytes(trackableOrder.unknownFields());
        if (!Intrinsics.e(trackableOrder.getOrder_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, trackableOrder.getOrder_type());
        }
        if (trackableOrder.getTrackable() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(trackableOrder.getTrackable()));
        }
        if (Intrinsics.e(trackableOrder.getOrder_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, trackableOrder.getOrder_id());
    }
}
