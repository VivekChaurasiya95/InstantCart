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
public final class o extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LastCompletedOrder(strDecode, strDecode2, strDecode3, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                arrayList.add(RatingDispositions.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LastCompletedOrder lastCompletedOrder = (LastCompletedOrder) obj;
        if (!Intrinsics.e(lastCompletedOrder.getOrder_job_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, lastCompletedOrder.getOrder_job_id());
        }
        if (!Intrinsics.e(lastCompletedOrder.getFeedback_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, lastCompletedOrder.getFeedback_title());
        }
        if (!Intrinsics.e(lastCompletedOrder.getFeedback_sub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, lastCompletedOrder.getFeedback_sub_title());
        }
        RatingDispositions.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, lastCompletedOrder.getRating_dispositions());
        protoWriter.writeBytes(lastCompletedOrder.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LastCompletedOrder lastCompletedOrder = (LastCompletedOrder) obj;
        int iE = lastCompletedOrder.unknownFields().e();
        if (!Intrinsics.e(lastCompletedOrder.getOrder_job_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, lastCompletedOrder.getOrder_job_id());
        }
        if (!Intrinsics.e(lastCompletedOrder.getFeedback_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, lastCompletedOrder.getFeedback_title());
        }
        if (!Intrinsics.e(lastCompletedOrder.getFeedback_sub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, lastCompletedOrder.getFeedback_sub_title());
        }
        return RatingDispositions.ADAPTER.asRepeated().encodedSizeWithTag(4, lastCompletedOrder.getRating_dispositions()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LastCompletedOrder lastCompletedOrder = (LastCompletedOrder) obj;
        return LastCompletedOrder.a(lastCompletedOrder, Internal.m256redactElements(lastCompletedOrder.getRating_dispositions(), RatingDispositions.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LastCompletedOrder lastCompletedOrder = (LastCompletedOrder) obj;
        reverseProtoWriter.writeBytes(lastCompletedOrder.unknownFields());
        RatingDispositions.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, lastCompletedOrder.getRating_dispositions());
        if (!Intrinsics.e(lastCompletedOrder.getFeedback_sub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, lastCompletedOrder.getFeedback_sub_title());
        }
        if (!Intrinsics.e(lastCompletedOrder.getFeedback_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, lastCompletedOrder.getFeedback_title());
        }
        if (Intrinsics.e(lastCompletedOrder.getOrder_job_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, lastCompletedOrder.getOrder_job_id());
    }
}
