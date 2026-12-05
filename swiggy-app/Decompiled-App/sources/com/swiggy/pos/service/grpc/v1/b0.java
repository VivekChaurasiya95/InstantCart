package com.swiggy.pos.service.grpc.v1;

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
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderStatus(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderStatus orderStatus = (OrderStatus) obj;
        if (!Intrinsics.e(orderStatus.getOrder_state(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, orderStatus.getOrder_state());
        }
        if (!Intrinsics.e(orderStatus.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, orderStatus.getIcon());
        }
        if (!Intrinsics.e(orderStatus.getHidden_state(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, orderStatus.getHidden_state());
        }
        protoWriter.writeBytes(orderStatus.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderStatus orderStatus = (OrderStatus) obj;
        int iE = orderStatus.unknownFields().e();
        if (!Intrinsics.e(orderStatus.getOrder_state(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, orderStatus.getOrder_state());
        }
        if (!Intrinsics.e(orderStatus.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, orderStatus.getIcon());
        }
        return !Intrinsics.e(orderStatus.getHidden_state(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, orderStatus.getHidden_state()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OrderStatus.a((OrderStatus) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderStatus orderStatus = (OrderStatus) obj;
        reverseProtoWriter.writeBytes(orderStatus.unknownFields());
        if (!Intrinsics.e(orderStatus.getHidden_state(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, orderStatus.getHidden_state());
        }
        if (!Intrinsics.e(orderStatus.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, orderStatus.getIcon());
        }
        if (Intrinsics.e(orderStatus.getOrder_state(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, orderStatus.getOrder_state());
    }
}
