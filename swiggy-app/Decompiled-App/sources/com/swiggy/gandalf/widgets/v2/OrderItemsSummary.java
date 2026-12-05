package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderItemsSummary;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", Constants.ScionAnalytics.PARAM_LABEL, "value_", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "show_divider", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/StylizedText;ZLokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getLabel", "()Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getValue_", "getDescription", "Z", "getShow_divider", "()Z", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderItemsSummary extends Message {

    @NotNull
    public static final ProtoAdapter<OrderItemsSummary> ADAPTER = new zg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderItemsSummary.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OrderItemsSummary", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_items_callout_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final StylizedText description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final StylizedText label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showDivider", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean show_divider;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", declaredName = "value", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final StylizedText value_;

    public /* synthetic */ OrderItemsSummary(StylizedText stylizedText, StylizedText stylizedText2, StylizedText stylizedText3, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : stylizedText, (i2 & 2) != 0 ? null : stylizedText2, (i2 & 4) != 0 ? null : stylizedText3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static OrderItemsSummary a(OrderItemsSummary orderItemsSummary, StylizedText stylizedText, StylizedText stylizedText2, StylizedText stylizedText3, ByteString byteString) {
        boolean z = orderItemsSummary.show_divider;
        orderItemsSummary.getClass();
        return new OrderItemsSummary(stylizedText, stylizedText2, stylizedText3, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderItemsSummary)) {
            return false;
        }
        OrderItemsSummary orderItemsSummary = (OrderItemsSummary) obj;
        return Intrinsics.e(unknownFields(), orderItemsSummary.unknownFields()) && Intrinsics.e(this.label, orderItemsSummary.label) && Intrinsics.e(this.value_, orderItemsSummary.value_) && Intrinsics.e(this.description, orderItemsSummary.description) && this.show_divider == orderItemsSummary.show_divider;
    }

    public final StylizedText getDescription() {
        return this.description;
    }

    public final StylizedText getLabel() {
        return this.label;
    }

    public final boolean getShow_divider() {
        return this.show_divider;
    }

    public final StylizedText getValue_() {
        return this.value_;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        StylizedText stylizedText = this.label;
        int iHashCode2 = (iHashCode + (stylizedText != null ? stylizedText.hashCode() : 0)) * 37;
        StylizedText stylizedText2 = this.value_;
        int iHashCode3 = (iHashCode2 + (stylizedText2 != null ? stylizedText2.hashCode() : 0)) * 37;
        StylizedText stylizedText3 = this.description;
        int iHashCode4 = Boolean.hashCode(this.show_divider) + ((iHashCode3 + (stylizedText3 != null ? stylizedText3.hashCode() : 0)) * 37);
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
        StylizedText stylizedText = this.label;
        if (stylizedText != null) {
            com.google.android.gms.internal.ads.a.u("label=", stylizedText, arrayList);
        }
        StylizedText stylizedText2 = this.value_;
        if (stylizedText2 != null) {
            com.google.android.gms.internal.ads.a.u("value_=", stylizedText2, arrayList);
        }
        StylizedText stylizedText3 = this.description;
        if (stylizedText3 != null) {
            com.google.android.gms.internal.ads.a.u("description=", stylizedText3, arrayList);
        }
        com.appsflyer.internal.k.y("show_divider=", arrayList, this.show_divider);
        return CollectionsKt.b0(arrayList, ", ", "OrderItemsSummary{", "}", null, 56);
    }

    public OrderItemsSummary() {
        this(null, null, null, false, null, 31, null);
    }

    public OrderItemsSummary(StylizedText stylizedText, StylizedText stylizedText2, StylizedText stylizedText3, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.label = stylizedText;
        this.value_ = stylizedText2;
        this.description = stylizedText3;
        this.show_divider = z;
    }
}
