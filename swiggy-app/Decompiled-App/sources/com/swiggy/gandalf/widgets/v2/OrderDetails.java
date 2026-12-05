package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bé\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010%R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010%R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010%R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010%R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b*\u0010%R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b+\u0010%R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b,\u0010%R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u000e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010-\u001a\u0004\b0\u0010/R\u001a\u0010\u000f\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010-\u001a\u0004\b1\u0010/R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b2\u0010%R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b3\u0010%R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00104\u001a\u0004\b\u0013\u00105R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00106\u001a\u0004\b7\u00108R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00106\u001a\u0004\b9\u00108R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b:\u0010%R\u001a\u0010\u001e\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010;\u001a\u0004\b<\u0010=R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010>\u001a\u0004\b?\u0010@R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010>\u001a\u0004\bA\u0010@¨\u0006B"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderDetails;", "Lcom/squareup/wire/Message;", "", "", "order_id", CollectionLinkProcessor.QUERY_PARAM_REST_ID, "restaurant_name", "restaurant_area_name", "order_total", in.swiggy.android.tejas.oldapi.models.tracknew.o.ORDER_STATE_MESSAGE_KEY, "order_delivery_status", DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE, "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "order_status_icon", "price_arrow_icon", "dotted_line_icon", "ordered_items", "ordered_time", "", "is_active_order", "", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTA;", "actions", "Lcom/swiggy/gandalf/widgets/v2/RatingInfo;", "food_rating", "delivery_rating", "category_info", "Lcom/swiggy/gandalf/widgets/v2/Shipment;", "shipments", "", "brand_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lcom/swiggy/gandalf/widgets/v2/RatingInfo;Lcom/swiggy/gandalf/widgets/v2/RatingInfo;Ljava/lang/String;Ljava/util/List;JLokio/ByteString;)V", "Ljava/lang/String;", "getOrder_id", "()Ljava/lang/String;", "getRestaurant_id", "getRestaurant_name", "getRestaurant_area_name", "getOrder_total", "getOrder_status", "getOrder_delivery_status", "getOrder_type", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "getOrder_status_icon", "()Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "getPrice_arrow_icon", "getDotted_line_icon", "getOrdered_items", "getOrdered_time", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/RatingInfo;", "getFood_rating", "()Lcom/swiggy/gandalf/widgets/v2/RatingInfo;", "getDelivery_rating", "getCategory_info", "J", "getBrand_id", "()J", "Ljava/util/List;", "getActions", "()Ljava/util/List;", "getShipments", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderDetails extends Message {

    @NotNull
    public static final ProtoAdapter<OrderDetails> ADAPTER = new ng(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OrderDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PastOrderCTA#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 14, tag = 15)
    @NotNull
    private final List<PastOrderCTA> actions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "brandId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final long brand_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "categoryInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String category_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RatingInfo#ADAPTER", jsonName = "deliveryRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final RatingInfo delivery_rating;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PastOrderIconEnum#ADAPTER", jsonName = "dottedLineIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final PastOrderIconEnum dotted_line_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RatingInfo#ADAPTER", jsonName = "foodRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final RatingInfo food_rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isActiveOrder", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean is_active_order;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderDeliveryStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String order_delivery_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String order_status;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PastOrderIconEnum#ADAPTER", jsonName = "orderStatusIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final PastOrderIconEnum order_status_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderTotal", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String order_total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String order_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderedItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String ordered_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderedTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String ordered_time;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PastOrderIconEnum#ADAPTER", jsonName = "priceArrowIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final PastOrderIconEnum price_arrow_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "restaurantAreaName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String restaurant_area_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String restaurant_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = EntityTileTextContainer.RX_NAME, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String restaurant_name;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Shipment#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final List<Shipment> shipments;

    public OrderDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, PastOrderIconEnum pastOrderIconEnum, PastOrderIconEnum pastOrderIconEnum2, PastOrderIconEnum pastOrderIconEnum3, String str9, String str10, boolean z, List list, RatingInfo ratingInfo, RatingInfo ratingInfo2, String str11, List list2, long j2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? "" : str8, (i2 & 256) != 0 ? PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID.INSTANCE : pastOrderIconEnum, (i2 & 512) != 0 ? PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID.INSTANCE : pastOrderIconEnum2, (i2 & 1024) != 0 ? PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID.INSTANCE : pastOrderIconEnum3, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str9, (i2 & 4096) != 0 ? "" : str10, (i2 & 8192) != 0 ? false : z, (i2 & 16384) != 0 ? EmptyList.f87280a : list, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : ratingInfo, (i2 & Streams.DEFAULT_BUFFER_SIZE) == 0 ? ratingInfo2 : null, (i2 & 131072) == 0 ? str11 : "", (i2 & 262144) != 0 ? EmptyList.f87280a : list2, (i2 & 524288) != 0 ? 0L : j2, (i2 & 1048576) != 0 ? ByteString.f88811d : byteString);
    }

    public static OrderDetails a(OrderDetails orderDetails, List list, RatingInfo ratingInfo, RatingInfo ratingInfo2, List list2, ByteString byteString) {
        String str = orderDetails.order_id;
        String str2 = orderDetails.restaurant_id;
        String str3 = orderDetails.restaurant_name;
        String str4 = orderDetails.restaurant_area_name;
        String str5 = orderDetails.order_total;
        String str6 = orderDetails.order_status;
        String str7 = orderDetails.order_delivery_status;
        String str8 = orderDetails.order_type;
        PastOrderIconEnum pastOrderIconEnum = orderDetails.order_status_icon;
        PastOrderIconEnum pastOrderIconEnum2 = orderDetails.price_arrow_icon;
        PastOrderIconEnum pastOrderIconEnum3 = orderDetails.dotted_line_icon;
        String str9 = orderDetails.ordered_items;
        String str10 = orderDetails.ordered_time;
        boolean z = orderDetails.is_active_order;
        String str11 = orderDetails.category_info;
        long j2 = orderDetails.brand_id;
        orderDetails.getClass();
        return new OrderDetails(str, str2, str3, str4, str5, str6, str7, str8, pastOrderIconEnum, pastOrderIconEnum2, pastOrderIconEnum3, str9, str10, z, list, ratingInfo, ratingInfo2, str11, list2, j2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderDetails)) {
            return false;
        }
        OrderDetails orderDetails = (OrderDetails) obj;
        return Intrinsics.e(unknownFields(), orderDetails.unknownFields()) && Intrinsics.e(this.order_id, orderDetails.order_id) && Intrinsics.e(this.restaurant_id, orderDetails.restaurant_id) && Intrinsics.e(this.restaurant_name, orderDetails.restaurant_name) && Intrinsics.e(this.restaurant_area_name, orderDetails.restaurant_area_name) && Intrinsics.e(this.order_total, orderDetails.order_total) && Intrinsics.e(this.order_status, orderDetails.order_status) && Intrinsics.e(this.order_delivery_status, orderDetails.order_delivery_status) && Intrinsics.e(this.order_type, orderDetails.order_type) && Intrinsics.e(this.order_status_icon, orderDetails.order_status_icon) && Intrinsics.e(this.price_arrow_icon, orderDetails.price_arrow_icon) && Intrinsics.e(this.dotted_line_icon, orderDetails.dotted_line_icon) && Intrinsics.e(this.ordered_items, orderDetails.ordered_items) && Intrinsics.e(this.ordered_time, orderDetails.ordered_time) && this.is_active_order == orderDetails.is_active_order && Intrinsics.e(this.actions, orderDetails.actions) && Intrinsics.e(this.food_rating, orderDetails.food_rating) && Intrinsics.e(this.delivery_rating, orderDetails.delivery_rating) && Intrinsics.e(this.category_info, orderDetails.category_info) && Intrinsics.e(this.shipments, orderDetails.shipments) && this.brand_id == orderDetails.brand_id;
    }

    @NotNull
    public final List<PastOrderCTA> getActions() {
        return this.actions;
    }

    public final long getBrand_id() {
        return this.brand_id;
    }

    @NotNull
    public final String getCategory_info() {
        return this.category_info;
    }

    public final RatingInfo getDelivery_rating() {
        return this.delivery_rating;
    }

    @NotNull
    public final PastOrderIconEnum getDotted_line_icon() {
        return this.dotted_line_icon;
    }

    public final RatingInfo getFood_rating() {
        return this.food_rating;
    }

    @NotNull
    public final String getOrder_delivery_status() {
        return this.order_delivery_status;
    }

    @NotNull
    public final String getOrder_id() {
        return this.order_id;
    }

    @NotNull
    public final String getOrder_status() {
        return this.order_status;
    }

    @NotNull
    public final PastOrderIconEnum getOrder_status_icon() {
        return this.order_status_icon;
    }

    @NotNull
    public final String getOrder_total() {
        return this.order_total;
    }

    @NotNull
    public final String getOrder_type() {
        return this.order_type;
    }

    @NotNull
    public final String getOrdered_items() {
        return this.ordered_items;
    }

    @NotNull
    public final String getOrdered_time() {
        return this.ordered_time;
    }

    @NotNull
    public final PastOrderIconEnum getPrice_arrow_icon() {
        return this.price_arrow_icon;
    }

    @NotNull
    public final String getRestaurant_area_name() {
        return this.restaurant_area_name;
    }

    @NotNull
    public final String getRestaurant_id() {
        return this.restaurant_id;
    }

    @NotNull
    public final String getRestaurant_name() {
        return this.restaurant_name;
    }

    @NotNull
    public final List<Shipment> getShipments() {
        return this.shipments;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.b(defpackage.w.b((this.dotted_line_icon.hashCode() + ((this.price_arrow_icon.hashCode() + ((this.order_status_icon.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.order_id), 37, this.restaurant_id), 37, this.restaurant_name), 37, this.restaurant_area_name), 37, this.order_total), 37, this.order_status), 37, this.order_delivery_status), 37, this.order_type)) * 37)) * 37)) * 37, 37, this.ordered_items), 37, this.ordered_time), 37, this.is_active_order), 37, this.actions);
        RatingInfo ratingInfo = this.food_rating;
        int iHashCode = (iD + (ratingInfo != null ? ratingInfo.hashCode() : 0)) * 37;
        RatingInfo ratingInfo2 = this.delivery_rating;
        int iHashCode2 = Long.hashCode(this.brand_id) + androidx.camera.camera2.internal.l.d(defpackage.w.b((iHashCode + (ratingInfo2 != null ? ratingInfo2.hashCode() : 0)) * 37, 37, this.category_info), 37, this.shipments);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_active_order, reason: from getter */
    public final boolean getIs_active_order() {
        return this.is_active_order;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("order_id=", Internal.sanitize(this.order_id), arrayList);
        com.google.android.gms.internal.ads.a.v("restaurant_id=", Internal.sanitize(this.restaurant_id), arrayList);
        com.google.android.gms.internal.ads.a.v("restaurant_name=", Internal.sanitize(this.restaurant_name), arrayList);
        com.google.android.gms.internal.ads.a.v("restaurant_area_name=", Internal.sanitize(this.restaurant_area_name), arrayList);
        com.google.android.gms.internal.ads.a.v("order_total=", Internal.sanitize(this.order_total), arrayList);
        com.google.android.gms.internal.ads.a.v("order_status=", Internal.sanitize(this.order_status), arrayList);
        com.google.android.gms.internal.ads.a.v("order_delivery_status=", Internal.sanitize(this.order_delivery_status), arrayList);
        com.google.android.gms.internal.ads.a.v("order_type=", Internal.sanitize(this.order_type), arrayList);
        arrayList.add("order_status_icon=" + this.order_status_icon);
        arrayList.add("price_arrow_icon=" + this.price_arrow_icon);
        arrayList.add("dotted_line_icon=" + this.dotted_line_icon);
        com.google.android.gms.internal.ads.a.v("ordered_items=", Internal.sanitize(this.ordered_items), arrayList);
        com.google.android.gms.internal.ads.a.v("ordered_time=", Internal.sanitize(this.ordered_time), arrayList);
        com.appsflyer.internal.k.y("is_active_order=", arrayList, this.is_active_order);
        if (!this.actions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("actions=", arrayList, this.actions);
        }
        RatingInfo ratingInfo = this.food_rating;
        if (ratingInfo != null) {
            arrayList.add("food_rating=" + ratingInfo);
        }
        RatingInfo ratingInfo2 = this.delivery_rating;
        if (ratingInfo2 != null) {
            arrayList.add("delivery_rating=" + ratingInfo2);
        }
        com.google.android.gms.internal.ads.a.v("category_info=", Internal.sanitize(this.category_info), arrayList);
        if (!this.shipments.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("shipments=", arrayList, this.shipments);
        }
        com.google.android.gms.internal.ads.a.o(this.brand_id, "brand_id=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OrderDetails{", "}", null, 56);
    }

    public OrderDetails() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, null, 2097151, null);
    }

    public OrderDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull PastOrderIconEnum pastOrderIconEnum, @NotNull PastOrderIconEnum pastOrderIconEnum2, @NotNull PastOrderIconEnum pastOrderIconEnum3, @NotNull String str9, @NotNull String str10, boolean z, @NotNull List<PastOrderCTA> list, RatingInfo ratingInfo, RatingInfo ratingInfo2, @NotNull String str11, @NotNull List<Shipment> list2, long j2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_id = str;
        this.restaurant_id = str2;
        this.restaurant_name = str3;
        this.restaurant_area_name = str4;
        this.order_total = str5;
        this.order_status = str6;
        this.order_delivery_status = str7;
        this.order_type = str8;
        this.order_status_icon = pastOrderIconEnum;
        this.price_arrow_icon = pastOrderIconEnum2;
        this.dotted_line_icon = pastOrderIconEnum3;
        this.ordered_items = str9;
        this.ordered_time = str10;
        this.is_active_order = z;
        this.food_rating = ratingInfo;
        this.delivery_rating = ratingInfo2;
        this.category_info = str11;
        this.brand_id = j2;
        this.actions = Internal.immutableCopyOf("actions", list);
        this.shipments = Internal.immutableCopyOf("shipments", list2);
    }
}
