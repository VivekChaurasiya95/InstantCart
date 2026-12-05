package com.swiggy.sand.frequency.frequencyservice.v1;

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
public final class d extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UpdateCounterRequest(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(EntityCounterInfo.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UpdateCounterRequest updateCounterRequest = (UpdateCounterRequest) obj;
        if (!Intrinsics.e(updateCounterRequest.getSwuid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, updateCounterRequest.getSwuid());
        }
        EntityCounterInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, updateCounterRequest.getEntity_counters());
        protoWriter.writeBytes(updateCounterRequest.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UpdateCounterRequest updateCounterRequest = (UpdateCounterRequest) obj;
        int iE = updateCounterRequest.unknownFields().e();
        if (!Intrinsics.e(updateCounterRequest.getSwuid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, updateCounterRequest.getSwuid());
        }
        return EntityCounterInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, updateCounterRequest.getEntity_counters()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        UpdateCounterRequest updateCounterRequest = (UpdateCounterRequest) obj;
        return UpdateCounterRequest.a(updateCounterRequest, Internal.m256redactElements(updateCounterRequest.getEntity_counters(), EntityCounterInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UpdateCounterRequest updateCounterRequest = (UpdateCounterRequest) obj;
        reverseProtoWriter.writeBytes(updateCounterRequest.unknownFields());
        EntityCounterInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, updateCounterRequest.getEntity_counters());
        if (Intrinsics.e(updateCounterRequest.getSwuid(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, updateCounterRequest.getSwuid());
    }
}
