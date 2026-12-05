package com.swiggy.im.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fBG\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\n\u0010\u001bR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/swiggy/im/v1/ItemWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/Item;", "item", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/im/v1/ItemWidget$ViewType;", "view_type", "", "is_available", "", "cart_quantity", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/Item;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/im/v1/ItemWidget$ViewType;ZDLokio/ByteString;)V", "Lcom/swiggy/im/v1/Item;", "getItem", "()Lcom/swiggy/im/v1/Item;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/im/v1/ItemWidget$ViewType;", "getView_type", "()Lcom/swiggy/im/v1/ItemWidget$ViewType;", "Z", "()Z", "D", "getCart_quantity", "()D", "ViewType", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemWidget extends Message {

    @NotNull
    public static final ProtoAdapter<ItemWidget> ADAPTER = new e2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemWidget.class), "type.googleapis.com/swiggy.im.v1.ItemWidget", Syntax.PROTO_3, null, "swiggy/im/v1/item_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "cartQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final double cart_quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isAvailable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean is_available;

    @WireField(adapter = "com.swiggy.im.v1.Item#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Item item;

    @WireField(adapter = "com.swiggy.im.v1.ItemWidget$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final ViewType view_type;

    public /* synthetic */ ItemWidget(Item item, Analytics analytics, ViewType viewType, boolean z, double d2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : item, (i2 & 2) != 0 ? null : analytics, (i2 & 4) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static ItemWidget a(ItemWidget itemWidget, Item item, Analytics analytics, ByteString byteString) {
        ViewType viewType = itemWidget.view_type;
        boolean z = itemWidget.is_available;
        double d2 = itemWidget.cart_quantity;
        itemWidget.getClass();
        return new ItemWidget(item, analytics, viewType, z, d2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemWidget)) {
            return false;
        }
        ItemWidget itemWidget = (ItemWidget) obj;
        return Intrinsics.e(unknownFields(), itemWidget.unknownFields()) && Intrinsics.e(this.item, itemWidget.item) && Intrinsics.e(this.analytics, itemWidget.analytics) && Intrinsics.e(this.view_type, itemWidget.view_type) && this.is_available == itemWidget.is_available && this.cart_quantity == itemWidget.cart_quantity;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final double getCart_quantity() {
        return this.cart_quantity;
    }

    public final Item getItem() {
        return this.item;
    }

    @NotNull
    public final ViewType getView_type() {
        return this.view_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Item item = this.item;
        int iHashCode2 = (iHashCode + (item != null ? item.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = Double.hashCode(this.cart_quantity) + defpackage.w.c((this.view_type.hashCode() + ((iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37)) * 37, 37, this.is_available);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    /* JADX INFO: renamed from: is_available, reason: from getter */
    public final boolean getIs_available() {
        return this.is_available;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Item item = this.item;
        if (item != null) {
            arrayList.add("item=" + item);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        arrayList.add("view_type=" + this.view_type);
        com.appsflyer.internal.k.y("is_available=", arrayList, this.is_available);
        com.appsflyer.internal.k.t("cart_quantity=", this.cart_quantity, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ItemWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/im/v1/ItemWidget$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_SHOPPING_LISTS_SEARCH_PAGE", "VIEW_TYPE_SHOPPING_LISTS_HALF_CARD", "VIEW_TYPE_OIC", "VIEW_TYPE_PRE_SELECT_ITEM", "Unrecognized", "Companion", "Lcom/swiggy/im/v1/ItemWidget$ViewType$Unrecognized;", "Lcom/swiggy/im/v1/ItemWidget$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/ItemWidget$ViewType$VIEW_TYPE_OIC;", "Lcom/swiggy/im/v1/ItemWidget$ViewType$VIEW_TYPE_PRE_SELECT_ITEM;", "Lcom/swiggy/im/v1/ItemWidget$ViewType$VIEW_TYPE_SHOPPING_LISTS_HALF_CARD;", "Lcom/swiggy/im/v1/ItemWidget$ViewType$VIEW_TYPE_SHOPPING_LISTS_SEARCH_PAGE;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new f2(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26859a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/ItemWidget$ViewType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/im/v1/ItemWidget$ViewType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static ViewType a(int i2) {
                if (i2 == 0) {
                    return VIEW_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return VIEW_TYPE_SHOPPING_LISTS_SEARCH_PAGE.INSTANCE;
                }
                if (i2 == 2) {
                    return VIEW_TYPE_SHOPPING_LISTS_HALF_CARD.INSTANCE;
                }
                if (i2 != 3) {
                    return i2 != 4 ? new Unrecognized(i2) : VIEW_TYPE_PRE_SELECT_ITEM.INSTANCE;
                }
                return VIEW_TYPE_OIC.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/ItemWidget$ViewType$Unrecognized;", "Lcom/swiggy/im/v1/ItemWidget$ViewType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends ViewType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.im.v1.ItemWidget.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getB() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemWidget$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/ItemWidget$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_INVALID extends ViewType {

            @NotNull
            public static final VIEW_TYPE_INVALID INSTANCE = new VIEW_TYPE_INVALID();

            private VIEW_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1782473858;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemWidget$ViewType$VIEW_TYPE_OIC;", "Lcom/swiggy/im/v1/ItemWidget$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_OIC extends ViewType {

            @NotNull
            public static final VIEW_TYPE_OIC INSTANCE = new VIEW_TYPE_OIC();

            private VIEW_TYPE_OIC() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_OIC);
            }

            public final int hashCode() {
                return 330185424;
            }

            public final String toString() {
                return "VIEW_TYPE_OIC";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemWidget$ViewType$VIEW_TYPE_PRE_SELECT_ITEM;", "Lcom/swiggy/im/v1/ItemWidget$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_PRE_SELECT_ITEM extends ViewType {

            @NotNull
            public static final VIEW_TYPE_PRE_SELECT_ITEM INSTANCE = new VIEW_TYPE_PRE_SELECT_ITEM();

            private VIEW_TYPE_PRE_SELECT_ITEM() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_PRE_SELECT_ITEM);
            }

            public final int hashCode() {
                return 169848673;
            }

            public final String toString() {
                return "VIEW_TYPE_PRE_SELECT_ITEM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemWidget$ViewType$VIEW_TYPE_SHOPPING_LISTS_HALF_CARD;", "Lcom/swiggy/im/v1/ItemWidget$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_SHOPPING_LISTS_HALF_CARD extends ViewType {

            @NotNull
            public static final VIEW_TYPE_SHOPPING_LISTS_HALF_CARD INSTANCE = new VIEW_TYPE_SHOPPING_LISTS_HALF_CARD();

            private VIEW_TYPE_SHOPPING_LISTS_HALF_CARD() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_SHOPPING_LISTS_HALF_CARD);
            }

            public final int hashCode() {
                return 1155686324;
            }

            public final String toString() {
                return "VIEW_TYPE_SHOPPING_LISTS_HALF_CARD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemWidget$ViewType$VIEW_TYPE_SHOPPING_LISTS_SEARCH_PAGE;", "Lcom/swiggy/im/v1/ItemWidget$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_SHOPPING_LISTS_SEARCH_PAGE extends ViewType {

            @NotNull
            public static final VIEW_TYPE_SHOPPING_LISTS_SEARCH_PAGE INSTANCE = new VIEW_TYPE_SHOPPING_LISTS_SEARCH_PAGE();

            private VIEW_TYPE_SHOPPING_LISTS_SEARCH_PAGE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_SHOPPING_LISTS_SEARCH_PAGE);
            }

            public final int hashCode() {
                return -1923112738;
            }

            public final String toString() {
                return "VIEW_TYPE_SHOPPING_LISTS_SEARCH_PAGE";
            }
        }

        private ViewType(int i2) {
            this.f26859a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26686a() {
            return this.f26859a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public ItemWidget() {
        this(null, null, null, false, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 63, null);
    }

    public ItemWidget(Item item, Analytics analytics, @NotNull ViewType viewType, boolean z, double d2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.item = item;
        this.analytics = analytics;
        this.view_type = viewType;
        this.is_available = z;
        this.cart_quantity = d2;
    }
}
