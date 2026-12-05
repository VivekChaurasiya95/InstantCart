package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Track(iIntValue, arrayList, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                arrayList.add(TrackableOrder.ADAPTER.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Track track = (Track) obj;
        if (track.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(track.getPriority()));
        }
        TrackableOrder.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, track.getOrders());
        if (!Intrinsics.e(track.getReason_for_empty_response(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, track.getReason_for_empty_response());
        }
        protoWriter.writeBytes(track.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Track track = (Track) obj;
        int iE = track.unknownFields().e();
        if (track.getPriority() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(track.getPriority()));
        }
        int iEncodedSizeWithTag = TrackableOrder.ADAPTER.asRepeated().encodedSizeWithTag(2, track.getOrders()) + iE;
        return !Intrinsics.e(track.getReason_for_empty_response(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, track.getReason_for_empty_response()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Track track = (Track) obj;
        return Track.a(track, Internal.m256redactElements(track.getOrders(), TrackableOrder.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Track track = (Track) obj;
        reverseProtoWriter.writeBytes(track.unknownFields());
        if (!Intrinsics.e(track.getReason_for_empty_response(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, track.getReason_for_empty_response());
        }
        TrackableOrder.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, track.getOrders());
        if (track.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(track.getPriority()));
        }
    }
}
