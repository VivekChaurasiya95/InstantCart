package com.swiggy.pos.service.grpc.v1;

import androidx.appcompat.widget.a1;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u000b\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b&\u0010\u0017¨\u0006'"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/OrderDetails;", "Lcom/squareup/wire/Message;", "", "", "order_id", DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE, "", "order_total", "order_items_count", "order_time", "", "is_order_3pl", "Lcom/swiggy/pos/service/grpc/v1/SlaMode;", "sla_mode", "", "pay_on_delivery_amount", "category_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJJZLcom/swiggy/pos/service/grpc/v1/SlaMode;FLjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getOrder_id", "()Ljava/lang/String;", "getOrder_type", "J", "getOrder_total", "()J", "getOrder_items_count", "getOrder_time", "Z", "()Z", "Lcom/swiggy/pos/service/grpc/v1/SlaMode;", "getSla_mode", "()Lcom/swiggy/pos/service/grpc/v1/SlaMode;", "F", "getPay_on_delivery_amount", "()F", "getCategory_info", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderDetails extends Message {

    @NotNull
    public static final ProtoAdapter<OrderDetails> ADAPTER = new a0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderDetails.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.OrderDetails", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "categoryInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String category_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOrder3pl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean is_order_3pl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "orderItemsCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final long order_items_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "orderTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final long order_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "orderTotal", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final long order_total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String order_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "payOnDeliveryAmount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final float pay_on_delivery_amount;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.SlaMode#ADAPTER", jsonName = "slaMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final SlaMode sla_mode;

    public /* synthetic */ OrderDetails(String str, String str2, long j2, long j3, long j4, boolean z, SlaMode slaMode, float f2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0L : j2, (i2 & 8) != 0 ? 0L : j3, (i2 & 16) == 0 ? j4 : 0L, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? null : slaMode, (i2 & 128) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 256) == 0 ? str3 : "", (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static OrderDetails a(OrderDetails orderDetails, SlaMode slaMode, ByteString byteString) {
        String str = orderDetails.order_id;
        String str2 = orderDetails.order_type;
        long j2 = orderDetails.order_total;
        long j3 = orderDetails.order_items_count;
        long j4 = orderDetails.order_time;
        boolean z = orderDetails.is_order_3pl;
        float f2 = orderDetails.pay_on_delivery_amount;
        String str3 = orderDetails.category_info;
        orderDetails.getClass();
        return new OrderDetails(str, str2, j2, j3, j4, z, slaMode, f2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderDetails)) {
            return false;
        }
        OrderDetails orderDetails = (OrderDetails) obj;
        return Intrinsics.e(unknownFields(), orderDetails.unknownFields()) && Intrinsics.e(this.order_id, orderDetails.order_id) && Intrinsics.e(this.order_type, orderDetails.order_type) && this.order_total == orderDetails.order_total && this.order_items_count == orderDetails.order_items_count && this.order_time == orderDetails.order_time && this.is_order_3pl == orderDetails.is_order_3pl && Intrinsics.e(this.sla_mode, orderDetails.sla_mode) && this.pay_on_delivery_amount == orderDetails.pay_on_delivery_amount && Intrinsics.e(this.category_info, orderDetails.category_info);
    }

    @NotNull
    public final String getCategory_info() {
        return this.category_info;
    }

    @NotNull
    public final String getOrder_id() {
        return this.order_id;
    }

    public final long getOrder_items_count() {
        return this.order_items_count;
    }

    public final long getOrder_time() {
        return this.order_time;
    }

    public final long getOrder_total() {
        return this.order_total;
    }

    @NotNull
    public final String getOrder_type() {
        return this.order_type;
    }

    public final float getPay_on_delivery_amount() {
        return this.pay_on_delivery_amount;
    }

    public final SlaMode getSla_mode() {
        return this.sla_mode;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.order_id), 37, this.order_type), 37, this.order_total), 37, this.order_items_count), 37, this.order_time), 37, this.is_order_3pl);
        SlaMode slaMode = this.sla_mode;
        int iHashCode = this.category_info.hashCode() + a1.c(this.pay_on_delivery_amount, (iC + (slaMode != null ? slaMode.hashCode() : 0)) * 37, 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_order_3pl, reason: from getter */
    public final boolean getIs_order_3pl() {
        return this.is_order_3pl;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("order_id=", Internal.sanitize(this.order_id), arrayList);
        com.google.android.gms.internal.ads.a.v("order_type=", Internal.sanitize(this.order_type), arrayList);
        com.google.android.gms.internal.ads.a.o(this.order_total, "order_total=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.order_items_count, "order_items_count=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.order_time, "order_time=", arrayList);
        com.appsflyer.internal.k.y("is_order_3pl=", arrayList, this.is_order_3pl);
        SlaMode slaMode = this.sla_mode;
        if (slaMode != null) {
            arrayList.add("sla_mode=" + slaMode);
        }
        com.google.android.gms.internal.ads.a.p("pay_on_delivery_amount=", this.pay_on_delivery_amount, arrayList);
        com.google.android.gms.internal.ads.a.v("category_info=", Internal.sanitize(this.category_info), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OrderDetails{", "}", null, 56);
    }

    public OrderDetails() {
        this(null, null, 0L, 0L, 0L, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 1023, null);
    }

    public OrderDetails(@NotNull String str, @NotNull String str2, long j2, long j3, long j4, boolean z, SlaMode slaMode, float f2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_id = str;
        this.order_type = str2;
        this.order_total = j2;
        this.order_items_count = j3;
        this.order_time = j4;
        this.is_order_3pl = z;
        this.sla_mode = slaMode;
        this.pay_on_delivery_amount = f2;
        this.category_info = str3;
    }
}
