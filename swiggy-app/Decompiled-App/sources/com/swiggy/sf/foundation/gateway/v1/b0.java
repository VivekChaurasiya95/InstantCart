package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderItem(strDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderItem orderItem = (OrderItem) obj;
        if (!Intrinsics.e(orderItem.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, orderItem.getName());
        }
        if (orderItem.getQuantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(orderItem.getQuantity()));
        }
        protoWriter.writeBytes(orderItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderItem orderItem = (OrderItem) obj;
        int iE = orderItem.unknownFields().e();
        if (!Intrinsics.e(orderItem.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, orderItem.getName());
        }
        return orderItem.getQuantity() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(orderItem.getQuantity())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OrderItem.a((OrderItem) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderItem orderItem = (OrderItem) obj;
        reverseProtoWriter.writeBytes(orderItem.unknownFields());
        if (orderItem.getQuantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(orderItem.getQuantity()));
        }
        if (Intrinsics.e(orderItem.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, orderItem.getName());
    }
}
