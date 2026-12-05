package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.messaging.Constants;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b#\u0010\u0018¨\u0006$"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderItemRow;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Badge;", "leading_badge", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", Constants.ScionAnalytics.PARAM_LABEL, "trailing_text", "", "trailing_icon_id", "", "show_divider", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "subtitle", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Badge;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Badge;", "getLeading_badge", "()Lcom/swiggy/gandalf/widgets/v2/Badge;", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getLabel", "()Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getTrailing_text", "Ljava/lang/String;", "getTrailing_icon_id", "()Ljava/lang/String;", "Z", "getShow_divider", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getSubtitle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderItemRow extends Message {

    @NotNull
    public static final ProtoAdapter<OrderItemRow> ADAPTER = new ug(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderItemRow.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OrderItemRow", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_items_callout_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final StylizedText label;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Badge#ADAPTER", jsonName = "leadingBadge", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Badge leading_badge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showDivider", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean show_divider;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final StylizedText subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "trailingIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String trailing_icon_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", jsonName = "trailingText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final StylizedText trailing_text;

    public /* synthetic */ OrderItemRow(Badge badge, StylizedText stylizedText, StylizedText stylizedText2, String str, boolean z, Analytics analytics, StylizedText stylizedText3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : badge, (i2 & 2) != 0 ? null : stylizedText, (i2 & 4) != 0 ? null : stylizedText2, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? null : stylizedText3, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static OrderItemRow a(OrderItemRow orderItemRow, Badge badge, StylizedText stylizedText, StylizedText stylizedText2, Analytics analytics, StylizedText stylizedText3, ByteString byteString) {
        String str = orderItemRow.trailing_icon_id;
        boolean z = orderItemRow.show_divider;
        orderItemRow.getClass();
        return new OrderItemRow(badge, stylizedText, stylizedText2, str, z, analytics, stylizedText3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderItemRow)) {
            return false;
        }
        OrderItemRow orderItemRow = (OrderItemRow) obj;
        return Intrinsics.e(unknownFields(), orderItemRow.unknownFields()) && Intrinsics.e(this.leading_badge, orderItemRow.leading_badge) && Intrinsics.e(this.label, orderItemRow.label) && Intrinsics.e(this.trailing_text, orderItemRow.trailing_text) && Intrinsics.e(this.trailing_icon_id, orderItemRow.trailing_icon_id) && this.show_divider == orderItemRow.show_divider && Intrinsics.e(this.analytics, orderItemRow.analytics) && Intrinsics.e(this.subtitle, orderItemRow.subtitle);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final StylizedText getLabel() {
        return this.label;
    }

    public final Badge getLeading_badge() {
        return this.leading_badge;
    }

    public final boolean getShow_divider() {
        return this.show_divider;
    }

    public final StylizedText getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTrailing_icon_id() {
        return this.trailing_icon_id;
    }

    public final StylizedText getTrailing_text() {
        return this.trailing_text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Badge badge = this.leading_badge;
        int iHashCode2 = (iHashCode + (badge != null ? badge.hashCode() : 0)) * 37;
        StylizedText stylizedText = this.label;
        int iHashCode3 = (iHashCode2 + (stylizedText != null ? stylizedText.hashCode() : 0)) * 37;
        StylizedText stylizedText2 = this.trailing_text;
        int iC = defpackage.w.c(defpackage.w.b((iHashCode3 + (stylizedText2 != null ? stylizedText2.hashCode() : 0)) * 37, 37, this.trailing_icon_id), 37, this.show_divider);
        Analytics analytics = this.analytics;
        int iHashCode4 = (iC + (analytics != null ? analytics.hashCode() : 0)) * 37;
        StylizedText stylizedText3 = this.subtitle;
        int iHashCode5 = iHashCode4 + (stylizedText3 != null ? stylizedText3.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Badge badge = this.leading_badge;
        if (badge != null) {
            arrayList.add("leading_badge=" + badge);
        }
        StylizedText stylizedText = this.label;
        if (stylizedText != null) {
            com.google.android.gms.internal.ads.a.u("label=", stylizedText, arrayList);
        }
        StylizedText stylizedText2 = this.trailing_text;
        if (stylizedText2 != null) {
            com.google.android.gms.internal.ads.a.u("trailing_text=", stylizedText2, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("trailing_icon_id=", Internal.sanitize(this.trailing_icon_id), arrayList);
        com.appsflyer.internal.k.y("show_divider=", arrayList, this.show_divider);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        StylizedText stylizedText3 = this.subtitle;
        if (stylizedText3 != null) {
            com.google.android.gms.internal.ads.a.u("subtitle=", stylizedText3, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "OrderItemRow{", "}", null, 56);
    }

    public OrderItemRow() {
        this(null, null, null, null, false, null, null, null, 255, null);
    }

    public OrderItemRow(Badge badge, StylizedText stylizedText, StylizedText stylizedText2, @NotNull String str, boolean z, Analytics analytics, StylizedText stylizedText3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.leading_badge = badge;
        this.label = stylizedText;
        this.trailing_text = stylizedText2;
        this.trailing_icon_id = str;
        this.show_divider = z;
        this.analytics = analytics;
        this.subtitle = stylizedText3;
    }
}
