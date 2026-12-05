package com.swiggy.pos.service.grpc.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b*\u0018\u0000 T2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001UB¹\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\"\u0010#J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$H\u0096\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J¿\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b/\u00100R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b5\u00106R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u00109R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010@\u001a\u0004\bA\u0010BR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010C\u001a\u0004\bD\u0010ER\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010F\u001a\u0004\bG\u0010HR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010I\u001a\u0004\bJ\u0010KR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010L\u001a\u0004\bM\u0010NR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010O\u001a\u0004\bP\u0010QR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010O\u001a\u0004\bR\u0010QR \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010O\u001a\u0004\bS\u0010Q¨\u0006V"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TrackOrderV3;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/pos/service/grpc/v1/OrderDetails;", "order_details", "Lcom/swiggy/pos/service/grpc/v1/CustomerDetails;", Destination.TYPE_CUSTOMER, "Lcom/swiggy/pos/service/grpc/v1/OutletDetails;", "outlet_details", "Lcom/swiggy/pos/service/grpc/v1/DeliveryDetails;", "delivery_details", "Lcom/swiggy/pos/service/grpc/v1/OrderStatus;", in.swiggy.android.tejas.oldapi.models.tracknew.o.ORDER_STATE_MESSAGE_KEY, "Lcom/swiggy/pos/service/grpc/v1/ETA;", "eta", "", "Lcom/swiggy/pos/service/grpc/v1/Messages;", "messages", "Lcom/swiggy/pos/service/grpc/v1/Configurations;", CLConstants.INPUT_CONFIGURATION, "Lcom/swiggy/pos/service/grpc/v1/NextBasedAction;", "next_based_actions", "Lcom/swiggy/pos/service/grpc/v1/Counter;", "counters", "Lcom/swiggy/pos/service/grpc/v1/RatingInfo;", "rating_info", "Lcom/swiggy/pos/service/grpc/v1/TippingInfo;", "tipping_info", "Lcom/swiggy/pos/service/grpc/v1/DeliveryInstructions;", "delivery_instructions", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/pos/service/grpc/v1/OrderDetails;Lcom/swiggy/pos/service/grpc/v1/CustomerDetails;Lcom/swiggy/pos/service/grpc/v1/OutletDetails;Lcom/swiggy/pos/service/grpc/v1/DeliveryDetails;Lcom/swiggy/pos/service/grpc/v1/OrderStatus;Lcom/swiggy/pos/service/grpc/v1/ETA;Ljava/util/List;Lcom/swiggy/pos/service/grpc/v1/Configurations;Ljava/util/List;Ljava/util/List;Lcom/swiggy/pos/service/grpc/v1/RatingInfo;Lcom/swiggy/pos/service/grpc/v1/TippingInfo;Lcom/swiggy/pos/service/grpc/v1/DeliveryInstructions;Lokio/ByteString;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "copy", "(Lcom/swiggy/pos/service/grpc/v1/OrderDetails;Lcom/swiggy/pos/service/grpc/v1/CustomerDetails;Lcom/swiggy/pos/service/grpc/v1/OutletDetails;Lcom/swiggy/pos/service/grpc/v1/DeliveryDetails;Lcom/swiggy/pos/service/grpc/v1/OrderStatus;Lcom/swiggy/pos/service/grpc/v1/ETA;Ljava/util/List;Lcom/swiggy/pos/service/grpc/v1/Configurations;Ljava/util/List;Ljava/util/List;Lcom/swiggy/pos/service/grpc/v1/RatingInfo;Lcom/swiggy/pos/service/grpc/v1/TippingInfo;Lcom/swiggy/pos/service/grpc/v1/DeliveryInstructions;Lokio/ByteString;)Lcom/swiggy/pos/service/grpc/v1/TrackOrderV3;", "Lcom/swiggy/pos/service/grpc/v1/OrderDetails;", "getOrder_details", "()Lcom/swiggy/pos/service/grpc/v1/OrderDetails;", "Lcom/swiggy/pos/service/grpc/v1/CustomerDetails;", "getCustomer", "()Lcom/swiggy/pos/service/grpc/v1/CustomerDetails;", "Lcom/swiggy/pos/service/grpc/v1/OutletDetails;", "getOutlet_details", "()Lcom/swiggy/pos/service/grpc/v1/OutletDetails;", "Lcom/swiggy/pos/service/grpc/v1/DeliveryDetails;", "getDelivery_details", "()Lcom/swiggy/pos/service/grpc/v1/DeliveryDetails;", "Lcom/swiggy/pos/service/grpc/v1/OrderStatus;", "getOrder_status", "()Lcom/swiggy/pos/service/grpc/v1/OrderStatus;", "Lcom/swiggy/pos/service/grpc/v1/ETA;", "getEta", "()Lcom/swiggy/pos/service/grpc/v1/ETA;", "Lcom/swiggy/pos/service/grpc/v1/Configurations;", "getConfiguration", "()Lcom/swiggy/pos/service/grpc/v1/Configurations;", "Lcom/swiggy/pos/service/grpc/v1/RatingInfo;", "getRating_info", "()Lcom/swiggy/pos/service/grpc/v1/RatingInfo;", "Lcom/swiggy/pos/service/grpc/v1/TippingInfo;", "getTipping_info", "()Lcom/swiggy/pos/service/grpc/v1/TippingInfo;", "Lcom/swiggy/pos/service/grpc/v1/DeliveryInstructions;", "getDelivery_instructions", "()Lcom/swiggy/pos/service/grpc/v1/DeliveryInstructions;", "Ljava/util/List;", "getMessages", "()Ljava/util/List;", "getNext_based_actions", "getCounters", "Companion", "com/swiggy/pos/service/grpc/v1/q0", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackOrderV3 extends Message {
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.Configurations#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Configurations configuration;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.Counter#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 9, tag = 10)
    @NotNull
    private final List<Counter> counters;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.CustomerDetails#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final CustomerDetails customer;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.DeliveryDetails#ADAPTER", jsonName = "deliveryDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final DeliveryDetails delivery_details;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.DeliveryInstructions#ADAPTER", jsonName = "deliveryInstructions", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final DeliveryInstructions delivery_instructions;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.ETA#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final ETA eta;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.Messages#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<Messages> messages;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.NextBasedAction#ADAPTER", jsonName = "nextBasedActions", label = WireField.Label.REPEATED, schemaIndex = 8, tag = 9)
    @NotNull
    private final List<NextBasedAction> next_based_actions;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.OrderDetails#ADAPTER", jsonName = PaymentConstants.ORDER_DETAILS_CAMEL, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final OrderDetails order_details;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.OrderStatus#ADAPTER", jsonName = "orderStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final OrderStatus order_status;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.OutletDetails#ADAPTER", jsonName = "outletDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final OutletDetails outlet_details;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.RatingInfo#ADAPTER", jsonName = "ratingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final RatingInfo rating_info;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.TippingInfo#ADAPTER", jsonName = "tippingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final TippingInfo tipping_info;

    @NotNull
    public static final q0 Companion = new q0();

    @NotNull
    public static final ProtoAdapter<TrackOrderV3> ADAPTER = new p0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TrackOrderV3.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.TrackOrderV3", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");

    public TrackOrderV3(OrderDetails orderDetails, CustomerDetails customerDetails, OutletDetails outletDetails, DeliveryDetails deliveryDetails, OrderStatus orderStatus, ETA eta, List list, Configurations configurations, List list2, List list3, RatingInfo ratingInfo, TippingInfo tippingInfo, DeliveryInstructions deliveryInstructions, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : orderDetails, (i2 & 2) != 0 ? null : customerDetails, (i2 & 4) != 0 ? null : outletDetails, (i2 & 8) != 0 ? null : deliveryDetails, (i2 & 16) != 0 ? null : orderStatus, (i2 & 32) != 0 ? null : eta, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? null : configurations, (i2 & 256) != 0 ? EmptyList.f87280a : list2, (i2 & 512) != 0 ? EmptyList.f87280a : list3, (i2 & 1024) != 0 ? null : ratingInfo, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : tippingInfo, (i2 & 4096) == 0 ? deliveryInstructions : null, (i2 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    @NotNull
    public final TrackOrderV3 copy(OrderDetails order_details, CustomerDetails customer, OutletDetails outlet_details, DeliveryDetails delivery_details, OrderStatus order_status, ETA eta, @NotNull List<Messages> messages, Configurations configuration, @NotNull List<NextBasedAction> next_based_actions, @NotNull List<Counter> counters, RatingInfo rating_info, TippingInfo tipping_info, DeliveryInstructions delivery_instructions, @NotNull ByteString unknownFields) {
        return new TrackOrderV3(order_details, customer, outlet_details, delivery_details, order_status, eta, messages, configuration, next_based_actions, counters, rating_info, tipping_info, delivery_instructions, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof TrackOrderV3)) {
            return false;
        }
        TrackOrderV3 trackOrderV3 = (TrackOrderV3) other;
        return Intrinsics.e(unknownFields(), trackOrderV3.unknownFields()) && Intrinsics.e(this.order_details, trackOrderV3.order_details) && Intrinsics.e(this.customer, trackOrderV3.customer) && Intrinsics.e(this.outlet_details, trackOrderV3.outlet_details) && Intrinsics.e(this.delivery_details, trackOrderV3.delivery_details) && Intrinsics.e(this.order_status, trackOrderV3.order_status) && Intrinsics.e(this.eta, trackOrderV3.eta) && Intrinsics.e(this.messages, trackOrderV3.messages) && Intrinsics.e(this.configuration, trackOrderV3.configuration) && Intrinsics.e(this.next_based_actions, trackOrderV3.next_based_actions) && Intrinsics.e(this.counters, trackOrderV3.counters) && Intrinsics.e(this.rating_info, trackOrderV3.rating_info) && Intrinsics.e(this.tipping_info, trackOrderV3.tipping_info) && Intrinsics.e(this.delivery_instructions, trackOrderV3.delivery_instructions);
    }

    public final Configurations getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final List<Counter> getCounters() {
        return this.counters;
    }

    public final CustomerDetails getCustomer() {
        return this.customer;
    }

    public final DeliveryDetails getDelivery_details() {
        return this.delivery_details;
    }

    public final DeliveryInstructions getDelivery_instructions() {
        return this.delivery_instructions;
    }

    public final ETA getEta() {
        return this.eta;
    }

    @NotNull
    public final List<Messages> getMessages() {
        return this.messages;
    }

    @NotNull
    public final List<NextBasedAction> getNext_based_actions() {
        return this.next_based_actions;
    }

    public final OrderDetails getOrder_details() {
        return this.order_details;
    }

    public final OrderStatus getOrder_status() {
        return this.order_status;
    }

    public final OutletDetails getOutlet_details() {
        return this.outlet_details;
    }

    public final RatingInfo getRating_info() {
        return this.rating_info;
    }

    public final TippingInfo getTipping_info() {
        return this.tipping_info;
    }

    public int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        OrderDetails orderDetails = this.order_details;
        int iHashCode2 = (iHashCode + (orderDetails != null ? orderDetails.hashCode() : 0)) * 37;
        CustomerDetails customerDetails = this.customer;
        int iHashCode3 = (iHashCode2 + (customerDetails != null ? customerDetails.hashCode() : 0)) * 37;
        OutletDetails outletDetails = this.outlet_details;
        int iHashCode4 = (iHashCode3 + (outletDetails != null ? outletDetails.hashCode() : 0)) * 37;
        DeliveryDetails deliveryDetails = this.delivery_details;
        int iHashCode5 = (iHashCode4 + (deliveryDetails != null ? deliveryDetails.hashCode() : 0)) * 37;
        OrderStatus orderStatus = this.order_status;
        int iHashCode6 = (iHashCode5 + (orderStatus != null ? orderStatus.hashCode() : 0)) * 37;
        ETA eta = this.eta;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode6 + (eta != null ? eta.hashCode() : 0)) * 37, 37, this.messages);
        Configurations configurations = this.configuration;
        int iD2 = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iD + (configurations != null ? configurations.hashCode() : 0)) * 37, 37, this.next_based_actions), 37, this.counters);
        RatingInfo ratingInfo = this.rating_info;
        int iHashCode7 = (iD2 + (ratingInfo != null ? ratingInfo.hashCode() : 0)) * 37;
        TippingInfo tippingInfo = this.tipping_info;
        int iHashCode8 = (iHashCode7 + (tippingInfo != null ? tippingInfo.hashCode() : 0)) * 37;
        DeliveryInstructions deliveryInstructions = this.delivery_instructions;
        int iHashCode9 = iHashCode8 + (deliveryInstructions != null ? deliveryInstructions.hashCode() : 0);
        this.hashCode = iHashCode9;
        return iHashCode9;
    }

    @kotlin.d
    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m263newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        OrderDetails orderDetails = this.order_details;
        if (orderDetails != null) {
            arrayList.add("order_details=" + orderDetails);
        }
        CustomerDetails customerDetails = this.customer;
        if (customerDetails != null) {
            arrayList.add("customer=" + customerDetails);
        }
        OutletDetails outletDetails = this.outlet_details;
        if (outletDetails != null) {
            arrayList.add("outlet_details=" + outletDetails);
        }
        DeliveryDetails deliveryDetails = this.delivery_details;
        if (deliveryDetails != null) {
            arrayList.add("delivery_details=" + deliveryDetails);
        }
        OrderStatus orderStatus = this.order_status;
        if (orderStatus != null) {
            arrayList.add("order_status=" + orderStatus);
        }
        ETA eta = this.eta;
        if (eta != null) {
            arrayList.add("eta=" + eta);
        }
        if (!this.messages.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("messages=", arrayList, this.messages);
        }
        Configurations configurations = this.configuration;
        if (configurations != null) {
            arrayList.add("configuration=" + configurations);
        }
        if (!this.next_based_actions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("next_based_actions=", arrayList, this.next_based_actions);
        }
        if (!this.counters.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("counters=", arrayList, this.counters);
        }
        RatingInfo ratingInfo = this.rating_info;
        if (ratingInfo != null) {
            arrayList.add("rating_info=" + ratingInfo);
        }
        TippingInfo tippingInfo = this.tipping_info;
        if (tippingInfo != null) {
            arrayList.add("tipping_info=" + tippingInfo);
        }
        DeliveryInstructions deliveryInstructions = this.delivery_instructions;
        if (deliveryInstructions != null) {
            arrayList.add("delivery_instructions=" + deliveryInstructions);
        }
        return CollectionsKt.b0(arrayList, ", ", "TrackOrderV3{", "}", null, 56);
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return (Message.Builder) m263newBuilder();
    }

    public TrackOrderV3() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public TrackOrderV3(OrderDetails orderDetails, CustomerDetails customerDetails, OutletDetails outletDetails, DeliveryDetails deliveryDetails, OrderStatus orderStatus, ETA eta, @NotNull List<Messages> list, Configurations configurations, @NotNull List<NextBasedAction> list2, @NotNull List<Counter> list3, RatingInfo ratingInfo, TippingInfo tippingInfo, DeliveryInstructions deliveryInstructions, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_details = orderDetails;
        this.customer = customerDetails;
        this.outlet_details = outletDetails;
        this.delivery_details = deliveryDetails;
        this.order_status = orderStatus;
        this.eta = eta;
        this.configuration = configurations;
        this.rating_info = ratingInfo;
        this.tipping_info = tippingInfo;
        this.delivery_instructions = deliveryInstructions;
        this.messages = Internal.immutableCopyOf("messages", list);
        this.next_based_actions = Internal.immutableCopyOf("next_based_actions", list2);
        this.counters = Internal.immutableCopyOf("counters", list3);
    }
}
