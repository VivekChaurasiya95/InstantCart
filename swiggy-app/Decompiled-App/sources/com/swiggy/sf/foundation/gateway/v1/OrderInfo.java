package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OrderInfo;", "Lcom/squareup/wire/Message;", "", "", "order_id", "", "order_total", "", "timestamp_sec", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ITEM_COUNT, EntityTileTextContainer.TITLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;IJILjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getOrder_id", "()Ljava/lang/String;", "I", "getOrder_total", "()I", "J", "getTimestamp_sec", "()J", "getItem_count", "getTitle", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderInfo extends Message {

    @NotNull
    public static final ProtoAdapter<OrderInfo> ADAPTER = new a0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderInfo.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.OrderInfo", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/ratings_context.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = PaymentConstants.ITEM_COUNT, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int item_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "orderTotal", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int order_total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "timestampSec", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final long timestamp_sec;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String title;

    public /* synthetic */ OrderInfo(String str, int i2, long j2, int i3, String str2, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0L : j2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? "" : str2, (i4 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static OrderInfo a(OrderInfo orderInfo, ByteString byteString) {
        String str = orderInfo.order_id;
        int i2 = orderInfo.order_total;
        long j2 = orderInfo.timestamp_sec;
        int i3 = orderInfo.item_count;
        String str2 = orderInfo.title;
        orderInfo.getClass();
        return new OrderInfo(str, i2, j2, i3, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderInfo)) {
            return false;
        }
        OrderInfo orderInfo = (OrderInfo) obj;
        return Intrinsics.e(unknownFields(), orderInfo.unknownFields()) && Intrinsics.e(this.order_id, orderInfo.order_id) && this.order_total == orderInfo.order_total && this.timestamp_sec == orderInfo.timestamp_sec && this.item_count == orderInfo.item_count && Intrinsics.e(this.title, orderInfo.title);
    }

    public final int getItem_count() {
        return this.item_count;
    }

    @NotNull
    public final String getOrder_id() {
        return this.order_id;
    }

    public final int getOrder_total() {
        return this.order_total;
    }

    public final long getTimestamp_sec() {
        return this.timestamp_sec;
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
        int iHashCode = this.title.hashCode() + androidx.camera.camera2.internal.l.b(this.item_count, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.order_total, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.order_id), 37), 37, this.timestamp_sec), 37);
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
        com.appsflyer.internal.k.q(this.order_total, "order_total=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.timestamp_sec, "timestamp_sec=", arrayList);
        com.appsflyer.internal.k.q(this.item_count, "item_count=", arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OrderInfo{", "}", null, 56);
    }

    public OrderInfo() {
        this(null, 0, 0L, 0, null, null, 63, null);
    }

    public OrderInfo(@NotNull String str, int i2, long j2, int i3, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_id = str;
        this.order_total = i2;
        this.timestamp_sec = j2;
        this.item_count = i3;
        this.title = str2;
    }
}
