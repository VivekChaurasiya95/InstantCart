package com.swiggy.sf.foundation.gateway.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B£\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b \u0010\u001cR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b!\u0010\u001cR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b&\u0010%R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b'\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b(\u0010\u001cR\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b)\u0010\u001cR\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b*\u0010\u001cR\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b+\u0010\u001cR\u001a\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b,\u0010\u001cR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/FeedbackOrder;", "Lcom/squareup/wire/Message;", "", "", "order_id", "", "collect", CollectionLinkProcessor.QUERY_PARAM_REST_ID, "restaurant_name", "order_delivery_status", "", "ordered_time_in_seconds", "order_total", "de_name", DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE, "", "Lcom/swiggy/sf/foundation/gateway/v1/OrderItem;", "order_items", "crouton_type", "icon_type", "message_title", "message_body", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getOrder_id", "()Ljava/lang/String;", "Z", "getCollect", "()Z", "getRestaurant_id", "getRestaurant_name", "getOrder_delivery_status", "J", "getOrdered_time_in_seconds", "()J", "getOrder_total", "getDe_name", "getOrder_type", "getCrouton_type", "getIcon_type", "getMessage_title", "getMessage_body", "Ljava/util/List;", "getOrder_items", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FeedbackOrder extends Message {

    @NotNull
    public static final ProtoAdapter<FeedbackOrder> ADAPTER = new h(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FeedbackOrder.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.FeedbackOrder", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/settings_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean collect;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "croutonType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String crouton_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "deName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String de_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String icon_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "messageBody", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String message_body;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "messageTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String message_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderDeliveryStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String order_delivery_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.OrderItem#ADAPTER", jsonName = "orderItems", label = WireField.Label.REPEATED, schemaIndex = 9, tag = 10)
    @NotNull
    private final List<OrderItem> order_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "orderTotal", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final long order_total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String order_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "orderedTimeInSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final long ordered_time_in_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String restaurant_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = EntityTileTextContainer.RX_NAME, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String restaurant_name;

    public FeedbackOrder(String str, boolean z, String str2, String str3, String str4, long j2, long j3, String str5, String str6, List list, String str7, String str8, String str9, String str10, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? 0L : j2, (i2 & 64) == 0 ? j3 : 0L, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? EmptyList.f87280a : list, (i2 & 1024) != 0 ? "" : str7, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str8, (i2 & 4096) != 0 ? "" : str9, (i2 & 8192) == 0 ? str10 : "", (i2 & 16384) != 0 ? ByteString.f88811d : byteString);
    }

    public static FeedbackOrder a(FeedbackOrder feedbackOrder, List list, ByteString byteString) {
        String str = feedbackOrder.order_id;
        boolean z = feedbackOrder.collect;
        String str2 = feedbackOrder.restaurant_id;
        String str3 = feedbackOrder.restaurant_name;
        String str4 = feedbackOrder.order_delivery_status;
        long j2 = feedbackOrder.ordered_time_in_seconds;
        long j3 = feedbackOrder.order_total;
        String str5 = feedbackOrder.de_name;
        String str6 = feedbackOrder.order_type;
        String str7 = feedbackOrder.crouton_type;
        String str8 = feedbackOrder.icon_type;
        String str9 = feedbackOrder.message_title;
        String str10 = feedbackOrder.message_body;
        feedbackOrder.getClass();
        return new FeedbackOrder(str, z, str2, str3, str4, j2, j3, str5, str6, list, str7, str8, str9, str10, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedbackOrder)) {
            return false;
        }
        FeedbackOrder feedbackOrder = (FeedbackOrder) obj;
        return Intrinsics.e(unknownFields(), feedbackOrder.unknownFields()) && Intrinsics.e(this.order_id, feedbackOrder.order_id) && this.collect == feedbackOrder.collect && Intrinsics.e(this.restaurant_id, feedbackOrder.restaurant_id) && Intrinsics.e(this.restaurant_name, feedbackOrder.restaurant_name) && Intrinsics.e(this.order_delivery_status, feedbackOrder.order_delivery_status) && this.ordered_time_in_seconds == feedbackOrder.ordered_time_in_seconds && this.order_total == feedbackOrder.order_total && Intrinsics.e(this.de_name, feedbackOrder.de_name) && Intrinsics.e(this.order_type, feedbackOrder.order_type) && Intrinsics.e(this.order_items, feedbackOrder.order_items) && Intrinsics.e(this.crouton_type, feedbackOrder.crouton_type) && Intrinsics.e(this.icon_type, feedbackOrder.icon_type) && Intrinsics.e(this.message_title, feedbackOrder.message_title) && Intrinsics.e(this.message_body, feedbackOrder.message_body);
    }

    public final boolean getCollect() {
        return this.collect;
    }

    @NotNull
    public final String getCrouton_type() {
        return this.crouton_type;
    }

    @NotNull
    public final String getDe_name() {
        return this.de_name;
    }

    @NotNull
    public final String getIcon_type() {
        return this.icon_type;
    }

    @NotNull
    public final String getMessage_body() {
        return this.message_body;
    }

    @NotNull
    public final String getMessage_title() {
        return this.message_title;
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
    public final List<OrderItem> getOrder_items() {
        return this.order_items;
    }

    public final long getOrder_total() {
        return this.order_total;
    }

    @NotNull
    public final String getOrder_type() {
        return this.order_type;
    }

    public final long getOrdered_time_in_seconds() {
        return this.ordered_time_in_seconds;
    }

    @NotNull
    public final String getRestaurant_id() {
        return this.restaurant_id;
    }

    @NotNull
    public final String getRestaurant_name() {
        return this.restaurant_name;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.message_body.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.order_id), 37, this.collect), 37, this.restaurant_id), 37, this.restaurant_name), 37, this.order_delivery_status), 37, this.ordered_time_in_seconds), 37, this.order_total), 37, this.de_name), 37, this.order_type), 37, this.order_items), 37, this.crouton_type), 37, this.icon_type), 37, this.message_title);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("order_id=", Internal.sanitize(this.order_id), arrayList);
        com.appsflyer.internal.k.y("collect=", arrayList, this.collect);
        com.google.android.gms.internal.ads.a.v("restaurant_id=", Internal.sanitize(this.restaurant_id), arrayList);
        com.google.android.gms.internal.ads.a.v("restaurant_name=", Internal.sanitize(this.restaurant_name), arrayList);
        com.google.android.gms.internal.ads.a.v("order_delivery_status=", Internal.sanitize(this.order_delivery_status), arrayList);
        com.google.android.gms.internal.ads.a.o(this.ordered_time_in_seconds, "ordered_time_in_seconds=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.order_total, "order_total=", arrayList);
        com.google.android.gms.internal.ads.a.v("de_name=", Internal.sanitize(this.de_name), arrayList);
        com.google.android.gms.internal.ads.a.v("order_type=", Internal.sanitize(this.order_type), arrayList);
        if (!this.order_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("order_items=", arrayList, this.order_items);
        }
        com.google.android.gms.internal.ads.a.v("crouton_type=", Internal.sanitize(this.crouton_type), arrayList);
        com.google.android.gms.internal.ads.a.v("icon_type=", Internal.sanitize(this.icon_type), arrayList);
        com.google.android.gms.internal.ads.a.v("message_title=", Internal.sanitize(this.message_title), arrayList);
        com.google.android.gms.internal.ads.a.v("message_body=", Internal.sanitize(this.message_body), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "FeedbackOrder{", "}", null, 56);
    }

    public FeedbackOrder() {
        this(null, false, null, null, null, 0L, 0L, null, null, null, null, null, null, null, null, 32767, null);
    }

    public FeedbackOrder(@NotNull String str, boolean z, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j2, long j3, @NotNull String str5, @NotNull String str6, @NotNull List<OrderItem> list, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_id = str;
        this.collect = z;
        this.restaurant_id = str2;
        this.restaurant_name = str3;
        this.order_delivery_status = str4;
        this.ordered_time_in_seconds = j2;
        this.order_total = j3;
        this.de_name = str5;
        this.order_type = str6;
        this.crouton_type = str7;
        this.icon_type = str8;
        this.message_title = str9;
        this.message_body = str10;
        this.order_items = Internal.immutableCopyOf("order_items", list);
    }
}
