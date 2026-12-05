package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class aj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        BusinessLine businessLineDecode = BusinessLine.BUSINESS_LINE_INVALID.INSTANCE;
        OrderStatus.ORDER_STATUS_INVALID order_status_invalid = OrderStatus.ORDER_STATUS_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        boolean zBooleanValue = false;
        OrderStatus orderStatusDecode = order_status_invalid;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ProductShipment(strDecode3, strDecode, businessLineDecode, orderStatusDecode, arrayList, zBooleanValue, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    try {
                        businessLineDecode = BusinessLine.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 4:
                    try {
                        orderStatusDecode = OrderStatus.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                    break;
                case 5:
                    arrayList.add(OrderItem.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ProductShipment productShipment = (ProductShipment) obj;
        if (!Intrinsics.e(productShipment.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, productShipment.getOrder_id());
        }
        if (!Intrinsics.e(productShipment.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, productShipment.getTitle());
        }
        if (!Intrinsics.e(productShipment.getBusiness_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            BusinessLine.ADAPTER.encodeWithTag(protoWriter, 3, productShipment.getBusiness_line());
        }
        if (!Intrinsics.e(productShipment.getOrder_status(), OrderStatus.ORDER_STATUS_INVALID.INSTANCE)) {
            OrderStatus.ADAPTER.encodeWithTag(protoWriter, 4, productShipment.getOrder_status());
        }
        OrderItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, productShipment.getOrder_items());
        if (productShipment.getIs_active()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(productShipment.getIs_active()));
        }
        if (!Intrinsics.e(productShipment.getSummary(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, productShipment.getSummary());
        }
        protoWriter.writeBytes(productShipment.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ProductShipment productShipment = (ProductShipment) obj;
        int iE = productShipment.unknownFields().e();
        if (!Intrinsics.e(productShipment.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, productShipment.getOrder_id());
        }
        if (!Intrinsics.e(productShipment.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, productShipment.getTitle());
        }
        if (!Intrinsics.e(productShipment.getBusiness_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            iE += BusinessLine.ADAPTER.encodedSizeWithTag(3, productShipment.getBusiness_line());
        }
        if (!Intrinsics.e(productShipment.getOrder_status(), OrderStatus.ORDER_STATUS_INVALID.INSTANCE)) {
            iE += OrderStatus.ADAPTER.encodedSizeWithTag(4, productShipment.getOrder_status());
        }
        int iEncodedSizeWithTag = OrderItem.ADAPTER.asRepeated().encodedSizeWithTag(5, productShipment.getOrder_items()) + iE;
        if (productShipment.getIs_active()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(productShipment.getIs_active()));
        }
        return !Intrinsics.e(productShipment.getSummary(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, productShipment.getSummary()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ProductShipment productShipment = (ProductShipment) obj;
        return ProductShipment.a(productShipment, Internal.m256redactElements(productShipment.getOrder_items(), OrderItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ProductShipment productShipment = (ProductShipment) obj;
        reverseProtoWriter.writeBytes(productShipment.unknownFields());
        if (!Intrinsics.e(productShipment.getSummary(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, productShipment.getSummary());
        }
        if (productShipment.getIs_active()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(productShipment.getIs_active()));
        }
        OrderItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, productShipment.getOrder_items());
        if (!Intrinsics.e(productShipment.getOrder_status(), OrderStatus.ORDER_STATUS_INVALID.INSTANCE)) {
            OrderStatus.ADAPTER.encodeWithTag(reverseProtoWriter, 4, productShipment.getOrder_status());
        }
        if (!Intrinsics.e(productShipment.getBusiness_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            BusinessLine.ADAPTER.encodeWithTag(reverseProtoWriter, 3, productShipment.getBusiness_line());
        }
        if (!Intrinsics.e(productShipment.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, productShipment.getTitle());
        }
        if (Intrinsics.e(productShipment.getOrder_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, productShipment.getOrder_id());
    }
}
