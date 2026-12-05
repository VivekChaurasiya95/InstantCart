package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        LastActiveOrder lastActiveOrderDecode = null;
        LastCompletedOrder lastCompletedOrderDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DashLaunchInfo(lastActiveOrderDecode, lastCompletedOrderDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                lastActiveOrderDecode = LastActiveOrder.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                lastCompletedOrderDecode = LastCompletedOrder.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(LastCompletedOrderForFeedback.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DashLaunchInfo dashLaunchInfo = (DashLaunchInfo) obj;
        if (dashLaunchInfo.getLast_active_order() != null) {
            LastActiveOrder.ADAPTER.encodeWithTag(protoWriter, 1, dashLaunchInfo.getLast_active_order());
        }
        if (dashLaunchInfo.getLast_completed_order() != null) {
            LastCompletedOrder.ADAPTER.encodeWithTag(protoWriter, 2, dashLaunchInfo.getLast_completed_order());
        }
        LastCompletedOrderForFeedback.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, dashLaunchInfo.getLast_completed_orders_v2());
        protoWriter.writeBytes(dashLaunchInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DashLaunchInfo dashLaunchInfo = (DashLaunchInfo) obj;
        int iE = dashLaunchInfo.unknownFields().e();
        if (dashLaunchInfo.getLast_active_order() != null) {
            iE += LastActiveOrder.ADAPTER.encodedSizeWithTag(1, dashLaunchInfo.getLast_active_order());
        }
        if (dashLaunchInfo.getLast_completed_order() != null) {
            iE += LastCompletedOrder.ADAPTER.encodedSizeWithTag(2, dashLaunchInfo.getLast_completed_order());
        }
        return LastCompletedOrderForFeedback.ADAPTER.asRepeated().encodedSizeWithTag(3, dashLaunchInfo.getLast_completed_orders_v2()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DashLaunchInfo dashLaunchInfo = (DashLaunchInfo) obj;
        LastActiveOrder last_active_order = dashLaunchInfo.getLast_active_order();
        LastActiveOrder lastActiveOrderRedact = last_active_order != null ? LastActiveOrder.ADAPTER.redact(last_active_order) : null;
        LastCompletedOrder last_completed_order = dashLaunchInfo.getLast_completed_order();
        return new DashLaunchInfo(lastActiveOrderRedact, last_completed_order != null ? LastCompletedOrder.ADAPTER.redact(last_completed_order) : null, Internal.m256redactElements(dashLaunchInfo.getLast_completed_orders_v2(), LastCompletedOrderForFeedback.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DashLaunchInfo dashLaunchInfo = (DashLaunchInfo) obj;
        reverseProtoWriter.writeBytes(dashLaunchInfo.unknownFields());
        LastCompletedOrderForFeedback.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, dashLaunchInfo.getLast_completed_orders_v2());
        if (dashLaunchInfo.getLast_completed_order() != null) {
            LastCompletedOrder.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dashLaunchInfo.getLast_completed_order());
        }
        if (dashLaunchInfo.getLast_active_order() != null) {
            LastActiveOrder.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dashLaunchInfo.getLast_active_order());
        }
    }
}
