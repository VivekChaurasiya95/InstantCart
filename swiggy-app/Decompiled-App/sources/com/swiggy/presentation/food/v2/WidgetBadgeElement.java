package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.DynamicWidget;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetBadgeElement;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "badge", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "getBadge", "()Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WidgetBadgeElement extends Message {

    @NotNull
    public static final ProtoAdapter<WidgetBadgeElement> ADAPTER = new ce(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(WidgetBadgeElement.class), "type.googleapis.com/swiggy.presentation.food.v2.WidgetBadgeElement", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/widget_badge_element.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicWidget#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final DynamicWidget badge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    public /* synthetic */ WidgetBadgeElement(String str, DynamicWidget dynamicWidget, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : dynamicWidget, (i2 & 4) != 0 ? null : analytics, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static WidgetBadgeElement a(WidgetBadgeElement widgetBadgeElement, DynamicWidget dynamicWidget, Analytics analytics, ByteString byteString) {
        String str = widgetBadgeElement.id;
        widgetBadgeElement.getClass();
        return new WidgetBadgeElement(str, dynamicWidget, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WidgetBadgeElement)) {
            return false;
        }
        WidgetBadgeElement widgetBadgeElement = (WidgetBadgeElement) obj;
        return Intrinsics.e(unknownFields(), widgetBadgeElement.unknownFields()) && Intrinsics.e(this.id, widgetBadgeElement.id) && Intrinsics.e(this.badge, widgetBadgeElement.badge) && Intrinsics.e(this.analytics, widgetBadgeElement.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final DynamicWidget getBadge() {
        return this.badge;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        DynamicWidget dynamicWidget = this.badge;
        int iHashCode = (iB + (dynamicWidget != null ? dynamicWidget.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode2 = iHashCode + (analytics != null ? analytics.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        DynamicWidget dynamicWidget = this.badge;
        if (dynamicWidget != null) {
            arrayList.add("badge=" + dynamicWidget);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "WidgetBadgeElement{", "}", null, 56);
    }

    public WidgetBadgeElement() {
        this(null, null, null, null, 15, null);
    }

    public WidgetBadgeElement(@NotNull String str, DynamicWidget dynamicWidget, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.badge = dynamicWidget;
        this.analytics = analytics;
    }
}
