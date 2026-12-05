package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bc\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010#R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PageSectionNavigator;", "Lcom/squareup/wire/Message;", "", "", "", "Lcom/swiggy/gandalf/widgets/v2/Tab;", "page_section_map", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "container_style", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "auto_scroll_config", "Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "widget_border_style", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", CollectionLinkProcessor.THEME, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/Map;Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "getAuto_scroll_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "getWidget_border_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getTheme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/Map;", "getPage_section_map", "()Ljava/util/Map;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PageSectionNavigator extends Message {

    @NotNull
    public static final ProtoAdapter<PageSectionNavigator> ADAPTER = new hh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PageSectionNavigator.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig#ADAPTER", jsonName = "autoScrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Layout.AutoScrollConfig auto_scroll_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Layout.ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab#ADAPTER", jsonName = "pageSectionMap", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 0, tag = 1)
    @NotNull
    private final Map<String, Tab> page_section_map;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Layout.Theme theme;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$WidgetBorderStyle#ADAPTER", jsonName = "widgetBorderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Layout.WidgetBorderStyle widget_border_style;

    public /* synthetic */ PageSectionNavigator(Map map, Layout.ContainerStyle containerStyle, Layout.AutoScrollConfig autoScrollConfig, Layout.WidgetBorderStyle widgetBorderStyle, Layout.Theme theme, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? kotlin.collections.p0.c() : map, (i2 & 2) != 0 ? null : containerStyle, (i2 & 4) != 0 ? null : autoScrollConfig, (i2 & 8) != 0 ? null : widgetBorderStyle, (i2 & 16) != 0 ? null : theme, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PageSectionNavigator)) {
            return false;
        }
        PageSectionNavigator pageSectionNavigator = (PageSectionNavigator) obj;
        return Intrinsics.e(unknownFields(), pageSectionNavigator.unknownFields()) && Intrinsics.e(this.page_section_map, pageSectionNavigator.page_section_map) && Intrinsics.e(this.container_style, pageSectionNavigator.container_style) && Intrinsics.e(this.auto_scroll_config, pageSectionNavigator.auto_scroll_config) && Intrinsics.e(this.widget_border_style, pageSectionNavigator.widget_border_style) && Intrinsics.e(this.theme, pageSectionNavigator.theme) && Intrinsics.e(this.analytics, pageSectionNavigator.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Layout.AutoScrollConfig getAuto_scroll_config() {
        return this.auto_scroll_config;
    }

    public final Layout.ContainerStyle getContainer_style() {
        return this.container_style;
    }

    @NotNull
    public final Map<String, Tab> getPage_section_map() {
        return this.page_section_map;
    }

    public final Layout.Theme getTheme() {
        return this.theme;
    }

    public final Layout.WidgetBorderStyle getWidget_border_style() {
        return this.widget_border_style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.activity.a.d(this.page_section_map, unknownFields().hashCode() * 37, 37);
        Layout.ContainerStyle containerStyle = this.container_style;
        int iHashCode = (iD + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        Layout.AutoScrollConfig autoScrollConfig = this.auto_scroll_config;
        int iHashCode2 = (iHashCode + (autoScrollConfig != null ? autoScrollConfig.hashCode() : 0)) * 37;
        Layout.WidgetBorderStyle widgetBorderStyle = this.widget_border_style;
        int iHashCode3 = (iHashCode2 + (widgetBorderStyle != null ? widgetBorderStyle.hashCode() : 0)) * 37;
        Layout.Theme theme = this.theme;
        int iHashCode4 = (iHashCode3 + (theme != null ? theme.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode5 = iHashCode4 + (analytics != null ? analytics.hashCode() : 0);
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
        if (!this.page_section_map.isEmpty()) {
            com.swiggy.assure.v1.x0.A("page_section_map=", this.page_section_map, arrayList);
        }
        Layout.ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            arrayList.add("container_style=" + containerStyle);
        }
        Layout.AutoScrollConfig autoScrollConfig = this.auto_scroll_config;
        if (autoScrollConfig != null) {
            arrayList.add("auto_scroll_config=" + autoScrollConfig);
        }
        Layout.WidgetBorderStyle widgetBorderStyle = this.widget_border_style;
        if (widgetBorderStyle != null) {
            arrayList.add("widget_border_style=" + widgetBorderStyle);
        }
        Layout.Theme theme = this.theme;
        if (theme != null) {
            arrayList.add("theme=" + theme);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "PageSectionNavigator{", "}", null, 56);
    }

    public PageSectionNavigator() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public PageSectionNavigator(@NotNull Map<String, Tab> map, Layout.ContainerStyle containerStyle, Layout.AutoScrollConfig autoScrollConfig, Layout.WidgetBorderStyle widgetBorderStyle, Layout.Theme theme, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.container_style = containerStyle;
        this.auto_scroll_config = autoScrollConfig;
        this.widget_border_style = widgetBorderStyle;
        this.theme = theme;
        this.analytics = analytics;
        this.page_section_map = Internal.immutableCopyOf("page_section_map", map);
    }
}
