package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B]\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u000e\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b \u0010\u0016R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ProductShipment;", "Lcom/squareup/wire/Message;", "", "", "order_id", EntityTileTextContainer.TITLE, "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "business_line", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", in.swiggy.android.tejas.oldapi.models.tracknew.o.ORDER_STATE_MESSAGE_KEY, "", "Lcom/swiggy/gandalf/widgets/v2/OrderItem;", "order_items", "", "is_active", in.swiggy.android.tejas.oldapi.models.order.t.TYPE_SUMMARY, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;Lcom/swiggy/gandalf/widgets/v2/OrderStatus;Ljava/util/List;ZLjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getOrder_id", "()Ljava/lang/String;", "getTitle", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "getBusiness_line", "()Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", "getOrder_status", "()Lcom/swiggy/gandalf/widgets/v2/OrderStatus;", "Z", "()Z", "getSummary", "Ljava/util/List;", "getOrder_items", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ProductShipment extends Message {

    @NotNull
    public static final ProtoAdapter<ProductShipment> ADAPTER = new aj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ProductShipment.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ProductShipment", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/product_order_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v1.BusinessLine#ADAPTER", jsonName = "businessLine", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final BusinessLine business_line;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isActive", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean is_active;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderItem#ADAPTER", jsonName = "orderItems", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<OrderItem> order_items;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderStatus#ADAPTER", jsonName = "orderStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final OrderStatus order_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String summary;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public ProductShipment(String str, String str2, BusinessLine businessLine, OrderStatus orderStatus, List list, boolean z, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? BusinessLine.BUSINESS_LINE_INVALID.INSTANCE : businessLine, (i2 & 8) != 0 ? OrderStatus.ORDER_STATUS_INVALID.INSTANCE : orderStatus, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static ProductShipment a(ProductShipment productShipment, List list, ByteString byteString) {
        String str = productShipment.order_id;
        String str2 = productShipment.title;
        BusinessLine businessLine = productShipment.business_line;
        OrderStatus orderStatus = productShipment.order_status;
        boolean z = productShipment.is_active;
        String str3 = productShipment.summary;
        productShipment.getClass();
        return new ProductShipment(str, str2, businessLine, orderStatus, list, z, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProductShipment)) {
            return false;
        }
        ProductShipment productShipment = (ProductShipment) obj;
        return Intrinsics.e(unknownFields(), productShipment.unknownFields()) && Intrinsics.e(this.order_id, productShipment.order_id) && Intrinsics.e(this.title, productShipment.title) && Intrinsics.e(this.business_line, productShipment.business_line) && Intrinsics.e(this.order_status, productShipment.order_status) && Intrinsics.e(this.order_items, productShipment.order_items) && this.is_active == productShipment.is_active && Intrinsics.e(this.summary, productShipment.summary);
    }

    @NotNull
    public final BusinessLine getBusiness_line() {
        return this.business_line;
    }

    @NotNull
    public final String getOrder_id() {
        return this.order_id;
    }

    @NotNull
    public final List<OrderItem> getOrder_items() {
        return this.order_items;
    }

    @NotNull
    public final OrderStatus getOrder_status() {
        return this.order_status;
    }

    @NotNull
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.summary.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.d((this.order_status.hashCode() + ((this.business_line.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.order_id), 37, this.title)) * 37)) * 37, 37, this.order_items), 37, this.is_active);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        arrayList.add("business_line=" + this.business_line);
        arrayList.add("order_status=" + this.order_status);
        if (!this.order_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("order_items=", arrayList, this.order_items);
        }
        com.appsflyer.internal.k.y("is_active=", arrayList, this.is_active);
        com.google.android.gms.internal.ads.a.v("summary=", Internal.sanitize(this.summary), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ProductShipment{", "}", null, 56);
    }

    public ProductShipment() {
        this(null, null, null, null, null, false, null, null, 255, null);
    }

    public ProductShipment(@NotNull String str, @NotNull String str2, @NotNull BusinessLine businessLine, @NotNull OrderStatus orderStatus, @NotNull List<OrderItem> list, boolean z, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_id = str;
        this.title = str2;
        this.business_line = businessLine;
        this.order_status = orderStatus;
        this.is_active = z;
        this.summary = str3;
        this.order_items = Internal.immutableCopyOf("order_items", list);
    }
}
