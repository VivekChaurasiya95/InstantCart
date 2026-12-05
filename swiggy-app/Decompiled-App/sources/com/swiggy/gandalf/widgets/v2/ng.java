package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ng extends ProtoAdapter {
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 5241. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.squareup.wire.ProtoAdapter
    public final java.lang.Object decode(com.squareup.wire.ProtoReader r29) {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.gandalf.widgets.v2.ng.decode(com.squareup.wire.ProtoReader):java.lang.Object");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderDetails orderDetails = (OrderDetails) obj;
        if (!Intrinsics.e(orderDetails.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, orderDetails.getOrder_id());
        }
        if (!Intrinsics.e(orderDetails.getRestaurant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, orderDetails.getRestaurant_id());
        }
        if (!Intrinsics.e(orderDetails.getRestaurant_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, orderDetails.getRestaurant_name());
        }
        if (!Intrinsics.e(orderDetails.getRestaurant_area_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, orderDetails.getRestaurant_area_name());
        }
        if (!Intrinsics.e(orderDetails.getOrder_total(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, orderDetails.getOrder_total());
        }
        if (!Intrinsics.e(orderDetails.getOrder_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, orderDetails.getOrder_status());
        }
        if (!Intrinsics.e(orderDetails.getOrder_delivery_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, orderDetails.getOrder_delivery_status());
        }
        if (!Intrinsics.e(orderDetails.getOrder_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, orderDetails.getOrder_type());
        }
        PastOrderIconEnum order_status_icon = orderDetails.getOrder_status_icon();
        PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID past_order_icon_enum_invalid = PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID.INSTANCE;
        if (!Intrinsics.e(order_status_icon, past_order_icon_enum_invalid)) {
            PastOrderIconEnum.ADAPTER.encodeWithTag(protoWriter, 9, orderDetails.getOrder_status_icon());
        }
        if (!Intrinsics.e(orderDetails.getPrice_arrow_icon(), past_order_icon_enum_invalid)) {
            PastOrderIconEnum.ADAPTER.encodeWithTag(protoWriter, 10, orderDetails.getPrice_arrow_icon());
        }
        if (!Intrinsics.e(orderDetails.getDotted_line_icon(), past_order_icon_enum_invalid)) {
            PastOrderIconEnum.ADAPTER.encodeWithTag(protoWriter, 11, orderDetails.getDotted_line_icon());
        }
        if (!Intrinsics.e(orderDetails.getOrdered_items(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, orderDetails.getOrdered_items());
        }
        if (!Intrinsics.e(orderDetails.getOrdered_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, orderDetails.getOrdered_time());
        }
        if (orderDetails.getIs_active_order()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(orderDetails.getIs_active_order()));
        }
        PastOrderCTA.ADAPTER.asRepeated().encodeWithTag(protoWriter, 15, orderDetails.getActions());
        if (orderDetails.getFood_rating() != null) {
            RatingInfo.ADAPTER.encodeWithTag(protoWriter, 16, orderDetails.getFood_rating());
        }
        if (orderDetails.getDelivery_rating() != null) {
            RatingInfo.ADAPTER.encodeWithTag(protoWriter, 17, orderDetails.getDelivery_rating());
        }
        if (!Intrinsics.e(orderDetails.getCategory_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 18, orderDetails.getCategory_info());
        }
        Shipment.ADAPTER.asRepeated().encodeWithTag(protoWriter, 19, orderDetails.getShipments());
        if (orderDetails.getBrand_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 20, Long.valueOf(orderDetails.getBrand_id()));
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
        if (!Intrinsics.e(orderDetails.getRestaurant_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, orderDetails.getRestaurant_id());
        }
        if (!Intrinsics.e(orderDetails.getRestaurant_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, orderDetails.getRestaurant_name());
        }
        if (!Intrinsics.e(orderDetails.getRestaurant_area_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, orderDetails.getRestaurant_area_name());
        }
        if (!Intrinsics.e(orderDetails.getOrder_total(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, orderDetails.getOrder_total());
        }
        if (!Intrinsics.e(orderDetails.getOrder_status(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, orderDetails.getOrder_status());
        }
        if (!Intrinsics.e(orderDetails.getOrder_delivery_status(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, orderDetails.getOrder_delivery_status());
        }
        if (!Intrinsics.e(orderDetails.getOrder_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, orderDetails.getOrder_type());
        }
        PastOrderIconEnum order_status_icon = orderDetails.getOrder_status_icon();
        PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID past_order_icon_enum_invalid = PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID.INSTANCE;
        if (!Intrinsics.e(order_status_icon, past_order_icon_enum_invalid)) {
            iE += PastOrderIconEnum.ADAPTER.encodedSizeWithTag(9, orderDetails.getOrder_status_icon());
        }
        if (!Intrinsics.e(orderDetails.getPrice_arrow_icon(), past_order_icon_enum_invalid)) {
            iE += PastOrderIconEnum.ADAPTER.encodedSizeWithTag(10, orderDetails.getPrice_arrow_icon());
        }
        if (!Intrinsics.e(orderDetails.getDotted_line_icon(), past_order_icon_enum_invalid)) {
            iE += PastOrderIconEnum.ADAPTER.encodedSizeWithTag(11, orderDetails.getDotted_line_icon());
        }
        if (!Intrinsics.e(orderDetails.getOrdered_items(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, orderDetails.getOrdered_items());
        }
        if (!Intrinsics.e(orderDetails.getOrdered_time(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, orderDetails.getOrdered_time());
        }
        if (orderDetails.getIs_active_order()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(orderDetails.getIs_active_order()));
        }
        int iEncodedSizeWithTag = PastOrderCTA.ADAPTER.asRepeated().encodedSizeWithTag(15, orderDetails.getActions()) + iE;
        if (orderDetails.getFood_rating() != null) {
            iEncodedSizeWithTag += RatingInfo.ADAPTER.encodedSizeWithTag(16, orderDetails.getFood_rating());
        }
        if (orderDetails.getDelivery_rating() != null) {
            iEncodedSizeWithTag += RatingInfo.ADAPTER.encodedSizeWithTag(17, orderDetails.getDelivery_rating());
        }
        if (!Intrinsics.e(orderDetails.getCategory_info(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(18, orderDetails.getCategory_info());
        }
        int iEncodedSizeWithTag2 = Shipment.ADAPTER.asRepeated().encodedSizeWithTag(19, orderDetails.getShipments()) + iEncodedSizeWithTag;
        return orderDetails.getBrand_id() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(20, Long.valueOf(orderDetails.getBrand_id())) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderDetails orderDetails = (OrderDetails) obj;
        List listM256redactElements = Internal.m256redactElements(orderDetails.getActions(), PastOrderCTA.ADAPTER);
        RatingInfo food_rating = orderDetails.getFood_rating();
        RatingInfo ratingInfoRedact = food_rating != null ? RatingInfo.ADAPTER.redact(food_rating) : null;
        RatingInfo delivery_rating = orderDetails.getDelivery_rating();
        return OrderDetails.a(orderDetails, listM256redactElements, ratingInfoRedact, delivery_rating != null ? RatingInfo.ADAPTER.redact(delivery_rating) : null, Internal.m256redactElements(orderDetails.getShipments(), Shipment.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderDetails orderDetails = (OrderDetails) obj;
        reverseProtoWriter.writeBytes(orderDetails.unknownFields());
        if (orderDetails.getBrand_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 20, Long.valueOf(orderDetails.getBrand_id()));
        }
        Shipment.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 19, orderDetails.getShipments());
        if (!Intrinsics.e(orderDetails.getCategory_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, orderDetails.getCategory_info());
        }
        if (orderDetails.getDelivery_rating() != null) {
            RatingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 17, orderDetails.getDelivery_rating());
        }
        if (orderDetails.getFood_rating() != null) {
            RatingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 16, orderDetails.getFood_rating());
        }
        PastOrderCTA.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 15, orderDetails.getActions());
        if (orderDetails.getIs_active_order()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(orderDetails.getIs_active_order()));
        }
        if (!Intrinsics.e(orderDetails.getOrdered_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, orderDetails.getOrdered_time());
        }
        if (!Intrinsics.e(orderDetails.getOrdered_items(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, orderDetails.getOrdered_items());
        }
        PastOrderIconEnum dotted_line_icon = orderDetails.getDotted_line_icon();
        PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID past_order_icon_enum_invalid = PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID.INSTANCE;
        if (!Intrinsics.e(dotted_line_icon, past_order_icon_enum_invalid)) {
            PastOrderIconEnum.ADAPTER.encodeWithTag(reverseProtoWriter, 11, orderDetails.getDotted_line_icon());
        }
        if (!Intrinsics.e(orderDetails.getPrice_arrow_icon(), past_order_icon_enum_invalid)) {
            PastOrderIconEnum.ADAPTER.encodeWithTag(reverseProtoWriter, 10, orderDetails.getPrice_arrow_icon());
        }
        if (!Intrinsics.e(orderDetails.getOrder_status_icon(), past_order_icon_enum_invalid)) {
            PastOrderIconEnum.ADAPTER.encodeWithTag(reverseProtoWriter, 9, orderDetails.getOrder_status_icon());
        }
        if (!Intrinsics.e(orderDetails.getOrder_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, orderDetails.getOrder_type());
        }
        if (!Intrinsics.e(orderDetails.getOrder_delivery_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, orderDetails.getOrder_delivery_status());
        }
        if (!Intrinsics.e(orderDetails.getOrder_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, orderDetails.getOrder_status());
        }
        if (!Intrinsics.e(orderDetails.getOrder_total(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, orderDetails.getOrder_total());
        }
        if (!Intrinsics.e(orderDetails.getRestaurant_area_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, orderDetails.getRestaurant_area_name());
        }
        if (!Intrinsics.e(orderDetails.getRestaurant_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, orderDetails.getRestaurant_name());
        }
        if (!Intrinsics.e(orderDetails.getRestaurant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, orderDetails.getRestaurant_id());
        }
        if (Intrinsics.e(orderDetails.getOrder_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, orderDetails.getOrder_id());
    }
}
