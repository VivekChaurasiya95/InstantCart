package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB]\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderItemGroup;", "Lcom/squareup/wire/Message;", "", "", "left_title_text", "left_title_colour", "right_title_text", "right_title_colour", "sub_title_text", "sub_title_colour", "", "Lcom/swiggy/gandalf/widgets/v2/OrderItemGroup$OrderItem;", FirebaseAnalytics.Param.ITEMS, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getLeft_title_text", "()Ljava/lang/String;", "getLeft_title_colour", "getRight_title_text", "getRight_title_colour", "getSub_title_text", "getSub_title_colour", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "OrderItem", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderItemGroup extends Message {

    @NotNull
    public static final ProtoAdapter<OrderItemGroup> ADAPTER = new sg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderItemGroup.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OrderItemGroup", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_order_items_summary.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderItemGroup$OrderItem#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<OrderItem> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "leftTitleColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String left_title_colour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "leftTitleText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String left_title_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rightTitleColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String right_title_colour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rightTitleText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String right_title_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitleColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String sub_title_colour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitleText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String sub_title_text;

    public OrderItemGroup(String str, String str2, String str3, String str4, String str5, String str6, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static OrderItemGroup a(OrderItemGroup orderItemGroup, List list, ByteString byteString) {
        String str = orderItemGroup.left_title_text;
        String str2 = orderItemGroup.left_title_colour;
        String str3 = orderItemGroup.right_title_text;
        String str4 = orderItemGroup.right_title_colour;
        String str5 = orderItemGroup.sub_title_text;
        String str6 = orderItemGroup.sub_title_colour;
        orderItemGroup.getClass();
        return new OrderItemGroup(str, str2, str3, str4, str5, str6, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderItemGroup)) {
            return false;
        }
        OrderItemGroup orderItemGroup = (OrderItemGroup) obj;
        return Intrinsics.e(unknownFields(), orderItemGroup.unknownFields()) && Intrinsics.e(this.left_title_text, orderItemGroup.left_title_text) && Intrinsics.e(this.left_title_colour, orderItemGroup.left_title_colour) && Intrinsics.e(this.right_title_text, orderItemGroup.right_title_text) && Intrinsics.e(this.right_title_colour, orderItemGroup.right_title_colour) && Intrinsics.e(this.sub_title_text, orderItemGroup.sub_title_text) && Intrinsics.e(this.sub_title_colour, orderItemGroup.sub_title_colour) && Intrinsics.e(this.items, orderItemGroup.items);
    }

    @NotNull
    public final List<OrderItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getLeft_title_colour() {
        return this.left_title_colour;
    }

    @NotNull
    public final String getLeft_title_text() {
        return this.left_title_text;
    }

    @NotNull
    public final String getRight_title_colour() {
        return this.right_title_colour;
    }

    @NotNull
    public final String getRight_title_text() {
        return this.right_title_text;
    }

    @NotNull
    public final String getSub_title_colour() {
        return this.sub_title_colour;
    }

    @NotNull
    public final String getSub_title_text() {
        return this.sub_title_text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.items.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.left_title_text), 37, this.left_title_colour), 37, this.right_title_text), 37, this.right_title_colour), 37, this.sub_title_text), 37, this.sub_title_colour);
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
        com.google.android.gms.internal.ads.a.v("left_title_text=", Internal.sanitize(this.left_title_text), arrayList);
        com.google.android.gms.internal.ads.a.v("left_title_colour=", Internal.sanitize(this.left_title_colour), arrayList);
        com.google.android.gms.internal.ads.a.v("right_title_text=", Internal.sanitize(this.right_title_text), arrayList);
        com.google.android.gms.internal.ads.a.v("right_title_colour=", Internal.sanitize(this.right_title_colour), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title_text=", Internal.sanitize(this.sub_title_text), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title_colour=", Internal.sanitize(this.sub_title_colour), arrayList);
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        return CollectionsKt.b0(arrayList, ", ", "OrderItemGroup{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderItemGroup$OrderItem;", "Lcom/squareup/wire/Message;", "", "", "icon_id", "item_text", "price_text", "", "strike_through", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLokio/ByteString;)V", "Ljava/lang/String;", "getIcon_id", "()Ljava/lang/String;", "getItem_text", "getPrice_text", "Z", "getStrike_through", "()Z", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class OrderItem extends Message {

        @NotNull
        public static final ProtoAdapter<OrderItem> ADAPTER = new tg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderItem.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OrderItemGroup.OrderItem", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_order_items_summary.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String icon_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String item_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "priceText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String price_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "strikeThrough", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final boolean strike_through;

        public /* synthetic */ OrderItem(String str, String str2, String str3, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static OrderItem a(OrderItem orderItem, ByteString byteString) {
            String str = orderItem.icon_id;
            String str2 = orderItem.item_text;
            String str3 = orderItem.price_text;
            boolean z = orderItem.strike_through;
            orderItem.getClass();
            return new OrderItem(str, str2, str3, z, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OrderItem)) {
                return false;
            }
            OrderItem orderItem = (OrderItem) obj;
            return Intrinsics.e(unknownFields(), orderItem.unknownFields()) && Intrinsics.e(this.icon_id, orderItem.icon_id) && Intrinsics.e(this.item_text, orderItem.item_text) && Intrinsics.e(this.price_text, orderItem.price_text) && this.strike_through == orderItem.strike_through;
        }

        @NotNull
        public final String getIcon_id() {
            return this.icon_id;
        }

        @NotNull
        public final String getItem_text() {
            return this.item_text;
        }

        @NotNull
        public final String getPrice_text() {
            return this.price_text;
        }

        public final boolean getStrike_through() {
            return this.strike_through;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Boolean.hashCode(this.strike_through) + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon_id), 37, this.item_text), 37, this.price_text);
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
            com.google.android.gms.internal.ads.a.v("icon_id=", Internal.sanitize(this.icon_id), arrayList);
            com.google.android.gms.internal.ads.a.v("item_text=", Internal.sanitize(this.item_text), arrayList);
            com.google.android.gms.internal.ads.a.v("price_text=", Internal.sanitize(this.price_text), arrayList);
            com.appsflyer.internal.k.y("strike_through=", arrayList, this.strike_through);
            return CollectionsKt.b0(arrayList, ", ", "OrderItem{", "}", null, 56);
        }

        public OrderItem() {
            this(null, null, null, false, null, 31, null);
        }

        public OrderItem(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.icon_id = str;
            this.item_text = str2;
            this.price_text = str3;
            this.strike_through = z;
        }
    }

    public OrderItemGroup() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public OrderItemGroup(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull List<OrderItem> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.left_title_text = str;
        this.left_title_colour = str2;
        this.right_title_text = str3;
        this.right_title_colour = str4;
        this.sub_title_text = str5;
        this.sub_title_colour = str6;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
    }
}
