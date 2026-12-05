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
public final class i extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FeedbackOrderResponse(arrayList, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(FeedbackOrder.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FeedbackOrderResponse feedbackOrderResponse = (FeedbackOrderResponse) obj;
        FeedbackOrder.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, feedbackOrderResponse.getOrders());
        if (feedbackOrderResponse.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(feedbackOrderResponse.getPriority()));
        }
        protoWriter.writeBytes(feedbackOrderResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FeedbackOrderResponse feedbackOrderResponse = (FeedbackOrderResponse) obj;
        int iEncodedSizeWithTag = FeedbackOrder.ADAPTER.asRepeated().encodedSizeWithTag(1, feedbackOrderResponse.getOrders()) + feedbackOrderResponse.unknownFields().e();
        return feedbackOrderResponse.getPriority() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(feedbackOrderResponse.getPriority())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FeedbackOrderResponse feedbackOrderResponse = (FeedbackOrderResponse) obj;
        return FeedbackOrderResponse.a(feedbackOrderResponse, Internal.m256redactElements(feedbackOrderResponse.getOrders(), FeedbackOrder.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FeedbackOrderResponse feedbackOrderResponse = (FeedbackOrderResponse) obj;
        reverseProtoWriter.writeBytes(feedbackOrderResponse.unknownFields());
        if (feedbackOrderResponse.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(feedbackOrderResponse.getPriority()));
        }
        FeedbackOrder.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, feedbackOrderResponse.getOrders());
    }
}
