package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CalloutWidget;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/HeaderSection;", "header_section", "", "Lcom/swiggy/gandalf/widgets/v2/CalloutWidgetItem;", "callout_widget_item", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "widget_padding", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/HeaderSection;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/HeaderSection;", "getHeader_section", "()Lcom/swiggy/gandalf/widgets/v2/HeaderSection;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getWidget_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getCallout_widget_item", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CalloutWidget extends Message {

    @NotNull
    public static final ProtoAdapter<CalloutWidget> ADAPTER = new w2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CalloutWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CalloutWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/callout_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CalloutWidgetItem#ADAPTER", jsonName = "calloutWidgetItem", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<CalloutWidgetItem> callout_widget_item;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HeaderSection#ADAPTER", jsonName = "headerSection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final HeaderSection header_section;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "widgetPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Padding widget_padding;

    public CalloutWidget(String str, HeaderSection headerSection, List list, Padding padding, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : headerSection, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : padding, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static CalloutWidget a(CalloutWidget calloutWidget, HeaderSection headerSection, List list, Padding padding, Analytics analytics, ByteString byteString) {
        String str = calloutWidget.widget_id;
        calloutWidget.getClass();
        return new CalloutWidget(str, headerSection, list, padding, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CalloutWidget)) {
            return false;
        }
        CalloutWidget calloutWidget = (CalloutWidget) obj;
        return Intrinsics.e(unknownFields(), calloutWidget.unknownFields()) && Intrinsics.e(this.widget_id, calloutWidget.widget_id) && Intrinsics.e(this.header_section, calloutWidget.header_section) && Intrinsics.e(this.callout_widget_item, calloutWidget.callout_widget_item) && Intrinsics.e(this.widget_padding, calloutWidget.widget_padding) && Intrinsics.e(this.analytics, calloutWidget.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<CalloutWidgetItem> getCallout_widget_item() {
        return this.callout_widget_item;
    }

    public final HeaderSection getHeader_section() {
        return this.header_section;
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
        HeaderSection headerSection = this.header_section;
        int iD = androidx.camera.camera2.internal.l.d((iB + (headerSection != null ? headerSection.hashCode() : 0)) * 37, 37, this.callout_widget_item);
        Padding padding = this.widget_padding;
        int iHashCode = (iD + (padding != null ? padding.hashCode() : 0)) * 37;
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
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        HeaderSection headerSection = this.header_section;
        if (headerSection != null) {
            arrayList.add("header_section=" + headerSection);
        }
        if (!this.callout_widget_item.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("callout_widget_item=", arrayList, this.callout_widget_item);
        }
        Padding padding = this.widget_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("widget_padding=", padding, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "CalloutWidget{", "}", null, 56);
    }

    public CalloutWidget() {
        this(null, null, null, null, null, null, 63, null);
    }

    public CalloutWidget(@NotNull String str, HeaderSection headerSection, @NotNull List<CalloutWidgetItem> list, Padding padding, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.header_section = headerSection;
        this.widget_padding = padding;
        this.analytics = analytics;
        this.callout_widget_item = Internal.immutableCopyOf("callout_widget_item", list);
    }
}
