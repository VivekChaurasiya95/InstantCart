package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OrderItem;", "Lcom/squareup/wire/Message;", "", "", "name", "", "quantity", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILokio/ByteString;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "I", "getQuantity", "()I", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderItem extends Message {

    @NotNull
    public static final ProtoAdapter<OrderItem> ADAPTER = new b0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderItem.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.OrderItem", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/settings_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int quantity;

    public /* synthetic */ OrderItem(String str, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static OrderItem a(OrderItem orderItem, ByteString byteString) {
        String str = orderItem.name;
        int i2 = orderItem.quantity;
        orderItem.getClass();
        return new OrderItem(str, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderItem)) {
            return false;
        }
        OrderItem orderItem = (OrderItem) obj;
        return Intrinsics.e(unknownFields(), orderItem.unknownFields()) && Intrinsics.e(this.name, orderItem.name) && this.quantity == orderItem.quantity;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.quantity) + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.name);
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
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.appsflyer.internal.k.q(this.quantity, "quantity=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OrderItem{", "}", null, 56);
    }

    public OrderItem() {
        this(null, 0, null, 7, null);
    }

    public OrderItem(@NotNull String str, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.quantity = i2;
    }
}
