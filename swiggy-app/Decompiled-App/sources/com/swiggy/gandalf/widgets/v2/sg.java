package com.swiggy.gandalf.widgets.v2;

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
public final class sg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderItemGroup(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    arrayList.add(OrderItemGroup.OrderItem.ADAPTER.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderItemGroup orderItemGroup = (OrderItemGroup) obj;
        if (!Intrinsics.e(orderItemGroup.getLeft_title_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, orderItemGroup.getLeft_title_text());
        }
        if (!Intrinsics.e(orderItemGroup.getLeft_title_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, orderItemGroup.getLeft_title_colour());
        }
        if (!Intrinsics.e(orderItemGroup.getRight_title_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, orderItemGroup.getRight_title_text());
        }
        if (!Intrinsics.e(orderItemGroup.getRight_title_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, orderItemGroup.getRight_title_colour());
        }
        if (!Intrinsics.e(orderItemGroup.getSub_title_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, orderItemGroup.getSub_title_text());
        }
        if (!Intrinsics.e(orderItemGroup.getSub_title_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, orderItemGroup.getSub_title_colour());
        }
        OrderItemGroup.OrderItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, orderItemGroup.getItems());
        protoWriter.writeBytes(orderItemGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderItemGroup orderItemGroup = (OrderItemGroup) obj;
        int iE = orderItemGroup.unknownFields().e();
        if (!Intrinsics.e(orderItemGroup.getLeft_title_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, orderItemGroup.getLeft_title_text());
        }
        if (!Intrinsics.e(orderItemGroup.getLeft_title_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, orderItemGroup.getLeft_title_colour());
        }
        if (!Intrinsics.e(orderItemGroup.getRight_title_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, orderItemGroup.getRight_title_text());
        }
        if (!Intrinsics.e(orderItemGroup.getRight_title_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, orderItemGroup.getRight_title_colour());
        }
        if (!Intrinsics.e(orderItemGroup.getSub_title_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, orderItemGroup.getSub_title_text());
        }
        if (!Intrinsics.e(orderItemGroup.getSub_title_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, orderItemGroup.getSub_title_colour());
        }
        return OrderItemGroup.OrderItem.ADAPTER.asRepeated().encodedSizeWithTag(7, orderItemGroup.getItems()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderItemGroup orderItemGroup = (OrderItemGroup) obj;
        return OrderItemGroup.a(orderItemGroup, Internal.m256redactElements(orderItemGroup.getItems(), OrderItemGroup.OrderItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderItemGroup orderItemGroup = (OrderItemGroup) obj;
        reverseProtoWriter.writeBytes(orderItemGroup.unknownFields());
        OrderItemGroup.OrderItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, orderItemGroup.getItems());
        if (!Intrinsics.e(orderItemGroup.getSub_title_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, orderItemGroup.getSub_title_colour());
        }
        if (!Intrinsics.e(orderItemGroup.getSub_title_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, orderItemGroup.getSub_title_text());
        }
        if (!Intrinsics.e(orderItemGroup.getRight_title_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, orderItemGroup.getRight_title_colour());
        }
        if (!Intrinsics.e(orderItemGroup.getRight_title_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, orderItemGroup.getRight_title_text());
        }
        if (!Intrinsics.e(orderItemGroup.getLeft_title_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, orderItemGroup.getLeft_title_colour());
        }
        if (Intrinsics.e(orderItemGroup.getLeft_title_text(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, orderItemGroup.getLeft_title_text());
    }
}
