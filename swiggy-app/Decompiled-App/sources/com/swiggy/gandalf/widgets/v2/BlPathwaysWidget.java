package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B]\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b!\u0010\u0016R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "", "Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidgetItem;", FirebaseAnalytics.Param.ITEMS, "", "max_text_length", "min_tabs_count", "Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType;", "view_type", "", "default_landing", AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;IILcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType;ZLjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "I", "getMax_text_length", "()I", "getMin_tabs_count", "Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType;", "getView_type", "()Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType;", "Z", "getDefault_landing", "()Z", "getReason", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "ViewType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BlPathwaysWidget extends Message {

    @NotNull
    public static final ProtoAdapter<BlPathwaysWidget> ADAPTER = new a1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BlPathwaysWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BlPathwaysWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bl_pathways_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "defaultLanding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean default_landing;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BlPathwaysWidgetItem#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<BlPathwaysWidgetItem> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxTextLength", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int max_text_length;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minTabsCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int min_tabs_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String reason;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BlPathwaysWidget$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final ViewType view_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    public BlPathwaysWidget(String str, List list, int i2, int i3, ViewType viewType, boolean z, String str2, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? EmptyList.f87280a : list, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i4 & 32) != 0 ? false : z, (i4 & 64) != 0 ? "" : str2, (i4 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static BlPathwaysWidget a(BlPathwaysWidget blPathwaysWidget, List list, ByteString byteString) {
        String str = blPathwaysWidget.widget_id;
        int i2 = blPathwaysWidget.max_text_length;
        int i3 = blPathwaysWidget.min_tabs_count;
        ViewType viewType = blPathwaysWidget.view_type;
        boolean z = blPathwaysWidget.default_landing;
        String str2 = blPathwaysWidget.reason;
        blPathwaysWidget.getClass();
        return new BlPathwaysWidget(str, list, i2, i3, viewType, z, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BlPathwaysWidget)) {
            return false;
        }
        BlPathwaysWidget blPathwaysWidget = (BlPathwaysWidget) obj;
        return Intrinsics.e(unknownFields(), blPathwaysWidget.unknownFields()) && Intrinsics.e(this.widget_id, blPathwaysWidget.widget_id) && Intrinsics.e(this.items, blPathwaysWidget.items) && this.max_text_length == blPathwaysWidget.max_text_length && this.min_tabs_count == blPathwaysWidget.min_tabs_count && Intrinsics.e(this.view_type, blPathwaysWidget.view_type) && this.default_landing == blPathwaysWidget.default_landing && Intrinsics.e(this.reason, blPathwaysWidget.reason);
    }

    public final boolean getDefault_landing() {
        return this.default_landing;
    }

    @NotNull
    public final List<BlPathwaysWidgetItem> getItems() {
        return this.items;
    }

    public final int getMax_text_length() {
        return this.max_text_length;
    }

    public final int getMin_tabs_count() {
        return this.min_tabs_count;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final ViewType getView_type() {
        return this.view_type;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.reason.hashCode() + defpackage.w.c((this.view_type.hashCode() + androidx.camera.camera2.internal.l.b(this.min_tabs_count, androidx.camera.camera2.internal.l.b(this.max_text_length, androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.widget_id), 37, this.items), 37), 37)) * 37, 37, this.default_landing);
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
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        com.appsflyer.internal.k.q(this.max_text_length, "max_text_length=", arrayList);
        com.appsflyer.internal.k.q(this.min_tabs_count, "min_tabs_count=", arrayList);
        arrayList.add("view_type=" + this.view_type);
        com.appsflyer.internal.k.y("default_landing=", arrayList, this.default_landing);
        com.google.android.gms.internal.ads.a.v("reason=", Internal.sanitize(this.reason), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "BlPathwaysWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_HORIZONTAL", "VIEW_TYPE_VERTICAL", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType$VIEW_TYPE_HORIZONTAL;", "Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType$VIEW_TYPE_VERTICAL;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new b1(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26685a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

            @Override // com.swiggy.gandalf.widgets.v2.BlPathwaysWidget.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27117a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType$VIEW_TYPE_HORIZONTAL;", "Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_HORIZONTAL extends ViewType {

            @NotNull
            public static final VIEW_TYPE_HORIZONTAL INSTANCE = new VIEW_TYPE_HORIZONTAL();

            private VIEW_TYPE_HORIZONTAL() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_HORIZONTAL);
            }

            public final int hashCode() {
                return -86647670;
            }

            public final String toString() {
                return "VIEW_TYPE_HORIZONTAL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -185081039;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType$VIEW_TYPE_VERTICAL;", "Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidget$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_VERTICAL extends ViewType {

            @NotNull
            public static final VIEW_TYPE_VERTICAL INSTANCE = new VIEW_TYPE_VERTICAL();

            private VIEW_TYPE_VERTICAL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_VERTICAL);
            }

            public final int hashCode() {
                return 244489564;
            }

            public final String toString() {
                return "VIEW_TYPE_VERTICAL";
            }
        }

        private ViewType(int i2) {
            this.f26685a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            if (i2 == 0) {
                return VIEW_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : VIEW_TYPE_VERTICAL.INSTANCE;
            }
            return VIEW_TYPE_HORIZONTAL.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27117a() {
            return this.f26685a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public BlPathwaysWidget() {
        this(null, null, 0, 0, null, false, null, null, 255, null);
    }

    public BlPathwaysWidget(@NotNull String str, @NotNull List<BlPathwaysWidgetItem> list, int i2, int i3, @NotNull ViewType viewType, boolean z, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.max_text_length = i2;
        this.min_tabs_count = i3;
        this.view_type = viewType;
        this.default_landing = z;
        this.reason = str2;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
    }
}
