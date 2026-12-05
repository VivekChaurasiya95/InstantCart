package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        long jLongValue = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderInfo(strDecode, iIntValue, jLongValue, iIntValue2, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 4) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderInfo orderInfo = (OrderInfo) obj;
        if (!Intrinsics.e(orderInfo.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, orderInfo.getOrder_id());
        }
        if (orderInfo.getOrder_total() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(orderInfo.getOrder_total()));
        }
        if (orderInfo.getTimestamp_sec() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(orderInfo.getTimestamp_sec()));
        }
        if (orderInfo.getItem_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(orderInfo.getItem_count()));
        }
        if (!Intrinsics.e(orderInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, orderInfo.getTitle());
        }
        protoWriter.writeBytes(orderInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderInfo orderInfo = (OrderInfo) obj;
        int iE = orderInfo.unknownFields().e();
        if (!Intrinsics.e(orderInfo.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, orderInfo.getOrder_id());
        }
        if (orderInfo.getOrder_total() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(orderInfo.getOrder_total()));
        }
        if (orderInfo.getTimestamp_sec() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(orderInfo.getTimestamp_sec()));
        }
        if (orderInfo.getItem_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(orderInfo.getItem_count()));
        }
        return !Intrinsics.e(orderInfo.getTitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, orderInfo.getTitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OrderInfo.a((OrderInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderInfo orderInfo = (OrderInfo) obj;
        reverseProtoWriter.writeBytes(orderInfo.unknownFields());
        if (!Intrinsics.e(orderInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, orderInfo.getTitle());
        }
        if (orderInfo.getItem_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(orderInfo.getItem_count()));
        }
        if (orderInfo.getTimestamp_sec() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 3, Long.valueOf(orderInfo.getTimestamp_sec()));
        }
        if (orderInfo.getOrder_total() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(orderInfo.getOrder_total()));
        }
        if (Intrinsics.e(orderInfo.getOrder_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, orderInfo.getOrder_id());
    }
}
