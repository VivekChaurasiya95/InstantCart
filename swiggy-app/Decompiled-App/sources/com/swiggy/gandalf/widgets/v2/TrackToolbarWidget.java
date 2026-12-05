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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0005=>?@AB³\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b$\u0010 R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b%\u0010 R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b\n\u0010'R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b(\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b/\u0010 R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00100\u001a\u0004\b1\u00102R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u00103\u0012\u0004\b6\u00107\u001a\u0004\b4\u00105R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b8\u0010 R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\b:\u0010;R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00109\u001a\u0004\b<\u0010;¨\u0006B"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget;", "Lcom/squareup/wire/Message;", "", "", "status_bar_color", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "toolbar_gradient", EntityTileTextContainer.TITLE, "sub_title", "", "is_dark_theme", "id", "", "order_ids", "Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$HamburgerMenu;", "hamburger_menu", "Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$TopStrip;", "top_strip", "order_id", "Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$ToolTip;", "tool_tip", "Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$OrdersDetail;", "orders_detail", "Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$Order;", "live_orders", "header_image_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$HamburgerMenu;Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$TopStrip;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$ToolTip;Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$OrdersDetail;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getStatus_bar_color", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getToolbar_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getTitle", "getSub_title", "Z", "()Z", "getId", "Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$HamburgerMenu;", "getHamburger_menu", "()Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$HamburgerMenu;", "Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$TopStrip;", "getTop_strip", "()Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$TopStrip;", "getOrder_id", "Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$ToolTip;", "getTool_tip", "()Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$ToolTip;", "Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$OrdersDetail;", "getOrders_detail", "()Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$OrdersDetail;", "getOrders_detail$annotations", "()V", "getHeader_image_url", "Ljava/util/List;", "getOrder_ids", "()Ljava/util/List;", "getLive_orders", "HamburgerMenu", "ToolTip", "OrdersDetail", "Order", "TopStrip", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackToolbarWidget extends Message {

    @NotNull
    public static final ProtoAdapter<TrackToolbarWidget> ADAPTER = new cq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TrackToolbarWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TrackToolbarWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_toolbar_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TrackToolbarWidget$HamburgerMenu#ADAPTER", jsonName = "hamburgerMenu", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final HamburgerMenu hamburger_menu;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerImageUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String header_image_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isDarkTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean is_dark_theme;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TrackToolbarWidget$Order#ADAPTER", jsonName = "liveOrders", label = WireField.Label.REPEATED, schemaIndex = 12, tag = 13)
    @NotNull
    private final List<Order> live_orders;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderIds", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<String> order_ids;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TrackToolbarWidget$OrdersDetail#ADAPTER", jsonName = "ordersDetail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final OrdersDetail orders_detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusBarColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String status_bar_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TrackToolbarWidget$ToolTip#ADAPTER", jsonName = "toolTip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final ToolTip tool_tip;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "toolbarGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final LinearGradient toolbar_gradient;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TrackToolbarWidget$TopStrip#ADAPTER", jsonName = "topStrip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final TopStrip top_strip;

    public TrackToolbarWidget(String str, LinearGradient linearGradient, String str2, String str3, boolean z, String str4, List list, HamburgerMenu hamburgerMenu, TopStrip topStrip, String str5, ToolTip toolTip, OrdersDetail ordersDetail, List list2, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : linearGradient, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? null : hamburgerMenu, (i2 & 256) != 0 ? null : topStrip, (i2 & 512) != 0 ? "" : str5, (i2 & 1024) != 0 ? null : toolTip, (i2 & Barcode.FORMAT_PDF417) == 0 ? ordersDetail : null, (i2 & 4096) != 0 ? EmptyList.f87280a : list2, (i2 & 8192) == 0 ? str6 : "", (i2 & 16384) != 0 ? ByteString.f88811d : byteString);
    }

    public static TrackToolbarWidget a(TrackToolbarWidget trackToolbarWidget, LinearGradient linearGradient, HamburgerMenu hamburgerMenu, TopStrip topStrip, ToolTip toolTip, OrdersDetail ordersDetail, List list, ByteString byteString) {
        String str = trackToolbarWidget.status_bar_color;
        String str2 = trackToolbarWidget.title;
        String str3 = trackToolbarWidget.sub_title;
        boolean z = trackToolbarWidget.is_dark_theme;
        String str4 = trackToolbarWidget.id;
        List<String> list2 = trackToolbarWidget.order_ids;
        String str5 = trackToolbarWidget.order_id;
        String str6 = trackToolbarWidget.header_image_url;
        trackToolbarWidget.getClass();
        return new TrackToolbarWidget(str, linearGradient, str2, str3, z, str4, list2, hamburgerMenu, topStrip, str5, toolTip, ordersDetail, list, str6, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getOrders_detail$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrackToolbarWidget)) {
            return false;
        }
        TrackToolbarWidget trackToolbarWidget = (TrackToolbarWidget) obj;
        return Intrinsics.e(unknownFields(), trackToolbarWidget.unknownFields()) && Intrinsics.e(this.status_bar_color, trackToolbarWidget.status_bar_color) && Intrinsics.e(this.toolbar_gradient, trackToolbarWidget.toolbar_gradient) && Intrinsics.e(this.title, trackToolbarWidget.title) && Intrinsics.e(this.sub_title, trackToolbarWidget.sub_title) && this.is_dark_theme == trackToolbarWidget.is_dark_theme && Intrinsics.e(this.id, trackToolbarWidget.id) && Intrinsics.e(this.order_ids, trackToolbarWidget.order_ids) && Intrinsics.e(this.hamburger_menu, trackToolbarWidget.hamburger_menu) && Intrinsics.e(this.top_strip, trackToolbarWidget.top_strip) && Intrinsics.e(this.order_id, trackToolbarWidget.order_id) && Intrinsics.e(this.tool_tip, trackToolbarWidget.tool_tip) && Intrinsics.e(this.orders_detail, trackToolbarWidget.orders_detail) && Intrinsics.e(this.live_orders, trackToolbarWidget.live_orders) && Intrinsics.e(this.header_image_url, trackToolbarWidget.header_image_url);
    }

    public final HamburgerMenu getHamburger_menu() {
        return this.hamburger_menu;
    }

    @NotNull
    public final String getHeader_image_url() {
        return this.header_image_url;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<Order> getLive_orders() {
        return this.live_orders;
    }

    @NotNull
    public final String getOrder_id() {
        return this.order_id;
    }

    @NotNull
    public final List<String> getOrder_ids() {
        return this.order_ids;
    }

    public final OrdersDetail getOrders_detail() {
        return this.orders_detail;
    }

    @NotNull
    public final String getStatus_bar_color() {
        return this.status_bar_color;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final ToolTip getTool_tip() {
        return this.tool_tip;
    }

    public final LinearGradient getToolbar_gradient() {
        return this.toolbar_gradient;
    }

    public final TopStrip getTop_strip() {
        return this.top_strip;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.status_bar_color);
        LinearGradient linearGradient = this.toolbar_gradient;
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b((iB + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37, 37, this.title), 37, this.sub_title), 37, this.is_dark_theme), 37, this.id), 37, this.order_ids);
        HamburgerMenu hamburgerMenu = this.hamburger_menu;
        int iHashCode = (iD + (hamburgerMenu != null ? hamburgerMenu.hashCode() : 0)) * 37;
        TopStrip topStrip = this.top_strip;
        int iB2 = defpackage.w.b((iHashCode + (topStrip != null ? topStrip.hashCode() : 0)) * 37, 37, this.order_id);
        ToolTip toolTip = this.tool_tip;
        int iHashCode2 = (iB2 + (toolTip != null ? toolTip.hashCode() : 0)) * 37;
        OrdersDetail ordersDetail = this.orders_detail;
        int iHashCode3 = this.header_image_url.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode2 + (ordersDetail != null ? ordersDetail.hashCode() : 0)) * 37, 37, this.live_orders);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    /* JADX INFO: renamed from: is_dark_theme, reason: from getter */
    public final boolean getIs_dark_theme() {
        return this.is_dark_theme;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("status_bar_color=", Internal.sanitize(this.status_bar_color), arrayList);
        LinearGradient linearGradient = this.toolbar_gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("toolbar_gradient=", linearGradient, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        com.appsflyer.internal.k.y("is_dark_theme=", arrayList, this.is_dark_theme);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        if (!this.order_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("order_ids=", Internal.sanitize(this.order_ids), arrayList);
        }
        HamburgerMenu hamburgerMenu = this.hamburger_menu;
        if (hamburgerMenu != null) {
            arrayList.add("hamburger_menu=" + hamburgerMenu);
        }
        TopStrip topStrip = this.top_strip;
        if (topStrip != null) {
            arrayList.add("top_strip=" + topStrip);
        }
        com.google.android.gms.internal.ads.a.v("order_id=", Internal.sanitize(this.order_id), arrayList);
        ToolTip toolTip = this.tool_tip;
        if (toolTip != null) {
            arrayList.add("tool_tip=" + toolTip);
        }
        OrdersDetail ordersDetail = this.orders_detail;
        if (ordersDetail != null) {
            arrayList.add("orders_detail=" + ordersDetail);
        }
        if (!this.live_orders.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("live_orders=", arrayList, this.live_orders);
        }
        com.google.android.gms.internal.ads.a.v("header_image_url=", Internal.sanitize(this.header_image_url), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TrackToolbarWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$OrdersDetail;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$Order;", "orders", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lokio/ByteString;)V", "Ljava/util/List;", "getOrders", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class OrdersDetail extends Message {

        @NotNull
        public static final ProtoAdapter<OrdersDetail> ADAPTER = new fq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrdersDetail.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TrackToolbarWidget.OrdersDetail", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_toolbar_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TrackToolbarWidget$Order#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
        @NotNull
        private final List<Order> orders;

        public OrdersDetail(List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OrdersDetail)) {
                return false;
            }
            OrdersDetail ordersDetail = (OrdersDetail) obj;
            return Intrinsics.e(unknownFields(), ordersDetail.unknownFields()) && Intrinsics.e(this.orders, ordersDetail.orders);
        }

        @NotNull
        public final List<Order> getOrders() {
            return this.orders;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.orders.hashCode() + (unknownFields().hashCode() * 37);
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
            if (!this.orders.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("orders=", arrayList, this.orders);
            }
            return CollectionsKt.b0(arrayList, ", ", "OrdersDetail{", "}", null, 56);
        }

        public OrdersDetail() {
            this(null, null, 3, null);
        }

        public OrdersDetail(@NotNull List<Order> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.orders = Internal.immutableCopyOf("orders", list);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$TopStrip;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "background_gradient", "", "", "comms", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBackground_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Ljava/util/List;", "getComms", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TopStrip extends Message {

        @NotNull
        public static final ProtoAdapter<TopStrip> ADAPTER = new hq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TopStrip.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TrackToolbarWidget.TopStrip", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_toolbar_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "backgroundGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final LinearGradient background_gradient;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
        @NotNull
        private final List<String> comms;

        public TopStrip(LinearGradient linearGradient, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : linearGradient, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static TopStrip a(TopStrip topStrip, LinearGradient linearGradient, ByteString byteString) {
            List<String> list = topStrip.comms;
            topStrip.getClass();
            return new TopStrip(linearGradient, list, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TopStrip)) {
                return false;
            }
            TopStrip topStrip = (TopStrip) obj;
            return Intrinsics.e(unknownFields(), topStrip.unknownFields()) && Intrinsics.e(this.background_gradient, topStrip.background_gradient) && Intrinsics.e(this.comms, topStrip.comms);
        }

        public final LinearGradient getBackground_gradient() {
            return this.background_gradient;
        }

        @NotNull
        public final List<String> getComms() {
            return this.comms;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            LinearGradient linearGradient = this.background_gradient;
            int iHashCode2 = this.comms.hashCode() + ((iHashCode + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37);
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
            LinearGradient linearGradient = this.background_gradient;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("background_gradient=", linearGradient, arrayList);
            }
            if (!this.comms.isEmpty()) {
                com.google.android.gms.internal.ads.a.v("comms=", Internal.sanitize(this.comms), arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "TopStrip{", "}", null, 56);
        }

        public TopStrip() {
            this(null, null, null, 7, null);
        }

        public TopStrip(LinearGradient linearGradient, @NotNull List<String> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.background_gradient = linearGradient;
            this.comms = Internal.immutableCopyOf("comms", list);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$ToolTip;", "Lcom/squareup/wire/Message;", "", "", "image_id", "status_message", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "getStatus_message", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ToolTip extends Message {

        @NotNull
        public static final ProtoAdapter<ToolTip> ADAPTER = new gq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ToolTip.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TrackToolbarWidget.ToolTip", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_toolbar_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String status_message;

        public /* synthetic */ ToolTip(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static ToolTip a(ToolTip toolTip, ByteString byteString) {
            String str = toolTip.image_id;
            String str2 = toolTip.status_message;
            toolTip.getClass();
            return new ToolTip(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ToolTip)) {
                return false;
            }
            ToolTip toolTip = (ToolTip) obj;
            return Intrinsics.e(unknownFields(), toolTip.unknownFields()) && Intrinsics.e(this.image_id, toolTip.image_id) && Intrinsics.e(this.status_message, toolTip.status_message);
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        @NotNull
        public final String getStatus_message() {
            return this.status_message;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.status_message.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image_id);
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
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("status_message=", Internal.sanitize(this.status_message), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ToolTip{", "}", null, 56);
        }

        public ToolTip() {
            this(null, null, null, 7, null);
        }

        public ToolTip(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.image_id = str;
            this.status_message = str2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$Order;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "order_id", "restaurant_name", "Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$HamburgerMenu;", "hamburger_menu", "header_", "tracking_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$HamburgerMenu;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTitle$annotations", "()V", "getOrder_id", "getRestaurant_name", "Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$HamburgerMenu;", "getHamburger_menu", "()Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$HamburgerMenu;", "getHeader_", "getTracking_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Order extends Message {

        @NotNull
        public static final ProtoAdapter<Order> ADAPTER = new eq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Order.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TrackToolbarWidget.Order", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_toolbar_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TrackToolbarWidget$HamburgerMenu#ADAPTER", jsonName = "hamburgerMenu", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final HamburgerMenu hamburger_menu;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String header_;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String order_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = EntityTileTextContainer.RX_NAME, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String restaurant_name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "trackingId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String tracking_id;

        public /* synthetic */ Order(String str, String str2, String str3, HamburgerMenu hamburgerMenu, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : hamburgerMenu, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static Order a(Order order, HamburgerMenu hamburgerMenu, ByteString byteString) {
            String str = order.title;
            String str2 = order.order_id;
            String str3 = order.restaurant_name;
            String str4 = order.header_;
            String str5 = order.tracking_id;
            order.getClass();
            return new Order(str, str2, str3, hamburgerMenu, str4, str5, byteString);
        }

        @kotlin.d
        public static /* synthetic */ void getTitle$annotations() {
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Order)) {
                return false;
            }
            Order order = (Order) obj;
            return Intrinsics.e(unknownFields(), order.unknownFields()) && Intrinsics.e(this.title, order.title) && Intrinsics.e(this.order_id, order.order_id) && Intrinsics.e(this.restaurant_name, order.restaurant_name) && Intrinsics.e(this.hamburger_menu, order.hamburger_menu) && Intrinsics.e(this.header_, order.header_) && Intrinsics.e(this.tracking_id, order.tracking_id);
        }

        public final HamburgerMenu getHamburger_menu() {
            return this.hamburger_menu;
        }

        @NotNull
        public final String getHeader_() {
            return this.header_;
        }

        @NotNull
        public final String getOrder_id() {
            return this.order_id;
        }

        @NotNull
        public final String getRestaurant_name() {
            return this.restaurant_name;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getTracking_id() {
            return this.tracking_id;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.order_id), 37, this.restaurant_name);
            HamburgerMenu hamburgerMenu = this.hamburger_menu;
            int iHashCode = this.tracking_id.hashCode() + defpackage.w.b((iB + (hamburgerMenu != null ? hamburgerMenu.hashCode() : 0)) * 37, 37, this.header_);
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
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            com.google.android.gms.internal.ads.a.v("order_id=", Internal.sanitize(this.order_id), arrayList);
            com.google.android.gms.internal.ads.a.v("restaurant_name=", Internal.sanitize(this.restaurant_name), arrayList);
            HamburgerMenu hamburgerMenu = this.hamburger_menu;
            if (hamburgerMenu != null) {
                arrayList.add("hamburger_menu=" + hamburgerMenu);
            }
            com.google.android.gms.internal.ads.a.v("header_=", Internal.sanitize(this.header_), arrayList);
            com.google.android.gms.internal.ads.a.v("tracking_id=", Internal.sanitize(this.tracking_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Order{", "}", null, 56);
        }

        public Order() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public Order(@NotNull String str, @NotNull String str2, @NotNull String str3, HamburgerMenu hamburgerMenu, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.order_id = str2;
            this.restaurant_name = str3;
            this.hamburger_menu = hamburgerMenu;
            this.header_ = str4;
            this.tracking_id = str5;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackToolbarWidget$HamburgerMenu;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/ActionableInfoItem;", "action_item", "", "separator_color", "background_color", "image_id", "dark_mode_image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getSeparator_color", "()Ljava/lang/String;", "getBackground_color", "getImage_id", "getDark_mode_image_id", "Ljava/util/List;", "getAction_item", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class HamburgerMenu extends Message {

        @NotNull
        public static final ProtoAdapter<HamburgerMenu> ADAPTER = new dq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HamburgerMenu.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TrackToolbarWidget.HamburgerMenu", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_toolbar_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ActionableInfoItem#ADAPTER", jsonName = "actionItem", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
        @NotNull
        private final List<ActionableInfoItem> action_item;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "darkModeImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String dark_mode_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "separatorColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String separator_color;

        public HamburgerMenu(List list, String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static HamburgerMenu a(HamburgerMenu hamburgerMenu, List list, ByteString byteString) {
            String str = hamburgerMenu.separator_color;
            String str2 = hamburgerMenu.background_color;
            String str3 = hamburgerMenu.image_id;
            String str4 = hamburgerMenu.dark_mode_image_id;
            hamburgerMenu.getClass();
            return new HamburgerMenu(list, str, str2, str3, str4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof HamburgerMenu)) {
                return false;
            }
            HamburgerMenu hamburgerMenu = (HamburgerMenu) obj;
            return Intrinsics.e(unknownFields(), hamburgerMenu.unknownFields()) && Intrinsics.e(this.action_item, hamburgerMenu.action_item) && Intrinsics.e(this.separator_color, hamburgerMenu.separator_color) && Intrinsics.e(this.background_color, hamburgerMenu.background_color) && Intrinsics.e(this.image_id, hamburgerMenu.image_id) && Intrinsics.e(this.dark_mode_image_id, hamburgerMenu.dark_mode_image_id);
        }

        @NotNull
        public final List<ActionableInfoItem> getAction_item() {
            return this.action_item;
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        @NotNull
        public final String getDark_mode_image_id() {
            return this.dark_mode_image_id;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        @NotNull
        public final String getSeparator_color() {
            return this.separator_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.dark_mode_image_id.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.action_item), 37, this.separator_color), 37, this.background_color), 37, this.image_id);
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
            if (!this.action_item.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("action_item=", arrayList, this.action_item);
            }
            com.google.android.gms.internal.ads.a.v("separator_color=", Internal.sanitize(this.separator_color), arrayList);
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("dark_mode_image_id=", Internal.sanitize(this.dark_mode_image_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "HamburgerMenu{", "}", null, 56);
        }

        public HamburgerMenu() {
            this(null, null, null, null, null, null, 63, null);
        }

        public HamburgerMenu(@NotNull List<ActionableInfoItem> list, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.separator_color = str;
            this.background_color = str2;
            this.image_id = str3;
            this.dark_mode_image_id = str4;
            this.action_item = Internal.immutableCopyOf("action_item", list);
        }
    }

    public TrackToolbarWidget() {
        this(null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    public TrackToolbarWidget(@NotNull String str, LinearGradient linearGradient, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, @NotNull List<String> list, HamburgerMenu hamburgerMenu, TopStrip topStrip, @NotNull String str5, ToolTip toolTip, OrdersDetail ordersDetail, @NotNull List<Order> list2, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_bar_color = str;
        this.toolbar_gradient = linearGradient;
        this.title = str2;
        this.sub_title = str3;
        this.is_dark_theme = z;
        this.id = str4;
        this.hamburger_menu = hamburgerMenu;
        this.top_strip = topStrip;
        this.order_id = str5;
        this.tool_tip = toolTip;
        this.orders_detail = ordersDetail;
        this.header_image_url = str6;
        this.order_ids = Internal.immutableCopyOf("order_ids", list);
        this.live_orders = Internal.immutableCopyOf("live_orders", list2);
    }
}
