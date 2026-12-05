package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class zi extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        OrderStatus.ORDER_STATUS_INVALID order_status_invalid = OrderStatus.ORDER_STATUS_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        RefundDetails refundDetailsDecode = null;
        boolean zBooleanValue = false;
        OrderStatus orderStatusDecode = order_status_invalid;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ProductOrderDetails(strDecode5, strDecode6, strDecode, strDecode2, strDecode3, arrayList, refundDetailsDecode, arrayList2, zBooleanValue, orderStatusDecode, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 6:
                    arrayList.add(ProductShipment.ADAPTER.decode(protoReader));
                    break;
                case 7:
                    refundDetailsDecode = RefundDetails.ADAPTER.decode(protoReader);
                    continue;
                case 8:
                    arrayList2.add(PastOrderCTA.ADAPTER.decode(protoReader));
                    break;
                case 9:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                case 10:
                    try {
                        orderStatusDecode = OrderStatus.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        orderStatusDecode = orderStatusDecode;
                        strDecode = strDecode;
                        strDecode2 = strDecode2;
                    }
                    break;
                case 11:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            orderStatusDecode = orderStatusDecode;
            strDecode = strDecode;
            strDecode2 = strDecode2;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ProductOrderDetails productOrderDetails = (ProductOrderDetails) obj;
        if (!Intrinsics.e(productOrderDetails.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, productOrderDetails.getOrder_id());
        }
        if (!Intrinsics.e(productOrderDetails.getOrdered_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, productOrderDetails.getOrdered_time());
        }
        if (!Intrinsics.e(productOrderDetails.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, productOrderDetails.getTitle());
        }
        if (!Intrinsics.e(productOrderDetails.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, productOrderDetails.getSubtitle());
        }
        if (!Intrinsics.e(productOrderDetails.getTotal_amount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, productOrderDetails.getTotal_amount());
        }
        ProductShipment.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, productOrderDetails.getShipments());
        if (productOrderDetails.getRefund_details() != null) {
            RefundDetails.ADAPTER.encodeWithTag(protoWriter, 7, productOrderDetails.getRefund_details());
        }
        PastOrderCTA.ADAPTER.asRepeated().encodeWithTag(protoWriter, 8, productOrderDetails.getActions());
        if (productOrderDetails.getIs_active()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(productOrderDetails.getIs_active()));
        }
        if (!Intrinsics.e(productOrderDetails.getOrder_status(), OrderStatus.ORDER_STATUS_INVALID.INSTANCE)) {
            OrderStatus.ADAPTER.encodeWithTag(protoWriter, 10, productOrderDetails.getOrder_status());
        }
        if (!Intrinsics.e(productOrderDetails.getOffset_timestamp(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, productOrderDetails.getOffset_timestamp());
        }
        protoWriter.writeBytes(productOrderDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ProductOrderDetails productOrderDetails = (ProductOrderDetails) obj;
        int iE = productOrderDetails.unknownFields().e();
        if (!Intrinsics.e(productOrderDetails.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, productOrderDetails.getOrder_id());
        }
        if (!Intrinsics.e(productOrderDetails.getOrdered_time(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, productOrderDetails.getOrdered_time());
        }
        if (!Intrinsics.e(productOrderDetails.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, productOrderDetails.getTitle());
        }
        if (!Intrinsics.e(productOrderDetails.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, productOrderDetails.getSubtitle());
        }
        if (!Intrinsics.e(productOrderDetails.getTotal_amount(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, productOrderDetails.getTotal_amount());
        }
        int iEncodedSizeWithTag = ProductShipment.ADAPTER.asRepeated().encodedSizeWithTag(6, productOrderDetails.getShipments()) + iE;
        if (productOrderDetails.getRefund_details() != null) {
            iEncodedSizeWithTag += RefundDetails.ADAPTER.encodedSizeWithTag(7, productOrderDetails.getRefund_details());
        }
        int iEncodedSizeWithTag2 = PastOrderCTA.ADAPTER.asRepeated().encodedSizeWithTag(8, productOrderDetails.getActions()) + iEncodedSizeWithTag;
        if (productOrderDetails.getIs_active()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(productOrderDetails.getIs_active()));
        }
        if (!Intrinsics.e(productOrderDetails.getOrder_status(), OrderStatus.ORDER_STATUS_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += OrderStatus.ADAPTER.encodedSizeWithTag(10, productOrderDetails.getOrder_status());
        }
        return !Intrinsics.e(productOrderDetails.getOffset_timestamp(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(11, productOrderDetails.getOffset_timestamp()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ProductOrderDetails productOrderDetails = (ProductOrderDetails) obj;
        List listM256redactElements = Internal.m256redactElements(productOrderDetails.getShipments(), ProductShipment.ADAPTER);
        RefundDetails refund_details = productOrderDetails.getRefund_details();
        return ProductOrderDetails.a(productOrderDetails, listM256redactElements, refund_details != null ? RefundDetails.ADAPTER.redact(refund_details) : null, Internal.m256redactElements(productOrderDetails.getActions(), PastOrderCTA.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ProductOrderDetails productOrderDetails = (ProductOrderDetails) obj;
        reverseProtoWriter.writeBytes(productOrderDetails.unknownFields());
        if (!Intrinsics.e(productOrderDetails.getOffset_timestamp(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, productOrderDetails.getOffset_timestamp());
        }
        if (!Intrinsics.e(productOrderDetails.getOrder_status(), OrderStatus.ORDER_STATUS_INVALID.INSTANCE)) {
            OrderStatus.ADAPTER.encodeWithTag(reverseProtoWriter, 10, productOrderDetails.getOrder_status());
        }
        if (productOrderDetails.getIs_active()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(productOrderDetails.getIs_active()));
        }
        PastOrderCTA.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 8, productOrderDetails.getActions());
        if (productOrderDetails.getRefund_details() != null) {
            RefundDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 7, productOrderDetails.getRefund_details());
        }
        ProductShipment.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, productOrderDetails.getShipments());
        if (!Intrinsics.e(productOrderDetails.getTotal_amount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, productOrderDetails.getTotal_amount());
        }
        if (!Intrinsics.e(productOrderDetails.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, productOrderDetails.getSubtitle());
        }
        if (!Intrinsics.e(productOrderDetails.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, productOrderDetails.getTitle());
        }
        if (!Intrinsics.e(productOrderDetails.getOrdered_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, productOrderDetails.getOrdered_time());
        }
        if (Intrinsics.e(productOrderDetails.getOrder_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, productOrderDetails.getOrder_id());
    }
}
