package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u008d\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b\u0011\u0010$R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b(\u0010\u001bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010+R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b,\u0010+¨\u0006-"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ProductOrderDetails;", "Lcom/squareup/wire/Message;", "", "", "order_id", "ordered_time", EntityTileTextContainer.TITLE, "subtitle", "total_amount", "", "Lcom/swiggy/gandalf/widgets/v2/ProductShipment;", "shipments", "Lcom/swiggy/gandalf/widgets/v2/RefundDetails;", "refund_details", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTA;", "actions", "", "is_active", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", in.swiggy.android.tejas.oldapi.models.tracknew.o.ORDER_STATE_MESSAGE_KEY, "offset_timestamp", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/RefundDetails;Ljava/util/List;ZLcom/swiggy/gandalf/widgets/v2/OrderStatus;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getOrder_id", "()Ljava/lang/String;", "getOrdered_time", "getTitle", "getSubtitle", "getTotal_amount", "Lcom/swiggy/gandalf/widgets/v2/RefundDetails;", "getRefund_details", "()Lcom/swiggy/gandalf/widgets/v2/RefundDetails;", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", "getOrder_status", "()Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", "getOffset_timestamp", "Ljava/util/List;", "getShipments", "()Ljava/util/List;", "getActions", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ProductOrderDetails extends Message {

    @NotNull
    public static final ProtoAdapter<ProductOrderDetails> ADAPTER = new zi(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ProductOrderDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ProductOrderDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/product_order_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PastOrderCTA#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 7, tag = 8)
    @NotNull
    private final List<PastOrderCTA> actions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isActive", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final boolean is_active;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offsetTimestamp", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String offset_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderStatus#ADAPTER", jsonName = "orderStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final OrderStatus order_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderedTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String ordered_time;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RefundDetails#ADAPTER", jsonName = "refundDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final RefundDetails refund_details;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ProductShipment#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<ProductShipment> shipments;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "totalAmount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String total_amount;

    public ProductOrderDetails(String str, String str2, String str3, String str4, String str5, List list, RefundDetails refundDetails, List list2, boolean z, OrderStatus orderStatus, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? null : refundDetails, (i2 & 128) != 0 ? EmptyList.f87280a : list2, (i2 & 256) != 0 ? false : z, (i2 & 512) != 0 ? OrderStatus.ORDER_STATUS_INVALID.INSTANCE : orderStatus, (i2 & 1024) != 0 ? "" : str6, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static ProductOrderDetails a(ProductOrderDetails productOrderDetails, List list, RefundDetails refundDetails, List list2, ByteString byteString) {
        String str = productOrderDetails.order_id;
        String str2 = productOrderDetails.ordered_time;
        String str3 = productOrderDetails.title;
        String str4 = productOrderDetails.subtitle;
        String str5 = productOrderDetails.total_amount;
        boolean z = productOrderDetails.is_active;
        OrderStatus orderStatus = productOrderDetails.order_status;
        String str6 = productOrderDetails.offset_timestamp;
        productOrderDetails.getClass();
        return new ProductOrderDetails(str, str2, str3, str4, str5, list, refundDetails, list2, z, orderStatus, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProductOrderDetails)) {
            return false;
        }
        ProductOrderDetails productOrderDetails = (ProductOrderDetails) obj;
        return Intrinsics.e(unknownFields(), productOrderDetails.unknownFields()) && Intrinsics.e(this.order_id, productOrderDetails.order_id) && Intrinsics.e(this.ordered_time, productOrderDetails.ordered_time) && Intrinsics.e(this.title, productOrderDetails.title) && Intrinsics.e(this.subtitle, productOrderDetails.subtitle) && Intrinsics.e(this.total_amount, productOrderDetails.total_amount) && Intrinsics.e(this.shipments, productOrderDetails.shipments) && Intrinsics.e(this.refund_details, productOrderDetails.refund_details) && Intrinsics.e(this.actions, productOrderDetails.actions) && this.is_active == productOrderDetails.is_active && Intrinsics.e(this.order_status, productOrderDetails.order_status) && Intrinsics.e(this.offset_timestamp, productOrderDetails.offset_timestamp);
    }

    @NotNull
    public final List<PastOrderCTA> getActions() {
        return this.actions;
    }

    @NotNull
    public final String getOffset_timestamp() {
        return this.offset_timestamp;
    }

    @NotNull
    public final String getOrder_id() {
        return this.order_id;
    }

    @NotNull
    public final OrderStatus getOrder_status() {
        return this.order_status;
    }

    @NotNull
    public final String getOrdered_time() {
        return this.ordered_time;
    }

    public final RefundDetails getRefund_details() {
        return this.refund_details;
    }

    @NotNull
    public final List<ProductShipment> getShipments() {
        return this.shipments;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTotal_amount() {
        return this.total_amount;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.order_id), 37, this.ordered_time), 37, this.title), 37, this.subtitle), 37, this.total_amount), 37, this.shipments);
        RefundDetails refundDetails = this.refund_details;
        int iHashCode = this.offset_timestamp.hashCode() + ((this.order_status.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.d((iD + (refundDetails != null ? refundDetails.hashCode() : 0)) * 37, 37, this.actions), 37, this.is_active)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_active, reason: from getter */
    public final boolean getIs_active() {
        return this.is_active;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("order_id=", Internal.sanitize(this.order_id), arrayList);
        com.google.android.gms.internal.ads.a.v("ordered_time=", Internal.sanitize(this.ordered_time), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("total_amount=", Internal.sanitize(this.total_amount), arrayList);
        if (!this.shipments.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("shipments=", arrayList, this.shipments);
        }
        RefundDetails refundDetails = this.refund_details;
        if (refundDetails != null) {
            arrayList.add("refund_details=" + refundDetails);
        }
        if (!this.actions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("actions=", arrayList, this.actions);
        }
        com.appsflyer.internal.k.y("is_active=", arrayList, this.is_active);
        arrayList.add("order_status=" + this.order_status);
        com.google.android.gms.internal.ads.a.v("offset_timestamp=", Internal.sanitize(this.offset_timestamp), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ProductOrderDetails{", "}", null, 56);
    }

    public ProductOrderDetails() {
        this(null, null, null, null, null, null, null, null, false, null, null, null, 4095, null);
    }

    public ProductOrderDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<ProductShipment> list, RefundDetails refundDetails, @NotNull List<PastOrderCTA> list2, boolean z, @NotNull OrderStatus orderStatus, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_id = str;
        this.ordered_time = str2;
        this.title = str3;
        this.subtitle = str4;
        this.total_amount = str5;
        this.refund_details = refundDetails;
        this.is_active = z;
        this.order_status = orderStatus;
        this.offset_timestamp = str6;
        this.shipments = Internal.immutableCopyOf("shipments", list);
        this.actions = Internal.immutableCopyOf("actions", list2);
    }
}
