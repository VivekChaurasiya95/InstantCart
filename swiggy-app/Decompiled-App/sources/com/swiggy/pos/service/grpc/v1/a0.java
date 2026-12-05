package com.swiggy.pos.service.grpc.v1;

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
        SlaMode slaModeDecode = null;
        long jLongValue = 0;
        long jLongValue2 = 0;
        long jLongValue3 = 0;
        boolean zBooleanValue = false;
        float fFloatValue = 0.0f;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderDetails(strDecode, strDecode2, jLongValue, jLongValue2, jLongValue3, zBooleanValue, slaModeDecode, fFloatValue, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 4:
                    jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 5:
                    jLongValue3 = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    slaModeDecode = SlaMode.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 9:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderDetails orderDetails = (OrderDetails) obj;
        if (!Intrinsics.e(orderDetails.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, orderDetails.getOrder_id());
        }
        if (!Intrinsics.e(orderDetails.getOrder_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, orderDetails.getOrder_type());
        }
        if (orderDetails.getOrder_total() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(orderDetails.getOrder_total()));
        }
        if (orderDetails.getOrder_items_count() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(orderDetails.getOrder_items_count()));
        }
        if (orderDetails.getOrder_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 5, Long.valueOf(orderDetails.getOrder_time()));
        }
        if (orderDetails.getIs_order_3pl()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(orderDetails.getIs_order_3pl()));
        }
        if (orderDetails.getSla_mode() != null) {
            SlaMode.ADAPTER.encodeWithTag(protoWriter, 7, orderDetails.getSla_mode());
        }
        if (!Float.valueOf(orderDetails.getPay_on_delivery_amount()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 8, Float.valueOf(orderDetails.getPay_on_delivery_amount()));
        }
        if (!Intrinsics.e(orderDetails.getCategory_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, orderDetails.getCategory_info());
        }
        protoWriter.writeBytes(orderDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderDetails orderDetails = (OrderDetails) obj;
        int iE = orderDetails.unknownFields().e();
        if (!Intrinsics.e(orderDetails.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, orderDetails.getOrder_id());
        }
        if (!Intrinsics.e(orderDetails.getOrder_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, orderDetails.getOrder_type());
        }
        if (orderDetails.getOrder_total() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(orderDetails.getOrder_total()));
        }
        if (orderDetails.getOrder_items_count() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(orderDetails.getOrder_items_count()));
        }
        if (orderDetails.getOrder_time() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(5, Long.valueOf(orderDetails.getOrder_time()));
        }
        if (orderDetails.getIs_order_3pl()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(orderDetails.getIs_order_3pl()));
        }
        if (orderDetails.getSla_mode() != null) {
            iE += SlaMode.ADAPTER.encodedSizeWithTag(7, orderDetails.getSla_mode());
        }
        if (!Float.valueOf(orderDetails.getPay_on_delivery_amount()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(8, Float.valueOf(orderDetails.getPay_on_delivery_amount()));
        }
        return !Intrinsics.e(orderDetails.getCategory_info(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, orderDetails.getCategory_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderDetails orderDetails = (OrderDetails) obj;
        SlaMode sla_mode = orderDetails.getSla_mode();
        return OrderDetails.a(orderDetails, sla_mode != null ? SlaMode.ADAPTER.redact(sla_mode) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderDetails orderDetails = (OrderDetails) obj;
        reverseProtoWriter.writeBytes(orderDetails.unknownFields());
        if (!Intrinsics.e(orderDetails.getCategory_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, orderDetails.getCategory_info());
        }
        if (!Float.valueOf(orderDetails.getPay_on_delivery_amount()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 8, Float.valueOf(orderDetails.getPay_on_delivery_amount()));
        }
        if (orderDetails.getSla_mode() != null) {
            SlaMode.ADAPTER.encodeWithTag(reverseProtoWriter, 7, orderDetails.getSla_mode());
        }
        if (orderDetails.getIs_order_3pl()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(orderDetails.getIs_order_3pl()));
        }
        if (orderDetails.getOrder_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 5, Long.valueOf(orderDetails.getOrder_time()));
        }
        if (orderDetails.getOrder_items_count() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 4, Long.valueOf(orderDetails.getOrder_items_count()));
        }
        if (orderDetails.getOrder_total() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 3, Long.valueOf(orderDetails.getOrder_total()));
        }
        if (!Intrinsics.e(orderDetails.getOrder_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, orderDetails.getOrder_type());
        }
        if (Intrinsics.e(orderDetails.getOrder_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, orderDetails.getOrder_id());
    }
}
