package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u00010Bs\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010*\u001a\u0004\b+\u0010,R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContainerWithElements;", "Lcom/squareup/wire/Message;", "", "", "Lcom/squareup/wire/AnyMessage;", "elements", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "Lcom/swiggy/gandalf/widgets/v2/Container$Background;", "overlay", "Lcom/swiggy/gandalf/widgets/v2/ContainerWithElements$ColumnsConfig;", "columns_config", "Lcom/swiggy/gandalf/widgets/v2/GestureConfig;", "gesture_config", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Layout;Lcom/swiggy/gandalf/widgets/v2/Container$Background;Lcom/swiggy/gandalf/widgets/v2/ContainerWithElements$ColumnsConfig;Lcom/swiggy/gandalf/widgets/v2/GestureConfig;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/swiggy/gandalf/widgets/v2/Container$Background;", "getOverlay", "()Lcom/swiggy/gandalf/widgets/v2/Container$Background;", "Lcom/swiggy/gandalf/widgets/v2/ContainerWithElements$ColumnsConfig;", "getColumns_config", "()Lcom/swiggy/gandalf/widgets/v2/ContainerWithElements$ColumnsConfig;", "Lcom/swiggy/gandalf/widgets/v2/GestureConfig;", "getGesture_config", "()Lcom/swiggy/gandalf/widgets/v2/GestureConfig;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Ljava/util/List;", "getElements", "()Ljava/util/List;", "ColumnsConfig", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ContainerWithElements extends Message {

    @NotNull
    public static final ProtoAdapter<ContainerWithElements> ADAPTER = new d4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ContainerWithElements.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ContainerWithElements", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/container.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerWithElements$ColumnsConfig#ADAPTER", jsonName = "columnsConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ColumnsConfig columns_config;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<AnyMessage> elements;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GestureConfig#ADAPTER", jsonName = "gestureConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final GestureConfig gesture_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Layout layout;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$Background#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Container.Background overlay;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String widget_id;

    public ContainerWithElements(List list, Layout layout, Container.Background background, ColumnsConfig columnsConfig, GestureConfig gestureConfig, Analytics analytics, String str, ScrollAnchor scrollAnchor, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : layout, (i2 & 4) != 0 ? null : background, (i2 & 8) != 0 ? null : columnsConfig, (i2 & 16) != 0 ? null : gestureConfig, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? "" : str, (i2 & 128) != 0 ? null : scrollAnchor, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static ContainerWithElements a(ContainerWithElements containerWithElements, List list, Layout layout, Container.Background background, ColumnsConfig columnsConfig, GestureConfig gestureConfig, Analytics analytics, ScrollAnchor scrollAnchor, ByteString byteString) {
        String str = containerWithElements.widget_id;
        containerWithElements.getClass();
        return new ContainerWithElements(list, layout, background, columnsConfig, gestureConfig, analytics, str, scrollAnchor, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContainerWithElements)) {
            return false;
        }
        ContainerWithElements containerWithElements = (ContainerWithElements) obj;
        return Intrinsics.e(unknownFields(), containerWithElements.unknownFields()) && Intrinsics.e(this.elements, containerWithElements.elements) && Intrinsics.e(this.layout, containerWithElements.layout) && Intrinsics.e(this.overlay, containerWithElements.overlay) && Intrinsics.e(this.columns_config, containerWithElements.columns_config) && Intrinsics.e(this.gesture_config, containerWithElements.gesture_config) && Intrinsics.e(this.analytics, containerWithElements.analytics) && Intrinsics.e(this.widget_id, containerWithElements.widget_id) && Intrinsics.e(this.scroll_anchor, containerWithElements.scroll_anchor);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final ColumnsConfig getColumns_config() {
        return this.columns_config;
    }

    @NotNull
    public final List<AnyMessage> getElements() {
        return this.elements;
    }

    public final GestureConfig getGesture_config() {
        return this.gesture_config;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final Container.Background getOverlay() {
        return this.overlay;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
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
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.elements);
        Layout layout = this.layout;
        int iHashCode = (iD + (layout != null ? layout.hashCode() : 0)) * 37;
        Container.Background background = this.overlay;
        int iHashCode2 = (iHashCode + (background != null ? background.hashCode() : 0)) * 37;
        ColumnsConfig columnsConfig = this.columns_config;
        int iHashCode3 = (iHashCode2 + (columnsConfig != null ? columnsConfig.hashCode() : 0)) * 37;
        GestureConfig gestureConfig = this.gesture_config;
        int iHashCode4 = (iHashCode3 + (gestureConfig != null ? gestureConfig.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iB = defpackage.w.b((iHashCode4 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.widget_id);
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode5 = iB + (scrollAnchor != null ? scrollAnchor.hashCode() : 0);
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
        if (!this.elements.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("elements=", arrayList, this.elements);
        }
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        Container.Background background = this.overlay;
        if (background != null) {
            arrayList.add("overlay=" + background);
        }
        ColumnsConfig columnsConfig = this.columns_config;
        if (columnsConfig != null) {
            arrayList.add("columns_config=" + columnsConfig);
        }
        GestureConfig gestureConfig = this.gesture_config;
        if (gestureConfig != null) {
            arrayList.add("gesture_config=" + gestureConfig);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        return CollectionsKt.b0(arrayList, ", ", "ContainerWithElements{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContainerWithElements$ColumnsConfig;", "Lcom/squareup/wire/Message;", "", "", "default", "min", "max", "Lokio/ByteString;", "unknownFields", "<init>", "(IIILokio/ByteString;)V", "I", "getDefault", "()I", "getMin", "getMax", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ColumnsConfig extends Message {

        @NotNull
        public static final ProtoAdapter<ColumnsConfig> ADAPTER = new c4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ColumnsConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ContainerWithElements.ColumnsConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/container.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final int default;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int max;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int min;

        public /* synthetic */ ColumnsConfig(int i2, int i3, int i4, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? 0 : i4, (i5 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static ColumnsConfig a(ColumnsConfig columnsConfig, ByteString byteString) {
            int i2 = columnsConfig.default;
            int i3 = columnsConfig.min;
            int i4 = columnsConfig.max;
            columnsConfig.getClass();
            return new ColumnsConfig(i2, i3, i4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ColumnsConfig)) {
                return false;
            }
            ColumnsConfig columnsConfig = (ColumnsConfig) obj;
            return Intrinsics.e(unknownFields(), columnsConfig.unknownFields()) && this.default == columnsConfig.default && this.min == columnsConfig.min && this.max == columnsConfig.max;
        }

        public final int getDefault() {
            return this.default;
        }

        public final int getMax() {
            return this.max;
        }

        public final int getMin() {
            return this.min;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Integer.hashCode(this.max) + androidx.camera.camera2.internal.l.b(this.min, androidx.camera.camera2.internal.l.b(this.default, unknownFields().hashCode() * 37, 37), 37);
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
            com.appsflyer.internal.k.q(this.default, "default=", arrayList);
            com.appsflyer.internal.k.q(this.min, "min=", arrayList);
            com.appsflyer.internal.k.q(this.max, "max=", arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ColumnsConfig{", "}", null, 56);
        }

        public ColumnsConfig() {
            this(0, 0, 0, null, 15, null);
        }

        public ColumnsConfig(int i2, int i3, int i4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.default = i2;
            this.min = i3;
            this.max = i4;
        }
    }

    public ContainerWithElements() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public ContainerWithElements(@NotNull List<AnyMessage> list, Layout layout, Container.Background background, ColumnsConfig columnsConfig, GestureConfig gestureConfig, Analytics analytics, @NotNull String str, ScrollAnchor scrollAnchor, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.layout = layout;
        this.overlay = background;
        this.columns_config = columnsConfig;
        this.gesture_config = gestureConfig;
        this.analytics = analytics;
        this.widget_id = str;
        this.scroll_anchor = scrollAnchor;
        this.elements = Internal.immutableCopyOf("elements", list);
    }
}
