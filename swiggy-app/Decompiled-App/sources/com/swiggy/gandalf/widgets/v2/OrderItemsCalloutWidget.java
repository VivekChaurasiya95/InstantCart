package com.swiggy.gandalf.widgets.v2;

import com.appsflyer.AdRevenueScheme;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u00010Bq\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010*\u001a\u0004\b+\u0010,R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/OrderItemsHeader;", "header_", "", "Lcom/swiggy/gandalf/widgets/v2/CalloutItemGroup;", "item_groups", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsSummary;", in.swiggy.android.tejas.oldapi.models.order.t.TYPE_SUMMARY, "Lcom/swiggy/gandalf/widgets/v2/OrderItemsFooter;", "footer", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "widget_padding", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement;", AdRevenueScheme.PLACEMENT, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/OrderItemsHeader;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/OrderItemsSummary;Lcom/swiggy/gandalf/widgets/v2/OrderItemsFooter;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsHeader;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/OrderItemsHeader;", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsSummary;", "getSummary", "()Lcom/swiggy/gandalf/widgets/v2/OrderItemsSummary;", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsFooter;", "getFooter", "()Lcom/swiggy/gandalf/widgets/v2/OrderItemsFooter;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getWidget_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement;", "getPlacement", "()Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement;", "Ljava/util/List;", "getItem_groups", "()Ljava/util/List;", "Placement", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderItemsCalloutWidget extends Message {

    @NotNull
    public static final ProtoAdapter<OrderItemsCalloutWidget> ADAPTER = new vg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderItemsCalloutWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OrderItemsCalloutWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_items_callout_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderItemsFooter#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final OrderItemsFooter footer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderItemsHeader#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final OrderItemsHeader header_;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CalloutItemGroup#ADAPTER", jsonName = "itemGroups", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<CalloutItemGroup> item_groups;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderItemsCalloutWidget$Placement#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final Placement placement;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderItemsSummary#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final OrderItemsSummary summary;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "widgetPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Padding widget_padding;

    public OrderItemsCalloutWidget(String str, OrderItemsHeader orderItemsHeader, List list, OrderItemsSummary orderItemsSummary, OrderItemsFooter orderItemsFooter, Padding padding, Analytics analytics, Placement placement, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : orderItemsHeader, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : orderItemsSummary, (i2 & 16) != 0 ? null : orderItemsFooter, (i2 & 32) != 0 ? null : padding, (i2 & 64) != 0 ? null : analytics, (i2 & 128) != 0 ? Placement.PLACEMENT_INVALID.INSTANCE : placement, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static OrderItemsCalloutWidget a(OrderItemsCalloutWidget orderItemsCalloutWidget, OrderItemsHeader orderItemsHeader, List list, OrderItemsSummary orderItemsSummary, OrderItemsFooter orderItemsFooter, Padding padding, Analytics analytics, ByteString byteString) {
        String str = orderItemsCalloutWidget.widget_id;
        Placement placement = orderItemsCalloutWidget.placement;
        orderItemsCalloutWidget.getClass();
        return new OrderItemsCalloutWidget(str, orderItemsHeader, list, orderItemsSummary, orderItemsFooter, padding, analytics, placement, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderItemsCalloutWidget)) {
            return false;
        }
        OrderItemsCalloutWidget orderItemsCalloutWidget = (OrderItemsCalloutWidget) obj;
        return Intrinsics.e(unknownFields(), orderItemsCalloutWidget.unknownFields()) && Intrinsics.e(this.widget_id, orderItemsCalloutWidget.widget_id) && Intrinsics.e(this.header_, orderItemsCalloutWidget.header_) && Intrinsics.e(this.item_groups, orderItemsCalloutWidget.item_groups) && Intrinsics.e(this.summary, orderItemsCalloutWidget.summary) && Intrinsics.e(this.footer, orderItemsCalloutWidget.footer) && Intrinsics.e(this.widget_padding, orderItemsCalloutWidget.widget_padding) && Intrinsics.e(this.analytics, orderItemsCalloutWidget.analytics) && Intrinsics.e(this.placement, orderItemsCalloutWidget.placement);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final OrderItemsFooter getFooter() {
        return this.footer;
    }

    public final OrderItemsHeader getHeader_() {
        return this.header_;
    }

    @NotNull
    public final List<CalloutItemGroup> getItem_groups() {
        return this.item_groups;
    }

    @NotNull
    public final Placement getPlacement() {
        return this.placement;
    }

    public final OrderItemsSummary getSummary() {
        return this.summary;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final Padding getWidget_padding() {
        return this.widget_padding;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.widget_id);
        OrderItemsHeader orderItemsHeader = this.header_;
        int iD = androidx.camera.camera2.internal.l.d((iB + (orderItemsHeader != null ? orderItemsHeader.hashCode() : 0)) * 37, 37, this.item_groups);
        OrderItemsSummary orderItemsSummary = this.summary;
        int iHashCode = (iD + (orderItemsSummary != null ? orderItemsSummary.hashCode() : 0)) * 37;
        OrderItemsFooter orderItemsFooter = this.footer;
        int iHashCode2 = (iHashCode + (orderItemsFooter != null ? orderItemsFooter.hashCode() : 0)) * 37;
        Padding padding = this.widget_padding;
        int iHashCode3 = (iHashCode2 + (padding != null ? padding.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode4 = this.placement.hashCode() + ((iHashCode3 + (analytics != null ? analytics.hashCode() : 0)) * 37);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        OrderItemsHeader orderItemsHeader = this.header_;
        if (orderItemsHeader != null) {
            arrayList.add("header_=" + orderItemsHeader);
        }
        if (!this.item_groups.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("item_groups=", arrayList, this.item_groups);
        }
        OrderItemsSummary orderItemsSummary = this.summary;
        if (orderItemsSummary != null) {
            arrayList.add("summary=" + orderItemsSummary);
        }
        OrderItemsFooter orderItemsFooter = this.footer;
        if (orderItemsFooter != null) {
            arrayList.add("footer=" + orderItemsFooter);
        }
        Padding padding = this.widget_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("widget_padding=", padding, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        arrayList.add("placement=" + this.placement);
        return CollectionsKt.b0(arrayList, ", ", "OrderItemsCalloutWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "PLACEMENT_INVALID", "PLACEMENT_MAP_CARD", "PLACEMENT_LIST", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement$PLACEMENT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement$PLACEMENT_LIST;", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement$PLACEMENT_MAP_CARD;", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Placement implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Placement> ADAPTER = new wg(kotlin.jvm.internal.q.a(Placement.class), Syntax.PROTO_3, PLACEMENT_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26772a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement$PLACEMENT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class PLACEMENT_INVALID extends Placement {

            @NotNull
            public static final PLACEMENT_INVALID INSTANCE = new PLACEMENT_INVALID();

            private PLACEMENT_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof PLACEMENT_INVALID);
            }

            public final int hashCode() {
                return -1337258235;
            }

            public final String toString() {
                return "PLACEMENT_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement$PLACEMENT_LIST;", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class PLACEMENT_LIST extends Placement {

            @NotNull
            public static final PLACEMENT_LIST INSTANCE = new PLACEMENT_LIST();

            private PLACEMENT_LIST() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof PLACEMENT_LIST);
            }

            public final int hashCode() {
                return -1157933520;
            }

            public final String toString() {
                return "PLACEMENT_LIST";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement$PLACEMENT_MAP_CARD;", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class PLACEMENT_MAP_CARD extends Placement {

            @NotNull
            public static final PLACEMENT_MAP_CARD INSTANCE = new PLACEMENT_MAP_CARD();

            private PLACEMENT_MAP_CARD() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof PLACEMENT_MAP_CARD);
            }

            public final int hashCode() {
                return 1078983877;
            }

            public final String toString() {
                return "PLACEMENT_MAP_CARD";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/OrderItemsCalloutWidget$Placement;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Placement {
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

            @Override // com.swiggy.gandalf.widgets.v2.OrderItemsCalloutWidget.Placement, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26772a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Placement(int i2) {
            this.f26772a = i2;
        }

        @NotNull
        public static final Placement fromValue(int i2) {
            if (i2 == 0) {
                return PLACEMENT_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : PLACEMENT_LIST.INSTANCE;
            }
            return PLACEMENT_MAP_CARD.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26772a() {
            return this.f26772a;
        }

        public /* synthetic */ Placement(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public OrderItemsCalloutWidget() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public OrderItemsCalloutWidget(@NotNull String str, OrderItemsHeader orderItemsHeader, @NotNull List<CalloutItemGroup> list, OrderItemsSummary orderItemsSummary, OrderItemsFooter orderItemsFooter, Padding padding, Analytics analytics, @NotNull Placement placement, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.header_ = orderItemsHeader;
        this.summary = orderItemsSummary;
        this.footer = orderItemsFooter;
        this.widget_padding = padding;
        this.analytics = analytics;
        this.placement = placement;
        this.item_groups = Internal.immutableCopyOf("item_groups", list);
    }
}
