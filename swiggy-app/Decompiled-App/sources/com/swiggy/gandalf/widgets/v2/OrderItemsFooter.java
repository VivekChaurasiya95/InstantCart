package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderItemsFooter;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "message", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "button", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/SuperButton;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getMessage", "()Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "getButton", "()Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderItemsFooter extends Message {

    @NotNull
    public static final ProtoAdapter<OrderItemsFooter> ADAPTER = new xg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderItemsFooter.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OrderItemsFooter", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_items_callout_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuperButton#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final SuperButton button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final StylizedText message;

    public /* synthetic */ OrderItemsFooter(StylizedText stylizedText, SuperButton superButton, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : stylizedText, (i2 & 2) != 0 ? null : superButton, (i2 & 4) != 0 ? null : analytics, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderItemsFooter)) {
            return false;
        }
        OrderItemsFooter orderItemsFooter = (OrderItemsFooter) obj;
        return Intrinsics.e(unknownFields(), orderItemsFooter.unknownFields()) && Intrinsics.e(this.message, orderItemsFooter.message) && Intrinsics.e(this.button, orderItemsFooter.button) && Intrinsics.e(this.analytics, orderItemsFooter.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final SuperButton getButton() {
        return this.button;
    }

    public final StylizedText getMessage() {
        return this.message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        StylizedText stylizedText = this.message;
        int iHashCode2 = (iHashCode + (stylizedText != null ? stylizedText.hashCode() : 0)) * 37;
        SuperButton superButton = this.button;
        int iHashCode3 = (iHashCode2 + (superButton != null ? superButton.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode4 = iHashCode3 + (analytics != null ? analytics.hashCode() : 0);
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
        StylizedText stylizedText = this.message;
        if (stylizedText != null) {
            com.google.android.gms.internal.ads.a.u("message=", stylizedText, arrayList);
        }
        SuperButton superButton = this.button;
        if (superButton != null) {
            arrayList.add("button=" + superButton);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "OrderItemsFooter{", "}", null, 56);
    }

    public OrderItemsFooter() {
        this(null, null, null, null, 15, null);
    }

    public OrderItemsFooter(StylizedText stylizedText, SuperButton superButton, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.message = stylizedText;
        this.button = superButton;
        this.analytics = analytics;
    }
}
