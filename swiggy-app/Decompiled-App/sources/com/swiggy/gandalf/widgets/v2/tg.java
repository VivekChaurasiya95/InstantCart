package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class tg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        boolean zBooleanValue = false;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderItemGroup.OrderItem(strDecode, strDecode3, strDecode2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderItemGroup.OrderItem orderItem = (OrderItemGroup.OrderItem) obj;
        if (!Intrinsics.e(orderItem.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, orderItem.getIcon_id());
        }
        if (!Intrinsics.e(orderItem.getItem_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, orderItem.getItem_text());
        }
        if (!Intrinsics.e(orderItem.getPrice_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, orderItem.getPrice_text());
        }
        if (orderItem.getStrike_through()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(orderItem.getStrike_through()));
        }
        protoWriter.writeBytes(orderItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderItemGroup.OrderItem orderItem = (OrderItemGroup.OrderItem) obj;
        int iE = orderItem.unknownFields().e();
        if (!Intrinsics.e(orderItem.getIcon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, orderItem.getIcon_id());
        }
        if (!Intrinsics.e(orderItem.getItem_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, orderItem.getItem_text());
        }
        if (!Intrinsics.e(orderItem.getPrice_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, orderItem.getPrice_text());
        }
        return orderItem.getStrike_through() ? ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(orderItem.getStrike_through())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OrderItemGroup.OrderItem.a((OrderItemGroup.OrderItem) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderItemGroup.OrderItem orderItem = (OrderItemGroup.OrderItem) obj;
        reverseProtoWriter.writeBytes(orderItem.unknownFields());
        if (orderItem.getStrike_through()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(orderItem.getStrike_through()));
        }
        if (!Intrinsics.e(orderItem.getPrice_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, orderItem.getPrice_text());
        }
        if (!Intrinsics.e(orderItem.getItem_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, orderItem.getItem_text());
        }
        if (Intrinsics.e(orderItem.getIcon_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, orderItem.getIcon_id());
    }
}
