package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.assure.v1.MultiCategoryCard;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.Relevance;
import com.swiggy.gandalf.widgets.v2.Tab;
import com.swiggy.im.v1.DynamicCard;
import com.swiggy.im.v1.ItemCollectionCard;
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
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0005RSTUVBÙ\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\f\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\f\u0012\b\b\u0002\u0010\u001a\u001a\u00020\f\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b1\u00102R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u0014\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00100\u001a\u0004\b9\u00102R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u0019\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00100\u001a\u0004\b@\u00102R\u001a\u0010\u001a\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u00100\u001a\u0004\bA\u00102R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u001e\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010E\u001a\u0004\bF\u0010GR\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010H\u001a\u0004\bI\u0010JR\u001c\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010K\u001a\u0004\bL\u0010MR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010N\u001a\u0004\bO\u0010PR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010N\u001a\u0004\bQ\u0010P¨\u0006W"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "", "Lcom/swiggy/gandalf/widgets/v2/Tab;", "tabs", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "widget_theme", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "widget_separator_config", "", "id", "Lcom/swiggy/presentation/food/v2/StackedWidget$InfoWithStyle;", "info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle;", "tab_style", "background_asset_id", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "view_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "entity_id", "entity_type", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "container_style", "", "change_tabs_on_scroll", "Lcom/swiggy/gandalf/widgets/v2/Layout$CustomStyle;", "custom_style", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "background_gradient", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Header;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle;Ljava/lang/String;Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;ZLcom/swiggy/gandalf/widgets/v2/Layout$CustomStyle;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getWidget_theme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "getWidget_separator_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle;", "getTab_style", "()Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle;", "getBackground_asset_id", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "getView_type", "()Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getEntity_id", "getEntity_type", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "Z", "getChange_tabs_on_scroll", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Layout$CustomStyle;", "getCustom_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CustomStyle;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBackground_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Ljava/util/List;", "getTabs", "()Ljava/util/List;", "getInfo", "InfoWithStyle", "StackedDetails", "CtaDetail", "TabStyle", "TabType", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidget extends Message {

    @NotNull
    public static final ProtoAdapter<StackedWidget> ADAPTER = new nb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedWidget.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidget", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String background_asset_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "backgroundGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final LinearGradient background_gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "changeTabsOnScroll", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final boolean change_tabs_on_scroll;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final Layout.ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CustomStyle#ADAPTER", jsonName = "customStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final Layout.CustomStyle custom_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Header header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidget$InfoWithStyle#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<InfoWithStyle> info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidget$TabStyle#ADAPTER", jsonName = "tabStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final TabStyle tab_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Tab> tabs;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final ItemCollectionCard.ViewType view_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$SeparatorConfig#ADAPTER", jsonName = "widgetSeparatorConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Layout.SeparatorConfig widget_separator_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", jsonName = "widgetTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Layout.Theme widget_theme;

    public StackedWidget(Header header, List list, Layout.Theme theme, Layout.SeparatorConfig separatorConfig, String str, List list2, Analytics analytics, TabStyle tabStyle, String str2, ItemCollectionCard.ViewType viewType, FrequencyCapping frequencyCapping, String str3, String str4, Layout.ContainerStyle containerStyle, boolean z, Layout.CustomStyle customStyle, LinearGradient linearGradient, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : theme, (i2 & 8) != 0 ? null : separatorConfig, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? EmptyList.f87280a : list2, (i2 & 64) != 0 ? null : analytics, (i2 & 128) != 0 ? null : tabStyle, (i2 & 256) != 0 ? "" : str2, (i2 & 512) != 0 ? ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 1024) != 0 ? null : frequencyCapping, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str3, (i2 & 4096) == 0 ? str4 : "", (i2 & 8192) != 0 ? null : containerStyle, (i2 & 16384) != 0 ? false : z, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : customStyle, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : linearGradient, (i2 & 131072) != 0 ? ByteString.f88811d : byteString);
    }

    public static StackedWidget a(StackedWidget stackedWidget, Header header, List list, Layout.Theme theme, Layout.SeparatorConfig separatorConfig, List list2, Analytics analytics, TabStyle tabStyle, FrequencyCapping frequencyCapping, Layout.ContainerStyle containerStyle, Layout.CustomStyle customStyle, LinearGradient linearGradient, ByteString byteString) {
        String str = stackedWidget.id;
        String str2 = stackedWidget.background_asset_id;
        ItemCollectionCard.ViewType viewType = stackedWidget.view_type;
        String str3 = stackedWidget.entity_id;
        String str4 = stackedWidget.entity_type;
        boolean z = stackedWidget.change_tabs_on_scroll;
        stackedWidget.getClass();
        return new StackedWidget(header, list, theme, separatorConfig, str, list2, analytics, tabStyle, str2, viewType, frequencyCapping, str3, str4, containerStyle, z, customStyle, linearGradient, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedWidget)) {
            return false;
        }
        StackedWidget stackedWidget = (StackedWidget) obj;
        return Intrinsics.e(unknownFields(), stackedWidget.unknownFields()) && Intrinsics.e(this.header_, stackedWidget.header_) && Intrinsics.e(this.tabs, stackedWidget.tabs) && Intrinsics.e(this.widget_theme, stackedWidget.widget_theme) && Intrinsics.e(this.widget_separator_config, stackedWidget.widget_separator_config) && Intrinsics.e(this.id, stackedWidget.id) && Intrinsics.e(this.info, stackedWidget.info) && Intrinsics.e(this.analytics, stackedWidget.analytics) && Intrinsics.e(this.tab_style, stackedWidget.tab_style) && Intrinsics.e(this.background_asset_id, stackedWidget.background_asset_id) && Intrinsics.e(this.view_type, stackedWidget.view_type) && Intrinsics.e(this.frequency_capping, stackedWidget.frequency_capping) && Intrinsics.e(this.entity_id, stackedWidget.entity_id) && Intrinsics.e(this.entity_type, stackedWidget.entity_type) && Intrinsics.e(this.container_style, stackedWidget.container_style) && this.change_tabs_on_scroll == stackedWidget.change_tabs_on_scroll && Intrinsics.e(this.custom_style, stackedWidget.custom_style) && Intrinsics.e(this.background_gradient, stackedWidget.background_gradient);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBackground_asset_id() {
        return this.background_asset_id;
    }

    public final LinearGradient getBackground_gradient() {
        return this.background_gradient;
    }

    public final boolean getChange_tabs_on_scroll() {
        return this.change_tabs_on_scroll;
    }

    public final Layout.ContainerStyle getContainer_style() {
        return this.container_style;
    }

    public final Layout.CustomStyle getCustom_style() {
        return this.custom_style;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    @NotNull
    public final String getEntity_type() {
        return this.entity_type;
    }

    public final FrequencyCapping getFrequency_capping() {
        return this.frequency_capping;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<InfoWithStyle> getInfo() {
        return this.info;
    }

    public final TabStyle getTab_style() {
        return this.tab_style;
    }

    @NotNull
    public final List<Tab> getTabs() {
        return this.tabs;
    }

    @NotNull
    public final ItemCollectionCard.ViewType getView_type() {
        return this.view_type;
    }

    public final Layout.SeparatorConfig getWidget_separator_config() {
        return this.widget_separator_config;
    }

    public final Layout.Theme getWidget_theme() {
        return this.widget_theme;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Header header = this.header_;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (header != null ? header.hashCode() : 0)) * 37, 37, this.tabs);
        Layout.Theme theme = this.widget_theme;
        int iHashCode2 = (iD + (theme != null ? theme.hashCode() : 0)) * 37;
        Layout.SeparatorConfig separatorConfig = this.widget_separator_config;
        int iD2 = androidx.camera.camera2.internal.l.d(defpackage.w.b((iHashCode2 + (separatorConfig != null ? separatorConfig.hashCode() : 0)) * 37, 37, this.id), 37, this.info);
        Analytics analytics = this.analytics;
        int iHashCode3 = (iD2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        TabStyle tabStyle = this.tab_style;
        int iHashCode4 = (this.view_type.hashCode() + defpackage.w.b((iHashCode3 + (tabStyle != null ? tabStyle.hashCode() : 0)) * 37, 37, this.background_asset_id)) * 37;
        FrequencyCapping frequencyCapping = this.frequency_capping;
        int iB = defpackage.w.b(defpackage.w.b((iHashCode4 + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37, 37, this.entity_id), 37, this.entity_type);
        Layout.ContainerStyle containerStyle = this.container_style;
        int iC = defpackage.w.c((iB + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37, 37, this.change_tabs_on_scroll);
        Layout.CustomStyle customStyle = this.custom_style;
        int iHashCode5 = (iC + (customStyle != null ? customStyle.hashCode() : 0)) * 37;
        LinearGradient linearGradient = this.background_gradient;
        int iHashCode6 = iHashCode5 + (linearGradient != null ? linearGradient.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Header header = this.header_;
        if (header != null) {
            com.swiggy.gandalf.widgets.v2.h.x("header_=", header, arrayList);
        }
        if (!this.tabs.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("tabs=", arrayList, this.tabs);
        }
        Layout.Theme theme = this.widget_theme;
        if (theme != null) {
            arrayList.add("widget_theme=" + theme);
        }
        Layout.SeparatorConfig separatorConfig = this.widget_separator_config;
        if (separatorConfig != null) {
            arrayList.add("widget_separator_config=" + separatorConfig);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        if (!this.info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info=", arrayList, this.info);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        TabStyle tabStyle = this.tab_style;
        if (tabStyle != null) {
            arrayList.add("tab_style=" + tabStyle);
        }
        com.google.android.gms.internal.ads.a.v("background_asset_id=", Internal.sanitize(this.background_asset_id), arrayList);
        arrayList.add("view_type=" + this.view_type);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        Layout.ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            arrayList.add("container_style=" + containerStyle);
        }
        com.appsflyer.internal.k.y("change_tabs_on_scroll=", arrayList, this.change_tabs_on_scroll);
        Layout.CustomStyle customStyle = this.custom_style;
        if (customStyle != null) {
            arrayList.add("custom_style=" + customStyle);
        }
        LinearGradient linearGradient = this.background_gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("background_gradient=", linearGradient, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "StackedWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u000b\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TAB_TYPE_INVALID", "TAB_TYPE_TEXT", "TAB_TYPE_IMAGE_WITH_TEXT_BELOW", "TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT", "TAB_TYPE_TEXT_ADJACENT_SQUARE", "TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE", "TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED", "TAB_TYPE_IMAGE_WITH_TEXT_SUBTEXT", "TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW", "TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_IMAGE_WITH_TEXT_BELOW;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_IMAGE_WITH_TEXT_SUBTEXT;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_TEXT;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_TEXT_ADJACENT_SQUARE;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class TabType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<TabType> ADAPTER = new vb(kotlin.jvm.internal.q.a(TabType.class), Syntax.PROTO_3, TAB_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27126a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static TabType a(int i2) {
                switch (i2) {
                    case 0:
                        return TAB_TYPE_INVALID.INSTANCE;
                    case 1:
                        return TAB_TYPE_TEXT.INSTANCE;
                    case 2:
                        return TAB_TYPE_IMAGE_WITH_TEXT_BELOW.INSTANCE;
                    case 3:
                        return TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT.INSTANCE;
                    case 4:
                        return TAB_TYPE_TEXT_ADJACENT_SQUARE.INSTANCE;
                    case 5:
                        return TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE.INSTANCE;
                    case 6:
                        return TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED.INSTANCE;
                    case 7:
                        return TAB_TYPE_IMAGE_WITH_TEXT_SUBTEXT.INSTANCE;
                    case 8:
                        return TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW.INSTANCE;
                    case 9:
                        return TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW.INSTANCE;
                    default:
                        return new Unrecognized(i2);
                }
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW extends TabType {

            @NotNull
            public static final TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW INSTANCE = new TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW();

            private TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW() {
                super(8, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW);
            }

            public final int hashCode() {
                return -70570476;
            }

            public final String toString() {
                return "TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT extends TabType {

            @NotNull
            public static final TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT INSTANCE = new TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT();

            private TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT);
            }

            public final int hashCode() {
                return 558453295;
            }

            public final String toString() {
                return "TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE extends TabType {

            @NotNull
            public static final TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE INSTANCE = new TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE();

            private TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE);
            }

            public final int hashCode() {
                return -251857619;
            }

            public final String toString() {
                return "TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_IMAGE_WITH_TEXT_BELOW;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_TYPE_IMAGE_WITH_TEXT_BELOW extends TabType {

            @NotNull
            public static final TAB_TYPE_IMAGE_WITH_TEXT_BELOW INSTANCE = new TAB_TYPE_IMAGE_WITH_TEXT_BELOW();

            private TAB_TYPE_IMAGE_WITH_TEXT_BELOW() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_TYPE_IMAGE_WITH_TEXT_BELOW);
            }

            public final int hashCode() {
                return -864622012;
            }

            public final String toString() {
                return "TAB_TYPE_IMAGE_WITH_TEXT_BELOW";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED extends TabType {

            @NotNull
            public static final TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED INSTANCE = new TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED();

            private TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED);
            }

            public final int hashCode() {
                return -563176625;
            }

            public final String toString() {
                return "TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_IMAGE_WITH_TEXT_SUBTEXT;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_TYPE_IMAGE_WITH_TEXT_SUBTEXT extends TabType {

            @NotNull
            public static final TAB_TYPE_IMAGE_WITH_TEXT_SUBTEXT INSTANCE = new TAB_TYPE_IMAGE_WITH_TEXT_SUBTEXT();

            private TAB_TYPE_IMAGE_WITH_TEXT_SUBTEXT() {
                super(7, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_TYPE_IMAGE_WITH_TEXT_SUBTEXT);
            }

            public final int hashCode() {
                return 678560960;
            }

            public final String toString() {
                return "TAB_TYPE_IMAGE_WITH_TEXT_SUBTEXT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_TYPE_INVALID extends TabType {

            @NotNull
            public static final TAB_TYPE_INVALID INSTANCE = new TAB_TYPE_INVALID();

            private TAB_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_TYPE_INVALID);
            }

            public final int hashCode() {
                return -416057465;
            }

            public final String toString() {
                return "TAB_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_TEXT;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_TYPE_TEXT extends TabType {

            @NotNull
            public static final TAB_TYPE_TEXT INSTANCE = new TAB_TYPE_TEXT();

            private TAB_TYPE_TEXT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_TYPE_TEXT);
            }

            public final int hashCode() {
                return -893836931;
            }

            public final String toString() {
                return "TAB_TYPE_TEXT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_TEXT_ADJACENT_SQUARE;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_TYPE_TEXT_ADJACENT_SQUARE extends TabType {

            @NotNull
            public static final TAB_TYPE_TEXT_ADJACENT_SQUARE INSTANCE = new TAB_TYPE_TEXT_ADJACENT_SQUARE();

            private TAB_TYPE_TEXT_ADJACENT_SQUARE() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_TYPE_TEXT_ADJACENT_SQUARE);
            }

            public final int hashCode() {
                return 840327160;
            }

            public final String toString() {
                return "TAB_TYPE_TEXT_ADJACENT_SQUARE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW extends TabType {

            @NotNull
            public static final TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW INSTANCE = new TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW();

            private TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW() {
                super(9, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW);
            }

            public final int hashCode() {
                return -1780366496;
            }

            public final String toString() {
                return "TAB_TYPE_THEMED_IMAGE_WITH_TEXT_BELOW";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends TabType {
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

            @Override // com.swiggy.presentation.food.v2.StackedWidget.TabType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27126a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private TabType(int i2) {
            this.f27126a = i2;
        }

        @NotNull
        public static final TabType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27126a() {
            return this.f27126a;
        }

        public /* synthetic */ TabType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003%&'BU\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "tab_type", "", "tab_bg_color", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$ProgressBarConfig;", "progress_bar_config", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "auto_scroll_config", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$SelectionIndicator;", "selection_indicator", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "tab_item_image_size", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$ProgressBarConfig;Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$SelectionIndicator;Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "getTab_type", "()Lcom/swiggy/presentation/food/v2/StackedWidget$TabType;", "Ljava/lang/String;", "getTab_bg_color", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$ProgressBarConfig;", "getProgress_bar_config", "()Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$ProgressBarConfig;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "getAuto_scroll_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$SelectionIndicator;", "getSelection_indicator", "()Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$SelectionIndicator;", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "getTab_item_image_size", "()Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "BarConfig", "SelectionIndicator", "ProgressBarConfig", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TabStyle extends Message {

        @NotNull
        public static final ProtoAdapter<TabStyle> ADAPTER = new sb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TabStyle.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidget.TabStyle", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig#ADAPTER", jsonName = "autoScrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Layout.AutoScrollConfig auto_scroll_config;

        @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidget$TabStyle$ProgressBarConfig#ADAPTER", jsonName = "progressBarConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final ProgressBarConfig progress_bar_config;

        @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidget$TabStyle$SelectionIndicator#ADAPTER", jsonName = "selectionIndicator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final SelectionIndicator selection_indicator;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tabBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String tab_bg_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$ContainerSize#ADAPTER", jsonName = "tabItemImageSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Container.ContainerSize tab_item_image_size;

        @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidget$TabType#ADAPTER", jsonName = "tabType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final TabType tab_type;

        public /* synthetic */ TabStyle(TabType tabType, String str, ProgressBarConfig progressBarConfig, Layout.AutoScrollConfig autoScrollConfig, SelectionIndicator selectionIndicator, Container.ContainerSize containerSize, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? TabType.TAB_TYPE_INVALID.INSTANCE : tabType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : progressBarConfig, (i2 & 8) != 0 ? null : autoScrollConfig, (i2 & 16) != 0 ? null : selectionIndicator, (i2 & 32) != 0 ? null : containerSize, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static TabStyle a(TabStyle tabStyle, ProgressBarConfig progressBarConfig, Layout.AutoScrollConfig autoScrollConfig, SelectionIndicator selectionIndicator, Container.ContainerSize containerSize, ByteString byteString) {
            TabType tabType = tabStyle.tab_type;
            String str = tabStyle.tab_bg_color;
            tabStyle.getClass();
            return new TabStyle(tabType, str, progressBarConfig, autoScrollConfig, selectionIndicator, containerSize, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TabStyle)) {
                return false;
            }
            TabStyle tabStyle = (TabStyle) obj;
            return Intrinsics.e(unknownFields(), tabStyle.unknownFields()) && Intrinsics.e(this.tab_type, tabStyle.tab_type) && Intrinsics.e(this.tab_bg_color, tabStyle.tab_bg_color) && Intrinsics.e(this.progress_bar_config, tabStyle.progress_bar_config) && Intrinsics.e(this.auto_scroll_config, tabStyle.auto_scroll_config) && Intrinsics.e(this.selection_indicator, tabStyle.selection_indicator) && Intrinsics.e(this.tab_item_image_size, tabStyle.tab_item_image_size);
        }

        public final Layout.AutoScrollConfig getAuto_scroll_config() {
            return this.auto_scroll_config;
        }

        public final ProgressBarConfig getProgress_bar_config() {
            return this.progress_bar_config;
        }

        public final SelectionIndicator getSelection_indicator() {
            return this.selection_indicator;
        }

        @NotNull
        public final String getTab_bg_color() {
            return this.tab_bg_color;
        }

        public final Container.ContainerSize getTab_item_image_size() {
            return this.tab_item_image_size;
        }

        @NotNull
        public final TabType getTab_type() {
            return this.tab_type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b((this.tab_type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.tab_bg_color);
            ProgressBarConfig progressBarConfig = this.progress_bar_config;
            int iHashCode = (iB + (progressBarConfig != null ? progressBarConfig.hashCode() : 0)) * 37;
            Layout.AutoScrollConfig autoScrollConfig = this.auto_scroll_config;
            int iHashCode2 = (iHashCode + (autoScrollConfig != null ? autoScrollConfig.hashCode() : 0)) * 37;
            SelectionIndicator selectionIndicator = this.selection_indicator;
            int iHashCode3 = (iHashCode2 + (selectionIndicator != null ? selectionIndicator.hashCode() : 0)) * 37;
            Container.ContainerSize containerSize = this.tab_item_image_size;
            int iHashCode4 = iHashCode3 + (containerSize != null ? containerSize.hashCode() : 0);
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
            arrayList.add("tab_type=" + this.tab_type);
            com.google.android.gms.internal.ads.a.v("tab_bg_color=", Internal.sanitize(this.tab_bg_color), arrayList);
            ProgressBarConfig progressBarConfig = this.progress_bar_config;
            if (progressBarConfig != null) {
                arrayList.add("progress_bar_config=" + progressBarConfig);
            }
            Layout.AutoScrollConfig autoScrollConfig = this.auto_scroll_config;
            if (autoScrollConfig != null) {
                arrayList.add("auto_scroll_config=" + autoScrollConfig);
            }
            SelectionIndicator selectionIndicator = this.selection_indicator;
            if (selectionIndicator != null) {
                arrayList.add("selection_indicator=" + selectionIndicator);
            }
            Container.ContainerSize containerSize = this.tab_item_image_size;
            if (containerSize != null) {
                arrayList.add("tab_item_image_size=" + containerSize);
            }
            return CollectionsKt.b0(arrayList, ", ", "TabStyle{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$BarConfig;", "Lcom/squareup/wire/Message;", "", "", "bar_color", "", ComposeSessionReplayConstants.CSS.HEIGHT, "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;FLcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Lokio/ByteString;)V", "Ljava/lang/String;", "getBar_color", "()Ljava/lang/String;", "F", "getHeight", "()F", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class BarConfig extends Message {

            @NotNull
            public static final ProtoAdapter<BarConfig> ADAPTER = new rb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BarConfig.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidget.TabStyle.BarConfig", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "barColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String bar_color;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            private final Layout.CornerRadius corner_radius;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final float height;

            public /* synthetic */ BarConfig(String str, float f2, Layout.CornerRadius cornerRadius, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 4) != 0 ? null : cornerRadius, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
            }

            public static BarConfig a(BarConfig barConfig, Layout.CornerRadius cornerRadius, ByteString byteString) {
                String str = barConfig.bar_color;
                float f2 = barConfig.height;
                barConfig.getClass();
                return new BarConfig(str, f2, cornerRadius, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BarConfig)) {
                    return false;
                }
                BarConfig barConfig = (BarConfig) obj;
                return Intrinsics.e(unknownFields(), barConfig.unknownFields()) && Intrinsics.e(this.bar_color, barConfig.bar_color) && this.height == barConfig.height && Intrinsics.e(this.corner_radius, barConfig.corner_radius);
            }

            @NotNull
            public final String getBar_color() {
                return this.bar_color;
            }

            public final Layout.CornerRadius getCorner_radius() {
                return this.corner_radius;
            }

            public final float getHeight() {
                return this.height;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iC = androidx.appcompat.widget.a1.c(this.height, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.bar_color), 37);
                Layout.CornerRadius cornerRadius = this.corner_radius;
                int iHashCode = iC + (cornerRadius != null ? cornerRadius.hashCode() : 0);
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
                com.google.android.gms.internal.ads.a.v("bar_color=", Internal.sanitize(this.bar_color), arrayList);
                com.google.android.gms.internal.ads.a.p("height=", this.height, arrayList);
                Layout.CornerRadius cornerRadius = this.corner_radius;
                if (cornerRadius != null) {
                    arrayList.add("corner_radius=" + cornerRadius);
                }
                return CollectionsKt.b0(arrayList, ", ", "BarConfig{", "}", null, 56);
            }

            public BarConfig() {
                this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
            }

            public BarConfig(@NotNull String str, float f2, Layout.CornerRadius cornerRadius, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.bar_color = str;
                this.height = f2;
                this.corner_radius = cornerRadius;
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$SelectionIndicator;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$BarConfig;", "selected_bar", "track_bar", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$BarConfig;Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$BarConfig;Lcom/swiggy/gandalf/widgets/v2/Padding;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$BarConfig;", "getSelected_bar", "()Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$BarConfig;", "getTrack_bar", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class SelectionIndicator extends Message {

            @NotNull
            public static final ProtoAdapter<SelectionIndicator> ADAPTER = new ub(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SelectionIndicator.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidget.TabStyle.SelectionIndicator", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            private final Padding padding;

            @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidget$TabStyle$BarConfig#ADAPTER", jsonName = "selectedBar", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final BarConfig selected_bar;

            @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidget$TabStyle$BarConfig#ADAPTER", jsonName = "trackBar", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final BarConfig track_bar;

            public /* synthetic */ SelectionIndicator(BarConfig barConfig, BarConfig barConfig2, Padding padding, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : barConfig, (i2 & 2) != 0 ? null : barConfig2, (i2 & 4) != 0 ? null : padding, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof SelectionIndicator)) {
                    return false;
                }
                SelectionIndicator selectionIndicator = (SelectionIndicator) obj;
                return Intrinsics.e(unknownFields(), selectionIndicator.unknownFields()) && Intrinsics.e(this.selected_bar, selectionIndicator.selected_bar) && Intrinsics.e(this.track_bar, selectionIndicator.track_bar) && Intrinsics.e(this.padding, selectionIndicator.padding);
            }

            public final Padding getPadding() {
                return this.padding;
            }

            public final BarConfig getSelected_bar() {
                return this.selected_bar;
            }

            public final BarConfig getTrack_bar() {
                return this.track_bar;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = unknownFields().hashCode() * 37;
                BarConfig barConfig = this.selected_bar;
                int iHashCode2 = (iHashCode + (barConfig != null ? barConfig.hashCode() : 0)) * 37;
                BarConfig barConfig2 = this.track_bar;
                int iHashCode3 = (iHashCode2 + (barConfig2 != null ? barConfig2.hashCode() : 0)) * 37;
                Padding padding = this.padding;
                int iHashCode4 = iHashCode3 + (padding != null ? padding.hashCode() : 0);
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
                BarConfig barConfig = this.selected_bar;
                if (barConfig != null) {
                    arrayList.add("selected_bar=" + barConfig);
                }
                BarConfig barConfig2 = this.track_bar;
                if (barConfig2 != null) {
                    arrayList.add("track_bar=" + barConfig2);
                }
                Padding padding = this.padding;
                if (padding != null) {
                    com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
                }
                return CollectionsKt.b0(arrayList, ", ", "SelectionIndicator{", "}", null, 56);
            }

            public SelectionIndicator() {
                this(null, null, null, null, 15, null);
            }

            public SelectionIndicator(BarConfig barConfig, BarConfig barConfig2, Padding padding, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.selected_bar = barConfig;
                this.track_bar = barConfig2;
                this.padding = padding;
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$TabStyle$ProgressBarConfig;", "Lcom/squareup/wire/Message;", "", "", "timer", ComposeSessionReplayConstants.CSS.HEIGHT, "", "bar_color", "track_color", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "Lokio/ByteString;", "unknownFields", "<init>", "(IILjava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Lokio/ByteString;)V", "I", "getTimer", "()I", "getHeight", "Ljava/lang/String;", "getBar_color", "()Ljava/lang/String;", "getTrack_color", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class ProgressBarConfig extends Message {

            @NotNull
            public static final ProtoAdapter<ProgressBarConfig> ADAPTER = new tb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ProgressBarConfig.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidget.TabStyle.ProgressBarConfig", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "barColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String bar_color;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
            private final Layout.CornerRadius corner_radius;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final int height;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final int timer;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "trackColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            @NotNull
            private final String track_color;

            public /* synthetic */ ProgressBarConfig(int i2, int i3, String str, String str2, Layout.CornerRadius cornerRadius, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
                this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? "" : str2, (i4 & 16) != 0 ? null : cornerRadius, (i4 & 32) != 0 ? ByteString.f88811d : byteString);
            }

            public static ProgressBarConfig a(ProgressBarConfig progressBarConfig, Layout.CornerRadius cornerRadius, ByteString byteString) {
                int i2 = progressBarConfig.timer;
                int i3 = progressBarConfig.height;
                String str = progressBarConfig.bar_color;
                String str2 = progressBarConfig.track_color;
                progressBarConfig.getClass();
                return new ProgressBarConfig(i2, i3, str, str2, cornerRadius, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ProgressBarConfig)) {
                    return false;
                }
                ProgressBarConfig progressBarConfig = (ProgressBarConfig) obj;
                return Intrinsics.e(unknownFields(), progressBarConfig.unknownFields()) && this.timer == progressBarConfig.timer && this.height == progressBarConfig.height && Intrinsics.e(this.bar_color, progressBarConfig.bar_color) && Intrinsics.e(this.track_color, progressBarConfig.track_color) && Intrinsics.e(this.corner_radius, progressBarConfig.corner_radius);
            }

            @NotNull
            public final String getBar_color() {
                return this.bar_color;
            }

            public final Layout.CornerRadius getCorner_radius() {
                return this.corner_radius;
            }

            public final int getHeight() {
                return this.height;
            }

            public final int getTimer() {
                return this.timer;
            }

            @NotNull
            public final String getTrack_color() {
                return this.track_color;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iB = defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.height, androidx.camera.camera2.internal.l.b(this.timer, unknownFields().hashCode() * 37, 37), 37), 37, this.bar_color), 37, this.track_color);
                Layout.CornerRadius cornerRadius = this.corner_radius;
                int iHashCode = iB + (cornerRadius != null ? cornerRadius.hashCode() : 0);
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
                com.appsflyer.internal.k.q(this.timer, "timer=", arrayList);
                com.appsflyer.internal.k.q(this.height, "height=", arrayList);
                com.google.android.gms.internal.ads.a.v("bar_color=", Internal.sanitize(this.bar_color), arrayList);
                com.google.android.gms.internal.ads.a.v("track_color=", Internal.sanitize(this.track_color), arrayList);
                Layout.CornerRadius cornerRadius = this.corner_radius;
                if (cornerRadius != null) {
                    arrayList.add("corner_radius=" + cornerRadius);
                }
                return CollectionsKt.b0(arrayList, ", ", "ProgressBarConfig{", "}", null, 56);
            }

            public ProgressBarConfig() {
                this(0, 0, null, null, null, null, 63, null);
            }

            public ProgressBarConfig(int i2, int i3, @NotNull String str, @NotNull String str2, Layout.CornerRadius cornerRadius, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.timer = i2;
                this.height = i3;
                this.bar_color = str;
                this.track_color = str2;
                this.corner_radius = cornerRadius;
            }
        }

        public TabStyle() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public TabStyle(@NotNull TabType tabType, @NotNull String str, ProgressBarConfig progressBarConfig, Layout.AutoScrollConfig autoScrollConfig, SelectionIndicator selectionIndicator, Container.ContainerSize containerSize, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.tab_type = tabType;
            this.tab_bg_color = str;
            this.progress_bar_config = progressBarConfig;
            this.auto_scroll_config = autoScrollConfig;
            this.selection_indicator = selectionIndicator;
            this.tab_item_image_size = containerSize;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$CtaDetail;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "cta_separator_config", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "text_cta", "image_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "getCta_separator_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getText_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getImage_cta", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CtaDetail extends Message {

        @NotNull
        public static final ProtoAdapter<CtaDetail> ADAPTER = new ob(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CtaDetail.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidget.CtaDetail", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$SeparatorConfig#ADAPTER", jsonName = "ctaSeparatorConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Layout.SeparatorConfig cta_separator_config;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "imageCta", oneofName = "cta_info", schemaIndex = 2, tag = 3)
        private final Cta image_cta;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "textCta", oneofName = "cta_info", schemaIndex = 1, tag = 2)
        private final Cta text_cta;

        public /* synthetic */ CtaDetail(Layout.SeparatorConfig separatorConfig, Cta cta, Cta cta2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : separatorConfig, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? null : cta2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CtaDetail)) {
                return false;
            }
            CtaDetail ctaDetail = (CtaDetail) obj;
            return Intrinsics.e(unknownFields(), ctaDetail.unknownFields()) && Intrinsics.e(this.cta_separator_config, ctaDetail.cta_separator_config) && Intrinsics.e(this.text_cta, ctaDetail.text_cta) && Intrinsics.e(this.image_cta, ctaDetail.image_cta);
        }

        public final Layout.SeparatorConfig getCta_separator_config() {
            return this.cta_separator_config;
        }

        public final Cta getImage_cta() {
            return this.image_cta;
        }

        public final Cta getText_cta() {
            return this.text_cta;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Layout.SeparatorConfig separatorConfig = this.cta_separator_config;
            int iHashCode2 = (iHashCode + (separatorConfig != null ? separatorConfig.hashCode() : 0)) * 37;
            Cta cta = this.text_cta;
            int iHashCode3 = (iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37;
            Cta cta2 = this.image_cta;
            int iHashCode4 = iHashCode3 + (cta2 != null ? cta2.hashCode() : 0);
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
            Layout.SeparatorConfig separatorConfig = this.cta_separator_config;
            if (separatorConfig != null) {
                arrayList.add("cta_separator_config=" + separatorConfig);
            }
            Cta cta = this.text_cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("text_cta=", cta, arrayList);
            }
            Cta cta2 = this.image_cta;
            if (cta2 != null) {
                com.appsflyer.internal.k.u("image_cta=", cta2, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "CtaDetail{", "}", null, 56);
        }

        public CtaDetail() {
            this(null, null, null, null, 15, null);
        }

        public CtaDetail(Layout.SeparatorConfig separatorConfig, Cta cta, Cta cta2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.cta_separator_config = separatorConfig;
            this.text_cta = cta;
            this.image_cta = cta2;
            if (Internal.countNonNull(cta, cta2) <= 1) {
                return;
            }
            com.google.gson.internal.c.t("At most one of text_cta, image_cta may be non-null");
            throw null;
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$InfoWithStyle;", "Lcom/squareup/wire/Message;", "", "", "tab_id", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "Lcom/swiggy/presentation/food/v2/StackedWidget$StackedDetails;", "stacked_details", "Lcom/swiggy/presentation/food/v2/StackedWidget$CtaDetail;", "cta_detail", "Lcom/swiggy/gandalf/widgets/v2/Relevance;", "relevance", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout;Lcom/swiggy/presentation/food/v2/StackedWidget$StackedDetails;Lcom/swiggy/presentation/food/v2/StackedWidget$CtaDetail;Lcom/swiggy/gandalf/widgets/v2/Relevance;Lcom/swiggy/gandalf/widgets/v2/Header;Lokio/ByteString;)V", "Ljava/lang/String;", "getTab_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/swiggy/presentation/food/v2/StackedWidget$StackedDetails;", "getStacked_details", "()Lcom/swiggy/presentation/food/v2/StackedWidget$StackedDetails;", "Lcom/swiggy/presentation/food/v2/StackedWidget$CtaDetail;", "getCta_detail", "()Lcom/swiggy/presentation/food/v2/StackedWidget$CtaDetail;", "Lcom/swiggy/gandalf/widgets/v2/Relevance;", "getRelevance", "()Lcom/swiggy/gandalf/widgets/v2/Relevance;", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class InfoWithStyle extends Message {

        @NotNull
        public static final ProtoAdapter<InfoWithStyle> ADAPTER = new pb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InfoWithStyle.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidget.InfoWithStyle", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidget$CtaDetail#ADAPTER", jsonName = "ctaDetail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final CtaDetail cta_detail;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Header header_;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Layout layout;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Relevance#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Relevance relevance;

        @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidget$StackedDetails#ADAPTER", jsonName = "stackedDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final StackedDetails stacked_details;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tabId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String tab_id;

        public /* synthetic */ InfoWithStyle(String str, Layout layout, StackedDetails stackedDetails, CtaDetail ctaDetail, Relevance relevance, Header header, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : layout, (i2 & 4) != 0 ? null : stackedDetails, (i2 & 8) != 0 ? null : ctaDetail, (i2 & 16) != 0 ? null : relevance, (i2 & 32) != 0 ? null : header, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static InfoWithStyle a(InfoWithStyle infoWithStyle, Layout layout, StackedDetails stackedDetails, CtaDetail ctaDetail, Relevance relevance, Header header, ByteString byteString) {
            String str = infoWithStyle.tab_id;
            infoWithStyle.getClass();
            return new InfoWithStyle(str, layout, stackedDetails, ctaDetail, relevance, header, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof InfoWithStyle)) {
                return false;
            }
            InfoWithStyle infoWithStyle = (InfoWithStyle) obj;
            return Intrinsics.e(unknownFields(), infoWithStyle.unknownFields()) && Intrinsics.e(this.tab_id, infoWithStyle.tab_id) && Intrinsics.e(this.layout, infoWithStyle.layout) && Intrinsics.e(this.stacked_details, infoWithStyle.stacked_details) && Intrinsics.e(this.cta_detail, infoWithStyle.cta_detail) && Intrinsics.e(this.relevance, infoWithStyle.relevance) && Intrinsics.e(this.header_, infoWithStyle.header_);
        }

        public final CtaDetail getCta_detail() {
            return this.cta_detail;
        }

        public final Header getHeader_() {
            return this.header_;
        }

        public final Layout getLayout() {
            return this.layout;
        }

        public final Relevance getRelevance() {
            return this.relevance;
        }

        public final StackedDetails getStacked_details() {
            return this.stacked_details;
        }

        @NotNull
        public final String getTab_id() {
            return this.tab_id;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.tab_id);
            Layout layout = this.layout;
            int iHashCode = (iB + (layout != null ? layout.hashCode() : 0)) * 37;
            StackedDetails stackedDetails = this.stacked_details;
            int iHashCode2 = (iHashCode + (stackedDetails != null ? stackedDetails.hashCode() : 0)) * 37;
            CtaDetail ctaDetail = this.cta_detail;
            int iHashCode3 = (iHashCode2 + (ctaDetail != null ? ctaDetail.hashCode() : 0)) * 37;
            Relevance relevance = this.relevance;
            int iHashCode4 = (iHashCode3 + (relevance != null ? relevance.hashCode() : 0)) * 37;
            Header header = this.header_;
            int iHashCode5 = iHashCode4 + (header != null ? header.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("tab_id=", Internal.sanitize(this.tab_id), arrayList);
            Layout layout = this.layout;
            if (layout != null) {
                arrayList.add("layout=" + layout);
            }
            StackedDetails stackedDetails = this.stacked_details;
            if (stackedDetails != null) {
                arrayList.add("stacked_details=" + stackedDetails);
            }
            CtaDetail ctaDetail = this.cta_detail;
            if (ctaDetail != null) {
                arrayList.add("cta_detail=" + ctaDetail);
            }
            Relevance relevance = this.relevance;
            if (relevance != null) {
                arrayList.add("relevance=" + relevance);
            }
            Header header = this.header_;
            if (header != null) {
                com.swiggy.gandalf.widgets.v2.h.x("header_=", header, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "InfoWithStyle{", "}", null, 56);
        }

        public InfoWithStyle() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public InfoWithStyle(@NotNull String str, Layout layout, StackedDetails stackedDetails, CtaDetail ctaDetail, Relevance relevance, Header header, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.tab_id = str;
            this.layout = layout;
            this.stacked_details = stackedDetails;
            this.cta_detail = ctaDetail;
            this.relevance = relevance;
            this.header_ = header;
        }
    }

    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BÑ\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u00102R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b7\u00108R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010;R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010B\u001a\u0004\bC\u0010DR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010E\u001a\u0004\bF\u0010GR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010H\u001a\u0004\bI\u0010JR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010K\u001a\u0004\bL\u0010MR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010N\u001a\u0004\bO\u0010PR\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010Q\u001a\u0004\bR\u0010SR\u001c\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010T\u001a\u0004\bU\u0010V¨\u0006W"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidget$StackedDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/FavouriteRestaurantInfoWithStyle;", "fav_restaurant_info_card", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;", "image_info_card", "Lcom/swiggy/presentation/food/v2/SimilarCartCollection;", "discovery_cart_collection", "Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurants;", "dineout_restaurants", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "media_info_card", "Lcom/swiggy/im/v1/ItemCollectionCard;", "item_collection_card", "Lcom/swiggy/presentation/food/v2/DishCollection;", "dish_collection", "Lcom/swiggy/presentation/food/v2/ProductItemCard;", "product_item_card", "Lcom/swiggy/assure/v1/ItemCollectionCard;", "assure_item_collection_card", "Lcom/swiggy/im/v1/MultiCategoryCard;", "multi_category_card", "Lcom/swiggy/presentation/food/v2/SkuCollections;", "voucher_sku", "Lcom/swiggy/just/v1/ItemCollectionCard;", "just_item_collection_card", "Lcom/swiggy/just/v1/MultiCategoryCard;", "just_multi_category_card", "Lcom/swiggy/assure/v1/MultiCategoryCard;", "assure_multi_category_card", "Lcom/swiggy/presentation/food/v2/DynamicContentList;", "dineout_dynamic_list", "Lcom/swiggy/im/v1/DynamicCard;", "dynamic_card", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/FavouriteRestaurantInfoWithStyle;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;Lcom/swiggy/presentation/food/v2/SimilarCartCollection;Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurants;Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;Lcom/swiggy/im/v1/ItemCollectionCard;Lcom/swiggy/presentation/food/v2/DishCollection;Lcom/swiggy/presentation/food/v2/ProductItemCard;Lcom/swiggy/assure/v1/ItemCollectionCard;Lcom/swiggy/im/v1/MultiCategoryCard;Lcom/swiggy/presentation/food/v2/SkuCollections;Lcom/swiggy/just/v1/ItemCollectionCard;Lcom/swiggy/just/v1/MultiCategoryCard;Lcom/swiggy/assure/v1/MultiCategoryCard;Lcom/swiggy/presentation/food/v2/DynamicContentList;Lcom/swiggy/im/v1/DynamicCard;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/FavouriteRestaurantInfoWithStyle;", "getFav_restaurant_info_card", "()Lcom/swiggy/presentation/food/v2/FavouriteRestaurantInfoWithStyle;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;", "getImage_info_card", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;", "Lcom/swiggy/presentation/food/v2/SimilarCartCollection;", "getDiscovery_cart_collection", "()Lcom/swiggy/presentation/food/v2/SimilarCartCollection;", "Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurants;", "getDineout_restaurants", "()Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurants;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "getMedia_info_card", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "Lcom/swiggy/im/v1/ItemCollectionCard;", "getItem_collection_card", "()Lcom/swiggy/im/v1/ItemCollectionCard;", "Lcom/swiggy/presentation/food/v2/DishCollection;", "getDish_collection", "()Lcom/swiggy/presentation/food/v2/DishCollection;", "Lcom/swiggy/presentation/food/v2/ProductItemCard;", "getProduct_item_card", "()Lcom/swiggy/presentation/food/v2/ProductItemCard;", "Lcom/swiggy/assure/v1/ItemCollectionCard;", "getAssure_item_collection_card", "()Lcom/swiggy/assure/v1/ItemCollectionCard;", "Lcom/swiggy/im/v1/MultiCategoryCard;", "getMulti_category_card", "()Lcom/swiggy/im/v1/MultiCategoryCard;", "Lcom/swiggy/presentation/food/v2/SkuCollections;", "getVoucher_sku", "()Lcom/swiggy/presentation/food/v2/SkuCollections;", "Lcom/swiggy/just/v1/ItemCollectionCard;", "getJust_item_collection_card", "()Lcom/swiggy/just/v1/ItemCollectionCard;", "Lcom/swiggy/just/v1/MultiCategoryCard;", "getJust_multi_category_card", "()Lcom/swiggy/just/v1/MultiCategoryCard;", "Lcom/swiggy/assure/v1/MultiCategoryCard;", "getAssure_multi_category_card", "()Lcom/swiggy/assure/v1/MultiCategoryCard;", "Lcom/swiggy/presentation/food/v2/DynamicContentList;", "getDineout_dynamic_list", "()Lcom/swiggy/presentation/food/v2/DynamicContentList;", "Lcom/swiggy/im/v1/DynamicCard;", "getDynamic_card", "()Lcom/swiggy/im/v1/DynamicCard;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class StackedDetails extends Message {

        @NotNull
        public static final ProtoAdapter<StackedDetails> ADAPTER = new qb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedDetails.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidget.StackedDetails", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.assure.v1.ItemCollectionCard#ADAPTER", jsonName = "assureItemCollectionCard", oneofName = "stacked_info", schemaIndex = 8, tag = 9)
        private final com.swiggy.assure.v1.ItemCollectionCard assure_item_collection_card;

        @WireField(adapter = "com.swiggy.assure.v1.MultiCategoryCard#ADAPTER", jsonName = "assureMultiCategoryCard", oneofName = "stacked_info", schemaIndex = 13, tag = 14)
        private final MultiCategoryCard assure_multi_category_card;

        @WireField(adapter = "com.swiggy.presentation.food.v2.DynamicContentList#ADAPTER", jsonName = "dineoutDynamicList", oneofName = "stacked_info", schemaIndex = 14, tag = 15)
        private final DynamicContentList dineout_dynamic_list;

        @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetDinersoneRestaurants#ADAPTER", jsonName = "dineoutRestaurants", oneofName = "stacked_info", schemaIndex = 3, tag = 4)
        private final StackedWidgetDinersoneRestaurants dineout_restaurants;

        @WireField(adapter = "com.swiggy.presentation.food.v2.SimilarCartCollection#ADAPTER", jsonName = "discoveryCartCollection", oneofName = "stacked_info", schemaIndex = 2, tag = 3)
        private final SimilarCartCollection discovery_cart_collection;

        @WireField(adapter = "com.swiggy.presentation.food.v2.DishCollection#ADAPTER", jsonName = "dishCollection", oneofName = "stacked_info", schemaIndex = 6, tag = 7)
        private final DishCollection dish_collection;

        @WireField(adapter = "com.swiggy.im.v1.DynamicCard#ADAPTER", jsonName = "dynamicCard", oneofName = "stacked_info", schemaIndex = 15, tag = 16)
        private final DynamicCard dynamic_card;

        @WireField(adapter = "com.swiggy.presentation.food.v2.FavouriteRestaurantInfoWithStyle#ADAPTER", jsonName = "favRestaurantInfoCard", oneofName = "stacked_info", schemaIndex = 0, tag = 1)
        private final FavouriteRestaurantInfoWithStyle fav_restaurant_info_card;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard#ADAPTER", jsonName = "imageInfoCard", oneofName = "stacked_info", schemaIndex = 1, tag = 2)
        private final ImageInfoLayoutCard image_info_card;

        @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard#ADAPTER", jsonName = "itemCollectionCard", oneofName = "stacked_info", schemaIndex = 5, tag = 6)
        private final ItemCollectionCard item_collection_card;

        @WireField(adapter = "com.swiggy.just.v1.ItemCollectionCard#ADAPTER", jsonName = "justItemCollectionCard", oneofName = "stacked_info", schemaIndex = 11, tag = 12)
        private final com.swiggy.just.v1.ItemCollectionCard just_item_collection_card;

        @WireField(adapter = "com.swiggy.just.v1.MultiCategoryCard#ADAPTER", jsonName = "justMultiCategoryCard", oneofName = "stacked_info", schemaIndex = 12, tag = 13)
        private final com.swiggy.just.v1.MultiCategoryCard just_multi_category_card;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard#ADAPTER", jsonName = "mediaInfoCard", oneofName = "stacked_info", schemaIndex = 4, tag = 5)
        private final MediaInfoLayoutCard media_info_card;

        @WireField(adapter = "com.swiggy.im.v1.MultiCategoryCard#ADAPTER", jsonName = "multiCategoryCard", oneofName = "stacked_info", schemaIndex = 9, tag = 10)
        private final com.swiggy.im.v1.MultiCategoryCard multi_category_card;

        @WireField(adapter = "com.swiggy.presentation.food.v2.ProductItemCard#ADAPTER", jsonName = "productItemCard", oneofName = "stacked_info", schemaIndex = 7, tag = 8)
        private final ProductItemCard product_item_card;

        @WireField(adapter = "com.swiggy.presentation.food.v2.SkuCollections#ADAPTER", jsonName = "voucherSku", oneofName = "stacked_info", schemaIndex = 10, tag = 11)
        private final SkuCollections voucher_sku;

        public /* synthetic */ StackedDetails(FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle, ImageInfoLayoutCard imageInfoLayoutCard, SimilarCartCollection similarCartCollection, StackedWidgetDinersoneRestaurants stackedWidgetDinersoneRestaurants, MediaInfoLayoutCard mediaInfoLayoutCard, ItemCollectionCard itemCollectionCard, DishCollection dishCollection, ProductItemCard productItemCard, com.swiggy.assure.v1.ItemCollectionCard itemCollectionCard2, com.swiggy.im.v1.MultiCategoryCard multiCategoryCard, SkuCollections skuCollections, com.swiggy.just.v1.ItemCollectionCard itemCollectionCard3, com.swiggy.just.v1.MultiCategoryCard multiCategoryCard2, MultiCategoryCard multiCategoryCard3, DynamicContentList dynamicContentList, DynamicCard dynamicCard, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : favouriteRestaurantInfoWithStyle, (i2 & 2) != 0 ? null : imageInfoLayoutCard, (i2 & 4) != 0 ? null : similarCartCollection, (i2 & 8) != 0 ? null : stackedWidgetDinersoneRestaurants, (i2 & 16) != 0 ? null : mediaInfoLayoutCard, (i2 & 32) != 0 ? null : itemCollectionCard, (i2 & 64) != 0 ? null : dishCollection, (i2 & 128) != 0 ? null : productItemCard, (i2 & 256) != 0 ? null : itemCollectionCard2, (i2 & 512) != 0 ? null : multiCategoryCard, (i2 & 1024) != 0 ? null : skuCollections, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : itemCollectionCard3, (i2 & 4096) != 0 ? null : multiCategoryCard2, (i2 & 8192) != 0 ? null : multiCategoryCard3, (i2 & 16384) != 0 ? null : dynamicContentList, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : dynamicCard, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StackedDetails)) {
                return false;
            }
            StackedDetails stackedDetails = (StackedDetails) obj;
            return Intrinsics.e(unknownFields(), stackedDetails.unknownFields()) && Intrinsics.e(this.fav_restaurant_info_card, stackedDetails.fav_restaurant_info_card) && Intrinsics.e(this.image_info_card, stackedDetails.image_info_card) && Intrinsics.e(this.discovery_cart_collection, stackedDetails.discovery_cart_collection) && Intrinsics.e(this.dineout_restaurants, stackedDetails.dineout_restaurants) && Intrinsics.e(this.media_info_card, stackedDetails.media_info_card) && Intrinsics.e(this.item_collection_card, stackedDetails.item_collection_card) && Intrinsics.e(this.dish_collection, stackedDetails.dish_collection) && Intrinsics.e(this.product_item_card, stackedDetails.product_item_card) && Intrinsics.e(this.assure_item_collection_card, stackedDetails.assure_item_collection_card) && Intrinsics.e(this.multi_category_card, stackedDetails.multi_category_card) && Intrinsics.e(this.voucher_sku, stackedDetails.voucher_sku) && Intrinsics.e(this.just_item_collection_card, stackedDetails.just_item_collection_card) && Intrinsics.e(this.just_multi_category_card, stackedDetails.just_multi_category_card) && Intrinsics.e(this.assure_multi_category_card, stackedDetails.assure_multi_category_card) && Intrinsics.e(this.dineout_dynamic_list, stackedDetails.dineout_dynamic_list) && Intrinsics.e(this.dynamic_card, stackedDetails.dynamic_card);
        }

        public final com.swiggy.assure.v1.ItemCollectionCard getAssure_item_collection_card() {
            return this.assure_item_collection_card;
        }

        public final MultiCategoryCard getAssure_multi_category_card() {
            return this.assure_multi_category_card;
        }

        public final DynamicContentList getDineout_dynamic_list() {
            return this.dineout_dynamic_list;
        }

        public final StackedWidgetDinersoneRestaurants getDineout_restaurants() {
            return this.dineout_restaurants;
        }

        public final SimilarCartCollection getDiscovery_cart_collection() {
            return this.discovery_cart_collection;
        }

        public final DishCollection getDish_collection() {
            return this.dish_collection;
        }

        public final DynamicCard getDynamic_card() {
            return this.dynamic_card;
        }

        public final FavouriteRestaurantInfoWithStyle getFav_restaurant_info_card() {
            return this.fav_restaurant_info_card;
        }

        public final ImageInfoLayoutCard getImage_info_card() {
            return this.image_info_card;
        }

        public final ItemCollectionCard getItem_collection_card() {
            return this.item_collection_card;
        }

        public final com.swiggy.just.v1.ItemCollectionCard getJust_item_collection_card() {
            return this.just_item_collection_card;
        }

        public final com.swiggy.just.v1.MultiCategoryCard getJust_multi_category_card() {
            return this.just_multi_category_card;
        }

        public final MediaInfoLayoutCard getMedia_info_card() {
            return this.media_info_card;
        }

        public final com.swiggy.im.v1.MultiCategoryCard getMulti_category_card() {
            return this.multi_category_card;
        }

        public final ProductItemCard getProduct_item_card() {
            return this.product_item_card;
        }

        public final SkuCollections getVoucher_sku() {
            return this.voucher_sku;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle = this.fav_restaurant_info_card;
            int iHashCode2 = (iHashCode + (favouriteRestaurantInfoWithStyle != null ? favouriteRestaurantInfoWithStyle.hashCode() : 0)) * 37;
            ImageInfoLayoutCard imageInfoLayoutCard = this.image_info_card;
            int iHashCode3 = (iHashCode2 + (imageInfoLayoutCard != null ? imageInfoLayoutCard.hashCode() : 0)) * 37;
            SimilarCartCollection similarCartCollection = this.discovery_cart_collection;
            int iHashCode4 = (iHashCode3 + (similarCartCollection != null ? similarCartCollection.hashCode() : 0)) * 37;
            StackedWidgetDinersoneRestaurants stackedWidgetDinersoneRestaurants = this.dineout_restaurants;
            int iHashCode5 = (iHashCode4 + (stackedWidgetDinersoneRestaurants != null ? stackedWidgetDinersoneRestaurants.hashCode() : 0)) * 37;
            MediaInfoLayoutCard mediaInfoLayoutCard = this.media_info_card;
            int iHashCode6 = (iHashCode5 + (mediaInfoLayoutCard != null ? mediaInfoLayoutCard.hashCode() : 0)) * 37;
            ItemCollectionCard itemCollectionCard = this.item_collection_card;
            int iHashCode7 = (iHashCode6 + (itemCollectionCard != null ? itemCollectionCard.hashCode() : 0)) * 37;
            DishCollection dishCollection = this.dish_collection;
            int iHashCode8 = (iHashCode7 + (dishCollection != null ? dishCollection.hashCode() : 0)) * 37;
            ProductItemCard productItemCard = this.product_item_card;
            int iHashCode9 = (iHashCode8 + (productItemCard != null ? productItemCard.hashCode() : 0)) * 37;
            com.swiggy.assure.v1.ItemCollectionCard itemCollectionCard2 = this.assure_item_collection_card;
            int iHashCode10 = (iHashCode9 + (itemCollectionCard2 != null ? itemCollectionCard2.hashCode() : 0)) * 37;
            com.swiggy.im.v1.MultiCategoryCard multiCategoryCard = this.multi_category_card;
            int iHashCode11 = (iHashCode10 + (multiCategoryCard != null ? multiCategoryCard.hashCode() : 0)) * 37;
            SkuCollections skuCollections = this.voucher_sku;
            int iHashCode12 = (iHashCode11 + (skuCollections != null ? skuCollections.hashCode() : 0)) * 37;
            com.swiggy.just.v1.ItemCollectionCard itemCollectionCard3 = this.just_item_collection_card;
            int iHashCode13 = (iHashCode12 + (itemCollectionCard3 != null ? itemCollectionCard3.hashCode() : 0)) * 37;
            com.swiggy.just.v1.MultiCategoryCard multiCategoryCard2 = this.just_multi_category_card;
            int iHashCode14 = (iHashCode13 + (multiCategoryCard2 != null ? multiCategoryCard2.hashCode() : 0)) * 37;
            MultiCategoryCard multiCategoryCard3 = this.assure_multi_category_card;
            int iHashCode15 = (iHashCode14 + (multiCategoryCard3 != null ? multiCategoryCard3.hashCode() : 0)) * 37;
            DynamicContentList dynamicContentList = this.dineout_dynamic_list;
            int iHashCode16 = (iHashCode15 + (dynamicContentList != null ? dynamicContentList.hashCode() : 0)) * 37;
            DynamicCard dynamicCard = this.dynamic_card;
            int iHashCode17 = iHashCode16 + (dynamicCard != null ? dynamicCard.hashCode() : 0);
            this.hashCode = iHashCode17;
            return iHashCode17;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle = this.fav_restaurant_info_card;
            if (favouriteRestaurantInfoWithStyle != null) {
                arrayList.add("fav_restaurant_info_card=" + favouriteRestaurantInfoWithStyle);
            }
            ImageInfoLayoutCard imageInfoLayoutCard = this.image_info_card;
            if (imageInfoLayoutCard != null) {
                arrayList.add("image_info_card=" + imageInfoLayoutCard);
            }
            SimilarCartCollection similarCartCollection = this.discovery_cart_collection;
            if (similarCartCollection != null) {
                arrayList.add("discovery_cart_collection=" + similarCartCollection);
            }
            StackedWidgetDinersoneRestaurants stackedWidgetDinersoneRestaurants = this.dineout_restaurants;
            if (stackedWidgetDinersoneRestaurants != null) {
                arrayList.add("dineout_restaurants=" + stackedWidgetDinersoneRestaurants);
            }
            MediaInfoLayoutCard mediaInfoLayoutCard = this.media_info_card;
            if (mediaInfoLayoutCard != null) {
                arrayList.add("media_info_card=" + mediaInfoLayoutCard);
            }
            ItemCollectionCard itemCollectionCard = this.item_collection_card;
            if (itemCollectionCard != null) {
                arrayList.add("item_collection_card=" + itemCollectionCard);
            }
            DishCollection dishCollection = this.dish_collection;
            if (dishCollection != null) {
                arrayList.add("dish_collection=" + dishCollection);
            }
            ProductItemCard productItemCard = this.product_item_card;
            if (productItemCard != null) {
                arrayList.add("product_item_card=" + productItemCard);
            }
            com.swiggy.assure.v1.ItemCollectionCard itemCollectionCard2 = this.assure_item_collection_card;
            if (itemCollectionCard2 != null) {
                arrayList.add("assure_item_collection_card=" + itemCollectionCard2);
            }
            com.swiggy.im.v1.MultiCategoryCard multiCategoryCard = this.multi_category_card;
            if (multiCategoryCard != null) {
                arrayList.add("multi_category_card=" + multiCategoryCard);
            }
            SkuCollections skuCollections = this.voucher_sku;
            if (skuCollections != null) {
                arrayList.add("voucher_sku=" + skuCollections);
            }
            com.swiggy.just.v1.ItemCollectionCard itemCollectionCard3 = this.just_item_collection_card;
            if (itemCollectionCard3 != null) {
                arrayList.add("just_item_collection_card=" + itemCollectionCard3);
            }
            com.swiggy.just.v1.MultiCategoryCard multiCategoryCard2 = this.just_multi_category_card;
            if (multiCategoryCard2 != null) {
                arrayList.add("just_multi_category_card=" + multiCategoryCard2);
            }
            MultiCategoryCard multiCategoryCard3 = this.assure_multi_category_card;
            if (multiCategoryCard3 != null) {
                arrayList.add("assure_multi_category_card=" + multiCategoryCard3);
            }
            DynamicContentList dynamicContentList = this.dineout_dynamic_list;
            if (dynamicContentList != null) {
                arrayList.add("dineout_dynamic_list=" + dynamicContentList);
            }
            DynamicCard dynamicCard = this.dynamic_card;
            if (dynamicCard != null) {
                arrayList.add("dynamic_card=" + dynamicCard);
            }
            return CollectionsKt.b0(arrayList, ", ", "StackedDetails{", "}", null, 56);
        }

        public StackedDetails() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        }

        public StackedDetails(FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle, ImageInfoLayoutCard imageInfoLayoutCard, SimilarCartCollection similarCartCollection, StackedWidgetDinersoneRestaurants stackedWidgetDinersoneRestaurants, MediaInfoLayoutCard mediaInfoLayoutCard, ItemCollectionCard itemCollectionCard, DishCollection dishCollection, ProductItemCard productItemCard, com.swiggy.assure.v1.ItemCollectionCard itemCollectionCard2, com.swiggy.im.v1.MultiCategoryCard multiCategoryCard, SkuCollections skuCollections, com.swiggy.just.v1.ItemCollectionCard itemCollectionCard3, com.swiggy.just.v1.MultiCategoryCard multiCategoryCard2, MultiCategoryCard multiCategoryCard3, DynamicContentList dynamicContentList, DynamicCard dynamicCard, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.fav_restaurant_info_card = favouriteRestaurantInfoWithStyle;
            this.image_info_card = imageInfoLayoutCard;
            this.discovery_cart_collection = similarCartCollection;
            this.dineout_restaurants = stackedWidgetDinersoneRestaurants;
            this.media_info_card = mediaInfoLayoutCard;
            this.item_collection_card = itemCollectionCard;
            this.dish_collection = dishCollection;
            this.product_item_card = productItemCard;
            this.assure_item_collection_card = itemCollectionCard2;
            this.multi_category_card = multiCategoryCard;
            this.voucher_sku = skuCollections;
            this.just_item_collection_card = itemCollectionCard3;
            this.just_multi_category_card = multiCategoryCard2;
            this.assure_multi_category_card = multiCategoryCard3;
            this.dineout_dynamic_list = dynamicContentList;
            this.dynamic_card = dynamicCard;
            if (Internal.countNonNull(favouriteRestaurantInfoWithStyle, imageInfoLayoutCard, similarCartCollection, stackedWidgetDinersoneRestaurants, mediaInfoLayoutCard, itemCollectionCard, dishCollection, productItemCard, itemCollectionCard2, multiCategoryCard, skuCollections, itemCollectionCard3, multiCategoryCard2, multiCategoryCard3, dynamicContentList, dynamicCard) <= 1) {
                return;
            }
            com.google.gson.internal.c.t("At most one of fav_restaurant_info_card, image_info_card, discovery_cart_collection, dineout_restaurants, media_info_card, item_collection_card, dish_collection, product_item_card, assure_item_collection_card, multi_category_card, voucher_sku, just_item_collection_card, just_multi_category_card, assure_multi_category_card, dineout_dynamic_list, dynamic_card may be non-null");
            throw null;
        }
    }

    public StackedWidget() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 262143, null);
    }

    public StackedWidget(Header header, @NotNull List<Tab> list, Layout.Theme theme, Layout.SeparatorConfig separatorConfig, @NotNull String str, @NotNull List<InfoWithStyle> list2, Analytics analytics, TabStyle tabStyle, @NotNull String str2, @NotNull ItemCollectionCard.ViewType viewType, FrequencyCapping frequencyCapping, @NotNull String str3, @NotNull String str4, Layout.ContainerStyle containerStyle, boolean z, Layout.CustomStyle customStyle, LinearGradient linearGradient, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = header;
        this.widget_theme = theme;
        this.widget_separator_config = separatorConfig;
        this.id = str;
        this.analytics = analytics;
        this.tab_style = tabStyle;
        this.background_asset_id = str2;
        this.view_type = viewType;
        this.frequency_capping = frequencyCapping;
        this.entity_id = str3;
        this.entity_type = str4;
        this.container_style = containerStyle;
        this.change_tabs_on_scroll = z;
        this.custom_style = customStyle;
        this.background_gradient = linearGradient;
        this.tabs = Internal.immutableCopyOf("tabs", list);
        this.info = Internal.immutableCopyOf("info", list2);
    }
}
