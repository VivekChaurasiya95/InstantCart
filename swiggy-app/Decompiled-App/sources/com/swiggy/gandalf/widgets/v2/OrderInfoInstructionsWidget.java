package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\"\u0010\u0017R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderInfoInstructionsWidget;", "Lcom/squareup/wire/Message;", "", "", "id", EntityTileTextContainer.TITLE, "subtitle", "start_image_id", "", "Lcom/swiggy/gandalf/widgets/v2/StatusCard$PillItems;", "pill_items", "Lcom/squareup/wire/AnyMessage;", "delivery_instructions", "footer_text", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "customer_address_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/squareup/wire/AnyMessage;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getStart_image_id", "Lcom/squareup/wire/AnyMessage;", "getDelivery_instructions", "()Lcom/squareup/wire/AnyMessage;", "getFooter_text", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getCustomer_address_id", "Ljava/util/List;", "getPill_items", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderInfoInstructionsWidget extends Message {

    @NotNull
    public static final ProtoAdapter<OrderInfoInstructionsWidget> ADAPTER = new pg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderInfoInstructionsWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OrderInfoInstructionsWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_info_instructions_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "customerAddressId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String customer_address_id;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", jsonName = "deliveryInstructions", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final AnyMessage delivery_instructions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "footerText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String footer_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StatusCard$PillItems#ADAPTER", jsonName = "pillItems", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<StatusCard.PillItems> pill_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "startImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String start_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public OrderInfoInstructionsWidget(String str, String str2, String str3, String str4, List list, AnyMessage anyMessage, String str5, Analytics analytics, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? null : anyMessage, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? null : analytics, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static OrderInfoInstructionsWidget a(OrderInfoInstructionsWidget orderInfoInstructionsWidget, List list, AnyMessage anyMessage, Analytics analytics, ByteString byteString) {
        String str = orderInfoInstructionsWidget.id;
        String str2 = orderInfoInstructionsWidget.title;
        String str3 = orderInfoInstructionsWidget.subtitle;
        String str4 = orderInfoInstructionsWidget.start_image_id;
        String str5 = orderInfoInstructionsWidget.footer_text;
        String str6 = orderInfoInstructionsWidget.customer_address_id;
        orderInfoInstructionsWidget.getClass();
        return new OrderInfoInstructionsWidget(str, str2, str3, str4, list, anyMessage, str5, analytics, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderInfoInstructionsWidget)) {
            return false;
        }
        OrderInfoInstructionsWidget orderInfoInstructionsWidget = (OrderInfoInstructionsWidget) obj;
        return Intrinsics.e(unknownFields(), orderInfoInstructionsWidget.unknownFields()) && Intrinsics.e(this.id, orderInfoInstructionsWidget.id) && Intrinsics.e(this.title, orderInfoInstructionsWidget.title) && Intrinsics.e(this.subtitle, orderInfoInstructionsWidget.subtitle) && Intrinsics.e(this.start_image_id, orderInfoInstructionsWidget.start_image_id) && Intrinsics.e(this.pill_items, orderInfoInstructionsWidget.pill_items) && Intrinsics.e(this.delivery_instructions, orderInfoInstructionsWidget.delivery_instructions) && Intrinsics.e(this.footer_text, orderInfoInstructionsWidget.footer_text) && Intrinsics.e(this.analytics, orderInfoInstructionsWidget.analytics) && Intrinsics.e(this.customer_address_id, orderInfoInstructionsWidget.customer_address_id);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getCustomer_address_id() {
        return this.customer_address_id;
    }

    public final AnyMessage getDelivery_instructions() {
        return this.delivery_instructions;
    }

    @NotNull
    public final String getFooter_text() {
        return this.footer_text;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<StatusCard.PillItems> getPill_items() {
        return this.pill_items;
    }

    @NotNull
    public final String getStart_image_id() {
        return this.start_image_id;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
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
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.title), 37, this.subtitle), 37, this.start_image_id), 37, this.pill_items);
        AnyMessage anyMessage = this.delivery_instructions;
        int iB = defpackage.w.b((iD + (anyMessage != null ? anyMessage.hashCode() : 0)) * 37, 37, this.footer_text);
        Analytics analytics = this.analytics;
        int iHashCode = this.customer_address_id.hashCode() + ((iB + (analytics != null ? analytics.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("start_image_id=", Internal.sanitize(this.start_image_id), arrayList);
        if (!this.pill_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("pill_items=", arrayList, this.pill_items);
        }
        AnyMessage anyMessage = this.delivery_instructions;
        if (anyMessage != null) {
            arrayList.add("delivery_instructions=" + anyMessage);
        }
        com.google.android.gms.internal.ads.a.v("footer_text=", Internal.sanitize(this.footer_text), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("customer_address_id=", Internal.sanitize(this.customer_address_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OrderInfoInstructionsWidget{", "}", null, 56);
    }

    public OrderInfoInstructionsWidget() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public OrderInfoInstructionsWidget(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<StatusCard.PillItems> list, AnyMessage anyMessage, @NotNull String str5, Analytics analytics, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.title = str2;
        this.subtitle = str3;
        this.start_image_id = str4;
        this.delivery_instructions = anyMessage;
        this.footer_text = str5;
        this.analytics = analytics;
        this.customer_address_id = str6;
        this.pill_items = Internal.immutableCopyOf("pill_items", list);
    }
}
