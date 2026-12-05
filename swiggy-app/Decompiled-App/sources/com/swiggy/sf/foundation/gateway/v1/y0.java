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
public final class y0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackCroutonRequest(strDecode, arrayList, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList2.add(ReturnPollInfo.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackCroutonRequest trackCroutonRequest = (TrackCroutonRequest) obj;
        if (!Intrinsics.e(trackCroutonRequest.getBusiness_line(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, trackCroutonRequest.getBusiness_line());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, trackCroutonRequest.getOrder_ids());
        ReturnPollInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, trackCroutonRequest.getReturns());
        protoWriter.writeBytes(trackCroutonRequest.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackCroutonRequest trackCroutonRequest = (TrackCroutonRequest) obj;
        int iE = trackCroutonRequest.unknownFields().e();
        if (!Intrinsics.e(trackCroutonRequest.getBusiness_line(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, trackCroutonRequest.getBusiness_line());
        }
        return ReturnPollInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, trackCroutonRequest.getReturns()) + ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, trackCroutonRequest.getOrder_ids()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TrackCroutonRequest trackCroutonRequest = (TrackCroutonRequest) obj;
        return TrackCroutonRequest.a(trackCroutonRequest, Internal.m256redactElements(trackCroutonRequest.getReturns(), ReturnPollInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackCroutonRequest trackCroutonRequest = (TrackCroutonRequest) obj;
        reverseProtoWriter.writeBytes(trackCroutonRequest.unknownFields());
        ReturnPollInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, trackCroutonRequest.getReturns());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, trackCroutonRequest.getOrder_ids());
        if (Intrinsics.e(trackCroutonRequest.getBusiness_line(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, trackCroutonRequest.getBusiness_line());
    }
}
