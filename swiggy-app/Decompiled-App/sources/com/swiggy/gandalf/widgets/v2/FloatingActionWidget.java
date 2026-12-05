package com.swiggy.gandalf.widgets.v2;

import com.appsflyer.AdRevenueScheme;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0004=>?@B©\u0001\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b$\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b(\u0010'R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b)\u0010'R\u001a\u0010\u000f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b*\u0010 R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00107\u001a\u0004\b8\u00109R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010:\u001a\u0004\b;\u0010<¨\u0006A"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$Item;", FirebaseAnalytics.Param.ITEMS, "", "cta_label", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$Icon;", "cta_icon", "close_icon", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "list_style", "list_item_style", "item_cta_style", AdRevenueScheme.PLACEMENT, "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode;", "mode", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "stroke_config", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment;", "alignment", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$Icon;Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$Icon;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment;Lokio/ByteString;)V", "Ljava/lang/String;", "getCta_label", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$Icon;", "getCta_icon", "()Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$Icon;", "getClose_icon", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getList_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getList_item_style", "getItem_cta_style", "getPlacement", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode;", "getMode", "()Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "getStroke_config", "()Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment;", "getAlignment", "()Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "Item", "Icon", "FABWidgetMode", "FABWidgetAlignment", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FloatingActionWidget extends Message {

    @NotNull
    public static final ProtoAdapter<FloatingActionWidget> ADAPTER = new p7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FloatingActionWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FloatingActionWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floating_action.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingActionWidget$FABWidgetAlignment#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final FABWidgetAlignment alignment;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingActionWidget$Icon#ADAPTER", jsonName = "closeIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Icon close_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingActionWidget$Icon#ADAPTER", jsonName = "ctaIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Icon cta_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaLabel", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String cta_label;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "itemCtaStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final ContainerStyle item_cta_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingActionWidget$Item#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Item> items;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "listItemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final ContainerStyle list_item_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "listStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final ContainerStyle list_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingActionWidget$FABWidgetMode#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final FABWidgetMode mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String placement;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingProgressButton$StrokeConfig#ADAPTER", jsonName = "strokeConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final FloatingProgressButton.StrokeConfig stroke_config;

    public FloatingActionWidget(List list, String str, Icon icon, Icon icon2, ContainerStyle containerStyle, ContainerStyle containerStyle2, ContainerStyle containerStyle3, String str2, FABWidgetMode fABWidgetMode, ImageInfoLayoutCard.Accessibility accessibility, Analytics analytics, FloatingProgressButton.StrokeConfig strokeConfig, FABWidgetAlignment fABWidgetAlignment, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : icon, (i2 & 8) != 0 ? null : icon2, (i2 & 16) != 0 ? null : containerStyle, (i2 & 32) != 0 ? null : containerStyle2, (i2 & 64) != 0 ? null : containerStyle3, (i2 & 128) == 0 ? str2 : "", (i2 & 256) != 0 ? FABWidgetMode.FAB_WIDGET_MODE_INVALID.INSTANCE : fABWidgetMode, (i2 & 512) != 0 ? null : accessibility, (i2 & 1024) != 0 ? null : analytics, (i2 & Barcode.FORMAT_PDF417) == 0 ? strokeConfig : null, (i2 & 4096) != 0 ? FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE : fABWidgetAlignment, (i2 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static FloatingActionWidget a(FloatingActionWidget floatingActionWidget, List list, Icon icon, Icon icon2, ContainerStyle containerStyle, ContainerStyle containerStyle2, ContainerStyle containerStyle3, ImageInfoLayoutCard.Accessibility accessibility, Analytics analytics, FloatingProgressButton.StrokeConfig strokeConfig, ByteString byteString) {
        String str = floatingActionWidget.cta_label;
        String str2 = floatingActionWidget.placement;
        FABWidgetMode fABWidgetMode = floatingActionWidget.mode;
        FABWidgetAlignment fABWidgetAlignment = floatingActionWidget.alignment;
        floatingActionWidget.getClass();
        return new FloatingActionWidget(list, str, icon, icon2, containerStyle, containerStyle2, containerStyle3, str2, fABWidgetMode, accessibility, analytics, strokeConfig, fABWidgetAlignment, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FloatingActionWidget)) {
            return false;
        }
        FloatingActionWidget floatingActionWidget = (FloatingActionWidget) obj;
        return Intrinsics.e(unknownFields(), floatingActionWidget.unknownFields()) && Intrinsics.e(this.items, floatingActionWidget.items) && Intrinsics.e(this.cta_label, floatingActionWidget.cta_label) && Intrinsics.e(this.cta_icon, floatingActionWidget.cta_icon) && Intrinsics.e(this.close_icon, floatingActionWidget.close_icon) && Intrinsics.e(this.list_style, floatingActionWidget.list_style) && Intrinsics.e(this.list_item_style, floatingActionWidget.list_item_style) && Intrinsics.e(this.item_cta_style, floatingActionWidget.item_cta_style) && Intrinsics.e(this.placement, floatingActionWidget.placement) && Intrinsics.e(this.mode, floatingActionWidget.mode) && Intrinsics.e(this.accessibility, floatingActionWidget.accessibility) && Intrinsics.e(this.analytics, floatingActionWidget.analytics) && Intrinsics.e(this.stroke_config, floatingActionWidget.stroke_config) && Intrinsics.e(this.alignment, floatingActionWidget.alignment);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final FABWidgetAlignment getAlignment() {
        return this.alignment;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Icon getClose_icon() {
        return this.close_icon;
    }

    public final Icon getCta_icon() {
        return this.cta_icon;
    }

    @NotNull
    public final String getCta_label() {
        return this.cta_label;
    }

    public final ContainerStyle getItem_cta_style() {
        return this.item_cta_style;
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
    }

    public final ContainerStyle getList_item_style() {
        return this.list_item_style;
    }

    public final ContainerStyle getList_style() {
        return this.list_style;
    }

    @NotNull
    public final FABWidgetMode getMode() {
        return this.mode;
    }

    @NotNull
    public final String getPlacement() {
        return this.placement;
    }

    public final FloatingProgressButton.StrokeConfig getStroke_config() {
        return this.stroke_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.items), 37, this.cta_label);
        Icon icon = this.cta_icon;
        int iHashCode = (iB + (icon != null ? icon.hashCode() : 0)) * 37;
        Icon icon2 = this.close_icon;
        int iHashCode2 = (iHashCode + (icon2 != null ? icon2.hashCode() : 0)) * 37;
        ContainerStyle containerStyle = this.list_style;
        int iHashCode3 = (iHashCode2 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        ContainerStyle containerStyle2 = this.list_item_style;
        int iHashCode4 = (iHashCode3 + (containerStyle2 != null ? containerStyle2.hashCode() : 0)) * 37;
        ContainerStyle containerStyle3 = this.item_cta_style;
        int iHashCode5 = (this.mode.hashCode() + defpackage.w.b((iHashCode4 + (containerStyle3 != null ? containerStyle3.hashCode() : 0)) * 37, 37, this.placement)) * 37;
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iHashCode6 = (iHashCode5 + (accessibility != null ? accessibility.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode7 = (iHashCode6 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        FloatingProgressButton.StrokeConfig strokeConfig = this.stroke_config;
        int iHashCode8 = this.alignment.hashCode() + ((iHashCode7 + (strokeConfig != null ? strokeConfig.hashCode() : 0)) * 37);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        com.google.android.gms.internal.ads.a.v("cta_label=", Internal.sanitize(this.cta_label), arrayList);
        Icon icon = this.cta_icon;
        if (icon != null) {
            arrayList.add("cta_icon=" + icon);
        }
        Icon icon2 = this.close_icon;
        if (icon2 != null) {
            arrayList.add("close_icon=" + icon2);
        }
        ContainerStyle containerStyle = this.list_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("list_style=", containerStyle, arrayList);
        }
        ContainerStyle containerStyle2 = this.list_item_style;
        if (containerStyle2 != null) {
            com.swiggy.assure.v1.x0.x("list_item_style=", containerStyle2, arrayList);
        }
        ContainerStyle containerStyle3 = this.item_cta_style;
        if (containerStyle3 != null) {
            com.swiggy.assure.v1.x0.x("item_cta_style=", containerStyle3, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("placement=", Internal.sanitize(this.placement), arrayList);
        arrayList.add("mode=" + this.mode);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            h.y("accessibility=", accessibility, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        FloatingProgressButton.StrokeConfig strokeConfig = this.stroke_config;
        if (strokeConfig != null) {
            arrayList.add("stroke_config=" + strokeConfig);
        }
        arrayList.add("alignment=" + this.alignment);
        return CollectionsKt.b0(arrayList, ", ", "FloatingActionWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FAB_WIDGET_ALIGNMENT_INVALID", "FAB_WIDGET_ALIGNMENT_LEFT", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment$FAB_WIDGET_ALIGNMENT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment$FAB_WIDGET_ALIGNMENT_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class FABWidgetAlignment implements WireEnum {

        @NotNull
        public static final ProtoAdapter<FABWidgetAlignment> ADAPTER = new q7(kotlin.jvm.internal.q.a(FABWidgetAlignment.class), Syntax.PROTO_3, FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26727a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment$FAB_WIDGET_ALIGNMENT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FAB_WIDGET_ALIGNMENT_INVALID extends FABWidgetAlignment {

            @NotNull
            public static final FAB_WIDGET_ALIGNMENT_INVALID INSTANCE = new FAB_WIDGET_ALIGNMENT_INVALID();

            private FAB_WIDGET_ALIGNMENT_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FAB_WIDGET_ALIGNMENT_INVALID);
            }

            public final int hashCode() {
                return 148691619;
            }

            public final String toString() {
                return "FAB_WIDGET_ALIGNMENT_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment$FAB_WIDGET_ALIGNMENT_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FAB_WIDGET_ALIGNMENT_LEFT extends FABWidgetAlignment {

            @NotNull
            public static final FAB_WIDGET_ALIGNMENT_LEFT INSTANCE = new FAB_WIDGET_ALIGNMENT_LEFT();

            private FAB_WIDGET_ALIGNMENT_LEFT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FAB_WIDGET_ALIGNMENT_LEFT);
            }

            public final int hashCode() {
                return -1234153797;
            }

            public final String toString() {
                return "FAB_WIDGET_ALIGNMENT_LEFT";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetAlignment;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends FABWidgetAlignment {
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

            @Override // com.swiggy.gandalf.widgets.v2.FloatingActionWidget.FABWidgetAlignment, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26728a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private FABWidgetAlignment(int i2) {
            this.f26727a = i2;
        }

        @NotNull
        public static final FABWidgetAlignment fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : FAB_WIDGET_ALIGNMENT_LEFT.INSTANCE;
            }
            return FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26728a() {
            return this.f26727a;
        }

        public /* synthetic */ FABWidgetAlignment(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FAB_WIDGET_MODE_INVALID", "FAB_WIDGET_MODE_SINGLE", "FAB_WIDGET_MODE_MULTIPLE", "FAB_WIDGET_MODE_MULTIPLE_RADIAL", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode$FAB_WIDGET_MODE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode$FAB_WIDGET_MODE_MULTIPLE;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode$FAB_WIDGET_MODE_MULTIPLE_RADIAL;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode$FAB_WIDGET_MODE_SINGLE;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class FABWidgetMode implements WireEnum {

        @NotNull
        public static final ProtoAdapter<FABWidgetMode> ADAPTER = new r7(kotlin.jvm.internal.q.a(FABWidgetMode.class), Syntax.PROTO_3, FAB_WIDGET_MODE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26728a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static FABWidgetMode a(int i2) {
                if (i2 == 0) {
                    return FAB_WIDGET_MODE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return FAB_WIDGET_MODE_SINGLE.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : FAB_WIDGET_MODE_MULTIPLE_RADIAL.INSTANCE;
                }
                return FAB_WIDGET_MODE_MULTIPLE.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode$FAB_WIDGET_MODE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FAB_WIDGET_MODE_INVALID extends FABWidgetMode {

            @NotNull
            public static final FAB_WIDGET_MODE_INVALID INSTANCE = new FAB_WIDGET_MODE_INVALID();

            private FAB_WIDGET_MODE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FAB_WIDGET_MODE_INVALID);
            }

            public final int hashCode() {
                return 1595622067;
            }

            public final String toString() {
                return "FAB_WIDGET_MODE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode$FAB_WIDGET_MODE_MULTIPLE;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FAB_WIDGET_MODE_MULTIPLE extends FABWidgetMode {

            @NotNull
            public static final FAB_WIDGET_MODE_MULTIPLE INSTANCE = new FAB_WIDGET_MODE_MULTIPLE();

            private FAB_WIDGET_MODE_MULTIPLE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FAB_WIDGET_MODE_MULTIPLE);
            }

            public final int hashCode() {
                return -2045285196;
            }

            public final String toString() {
                return "FAB_WIDGET_MODE_MULTIPLE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode$FAB_WIDGET_MODE_MULTIPLE_RADIAL;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FAB_WIDGET_MODE_MULTIPLE_RADIAL extends FABWidgetMode {

            @NotNull
            public static final FAB_WIDGET_MODE_MULTIPLE_RADIAL INSTANCE = new FAB_WIDGET_MODE_MULTIPLE_RADIAL();

            private FAB_WIDGET_MODE_MULTIPLE_RADIAL() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FAB_WIDGET_MODE_MULTIPLE_RADIAL);
            }

            public final int hashCode() {
                return -61080566;
            }

            public final String toString() {
                return "FAB_WIDGET_MODE_MULTIPLE_RADIAL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode$FAB_WIDGET_MODE_SINGLE;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FAB_WIDGET_MODE_SINGLE extends FABWidgetMode {

            @NotNull
            public static final FAB_WIDGET_MODE_SINGLE INSTANCE = new FAB_WIDGET_MODE_SINGLE();

            private FAB_WIDGET_MODE_SINGLE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FAB_WIDGET_MODE_SINGLE);
            }

            public final int hashCode() {
                return -82728980;
            }

            public final String toString() {
                return "FAB_WIDGET_MODE_SINGLE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$FABWidgetMode;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends FABWidgetMode {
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

            @Override // com.swiggy.gandalf.widgets.v2.FloatingActionWidget.FABWidgetMode, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26728a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private FABWidgetMode(int i2) {
            this.f26728a = i2;
        }

        @NotNull
        public static final FABWidgetMode fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26728a() {
            return this.f26728a;
        }

        public /* synthetic */ FABWidgetMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$Icon;", "Lcom/squareup/wire/Message;", "", "", "id", "color", "lottie_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getColor", "getLottie_url", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Icon extends Message {

        @NotNull
        public static final ProtoAdapter<Icon> ADAPTER = new s7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Icon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FloatingActionWidget.Icon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floating_action.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String lottie_url;

        public /* synthetic */ Icon(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static Icon a(Icon icon, ByteString byteString) {
            String str = icon.id;
            String str2 = icon.color;
            String str3 = icon.lottie_url;
            icon.getClass();
            return new Icon(str, str2, str3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) obj;
            return Intrinsics.e(unknownFields(), icon.unknownFields()) && Intrinsics.e(this.id, icon.id) && Intrinsics.e(this.color, icon.color) && Intrinsics.e(this.lottie_url, icon.lottie_url);
        }

        @NotNull
        public final String getColor() {
            return this.color;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getLottie_url() {
            return this.lottie_url;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.lottie_url.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.color);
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
            com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
            com.google.android.gms.internal.ads.a.v("lottie_url=", Internal.sanitize(this.lottie_url), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Icon{", "}", null, 56);
        }

        public Icon() {
            this(null, null, null, null, 15, null);
        }

        public Icon(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.color = str2;
            this.lottie_url = str3;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$Item;", "Lcom/squareup/wire/Message;", "", "", "id", "name", Constants.ScionAnalytics.PARAM_LABEL, "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$Icon;", "icon", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "angle", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$Icon;Lcom/swiggy/gandalf/widgets/v2/Cta;FLcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "getLabel", "Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$Icon;", "getIcon", "()Lcom/swiggy/gandalf/widgets/v2/FloatingActionWidget$Icon;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "F", "getAngle", "()F", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Item extends Message {

        @NotNull
        public static final ProtoAdapter<Item> ADAPTER = new t7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Item.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FloatingActionWidget.Item", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floating_action.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final Analytics analytics;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final float angle;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Cta cta;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingActionWidget$Icon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Icon icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String label;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String name;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final TextInfo text;

        public /* synthetic */ Item(String str, String str2, String str3, Icon icon, Cta cta, float f2, TextInfo textInfo, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : icon, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 64) != 0 ? null : textInfo, (i2 & 128) != 0 ? null : analytics, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
        }

        public static Item a(Item item, Icon icon, Cta cta, TextInfo textInfo, Analytics analytics, ByteString byteString) {
            String str = item.id;
            String str2 = item.name;
            String str3 = item.label;
            float f2 = item.angle;
            item.getClass();
            return new Item(str, str2, str3, icon, cta, f2, textInfo, analytics, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Item)) {
                return false;
            }
            Item item = (Item) obj;
            return Intrinsics.e(unknownFields(), item.unknownFields()) && Intrinsics.e(this.id, item.id) && Intrinsics.e(this.name, item.name) && Intrinsics.e(this.label, item.label) && Intrinsics.e(this.icon, item.icon) && Intrinsics.e(this.cta, item.cta) && this.angle == item.angle && Intrinsics.e(this.text, item.text) && Intrinsics.e(this.analytics, item.analytics);
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public final float getAngle() {
            return this.angle;
        }

        public final Cta getCta() {
            return this.cta;
        }

        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final TextInfo getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name), 37, this.label);
            Icon icon = this.icon;
            int iHashCode = (iB + (icon != null ? icon.hashCode() : 0)) * 37;
            Cta cta = this.cta;
            int iC = androidx.appcompat.widget.a1.c(this.angle, (iHashCode + (cta != null ? cta.hashCode() : 0)) * 37, 37);
            TextInfo textInfo = this.text;
            int iHashCode2 = (iC + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
            Analytics analytics = this.analytics;
            int iHashCode3 = iHashCode2 + (analytics != null ? analytics.hashCode() : 0);
            this.hashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
            com.google.android.gms.internal.ads.a.v("label=", Internal.sanitize(this.label), arrayList);
            Icon icon = this.icon;
            if (icon != null) {
                arrayList.add("icon=" + icon);
            }
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            com.google.android.gms.internal.ads.a.p("angle=", this.angle, arrayList);
            TextInfo textInfo = this.text;
            if (textInfo != null) {
                h.z("text=", textInfo, arrayList);
            }
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "Item{", "}", null, 56);
        }

        public Item() {
            this(null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, 511, null);
        }

        public Item(@NotNull String str, @NotNull String str2, @NotNull String str3, Icon icon, Cta cta, float f2, TextInfo textInfo, Analytics analytics, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.name = str2;
            this.label = str3;
            this.icon = icon;
            this.cta = cta;
            this.angle = f2;
            this.text = textInfo;
            this.analytics = analytics;
        }
    }

    public FloatingActionWidget() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public FloatingActionWidget(@NotNull List<Item> list, @NotNull String str, Icon icon, Icon icon2, ContainerStyle containerStyle, ContainerStyle containerStyle2, ContainerStyle containerStyle3, @NotNull String str2, @NotNull FABWidgetMode fABWidgetMode, ImageInfoLayoutCard.Accessibility accessibility, Analytics analytics, FloatingProgressButton.StrokeConfig strokeConfig, @NotNull FABWidgetAlignment fABWidgetAlignment, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cta_label = str;
        this.cta_icon = icon;
        this.close_icon = icon2;
        this.list_style = containerStyle;
        this.list_item_style = containerStyle2;
        this.item_cta_style = containerStyle3;
        this.placement = str2;
        this.mode = fABWidgetMode;
        this.accessibility = accessibility;
        this.analytics = analytics;
        this.stroke_config = strokeConfig;
        this.alignment = fABWidgetAlignment;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
    }
}
