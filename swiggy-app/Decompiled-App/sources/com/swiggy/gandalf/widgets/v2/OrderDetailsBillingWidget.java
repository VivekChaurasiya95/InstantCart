package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderDetailsBillingWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/HeaderDetails;", "header_details", "", "Lcom/swiggy/gandalf/widgets/v2/BillingOrderItem;", "order_items", "Lcom/swiggy/gandalf/widgets/v2/BillingDetails;", "billing_details", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/HeaderDetails;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/BillingDetails;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/HeaderDetails;", "getHeader_details", "()Lcom/swiggy/gandalf/widgets/v2/HeaderDetails;", "Lcom/swiggy/gandalf/widgets/v2/BillingDetails;", "getBilling_details", "()Lcom/swiggy/gandalf/widgets/v2/BillingDetails;", "Ljava/util/List;", "getOrder_items", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderDetailsBillingWidget extends Message {

    @NotNull
    public static final ProtoAdapter<OrderDetailsBillingWidget> ADAPTER = new og(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderDetailsBillingWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OrderDetailsBillingWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_details_billing_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BillingDetails#ADAPTER", jsonName = "billingDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final BillingDetails billing_details;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HeaderDetails#ADAPTER", jsonName = "headerDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final HeaderDetails header_details;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BillingOrderItem#ADAPTER", jsonName = "orderItems", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<BillingOrderItem> order_items;

    public OrderDetailsBillingWidget(HeaderDetails headerDetails, List list, BillingDetails billingDetails, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : headerDetails, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : billingDetails, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderDetailsBillingWidget)) {
            return false;
        }
        OrderDetailsBillingWidget orderDetailsBillingWidget = (OrderDetailsBillingWidget) obj;
        return Intrinsics.e(unknownFields(), orderDetailsBillingWidget.unknownFields()) && Intrinsics.e(this.header_details, orderDetailsBillingWidget.header_details) && Intrinsics.e(this.order_items, orderDetailsBillingWidget.order_items) && Intrinsics.e(this.billing_details, orderDetailsBillingWidget.billing_details);
    }

    public final BillingDetails getBilling_details() {
        return this.billing_details;
    }

    public final HeaderDetails getHeader_details() {
        return this.header_details;
    }

    @NotNull
    public final List<BillingOrderItem> getOrder_items() {
        return this.order_items;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        HeaderDetails headerDetails = this.header_details;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (headerDetails != null ? headerDetails.hashCode() : 0)) * 37, 37, this.order_items);
        BillingDetails billingDetails = this.billing_details;
        int iHashCode2 = iD + (billingDetails != null ? billingDetails.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        HeaderDetails headerDetails = this.header_details;
        if (headerDetails != null) {
            arrayList.add("header_details=" + headerDetails);
        }
        if (!this.order_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("order_items=", arrayList, this.order_items);
        }
        BillingDetails billingDetails = this.billing_details;
        if (billingDetails != null) {
            arrayList.add("billing_details=" + billingDetails);
        }
        return CollectionsKt.b0(arrayList, ", ", "OrderDetailsBillingWidget{", "}", null, 56);
    }

    public OrderDetailsBillingWidget(HeaderDetails headerDetails, @NotNull List<BillingOrderItem> list, BillingDetails billingDetails, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_details = headerDetails;
        this.billing_details = billingDetails;
        this.order_items = Internal.immutableCopyOf("order_items", list);
    }

    public OrderDetailsBillingWidget() {
        this(null, null, null, null, 15, null);
    }
}
