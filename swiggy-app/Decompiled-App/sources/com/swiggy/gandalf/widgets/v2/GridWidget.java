package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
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
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BÝ\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001b\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u00102R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b7\u00108R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010;R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010B\u001a\u0004\bC\u0010DR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\u0019\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00100\u001a\u0004\bH\u00102R\u001a\u0010\u001a\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u00100\u001a\u0004\bI\u00102R\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010\u001d\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010J\u001a\u0004\bM\u0010LR\u001a\u0010\u001e\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010J\u001a\u0004\bN\u0010LR\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010O\u001a\u0004\bP\u0010QR\u001c\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010R\u001a\u0004\bS\u0010T¨\u0006U"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GridWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;", "image_grid_cards", "", "id", "Lcom/swiggy/gandalf/widgets/v2/GridElements;", "grid_elements", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "footer", "Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta;", "meta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "entity_id", "entity_type", "", "show_arrow", "show_scroll_indicator", "disable_entrance_animation", "Lcom/swiggy/gandalf/widgets/v2/ScrollIndicatorConfig;", "scroll_indicator_config", "Lcom/swiggy/gandalf/widgets/v2/ExploreMoreCard;", "explore_more", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Header;Lcom/swiggy/gandalf/widgets/v2/Layout;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/GridElements;Lcom/swiggy/gandalf/widgets/v2/Footer;Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Ljava/lang/String;Ljava/lang/String;ZZZLcom/swiggy/gandalf/widgets/v2/ScrollIndicatorConfig;Lcom/swiggy/gandalf/widgets/v2/ExploreMoreCard;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;", "getImage_grid_cards", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/GridElements;", "getGrid_elements", "()Lcom/swiggy/gandalf/widgets/v2/GridElements;", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "getFooter", "()Lcom/swiggy/gandalf/widgets/v2/Footer;", "Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta;", "getMeta", "()Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getEntity_id", "getEntity_type", "Z", "getShow_arrow", "()Z", "getShow_scroll_indicator", "getDisable_entrance_animation", "Lcom/swiggy/gandalf/widgets/v2/ScrollIndicatorConfig;", "getScroll_indicator_config", "()Lcom/swiggy/gandalf/widgets/v2/ScrollIndicatorConfig;", "Lcom/swiggy/gandalf/widgets/v2/ExploreMoreCard;", "getExplore_more", "()Lcom/swiggy/gandalf/widgets/v2/ExploreMoreCard;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GridWidget extends Message {

    @NotNull
    public static final ProtoAdapter<GridWidget> ADAPTER = new n9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GridWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GridWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final AnimationConfig animation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "disableEntranceAnimation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final boolean disable_entrance_animation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ExploreMoreCard#ADAPTER", jsonName = "exploreMore", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final ExploreMoreCard explore_more;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Footer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Footer footer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GridElements#ADAPTER", jsonName = "gridElements", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final GridElements grid_elements;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Header header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard#ADAPTER", jsonName = "imageGridCards", oneofName = "grid_cards", schemaIndex = 2, tag = 3)
    private final ImageInfoLayoutCard image_grid_cards;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Layout layout;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GridWidgetMeta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final GridWidgetMeta meta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollIndicatorConfig#ADAPTER", jsonName = "scrollIndicatorConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final ScrollIndicatorConfig scroll_indicator_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showArrow", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean show_arrow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showScrollIndicator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final boolean show_scroll_indicator;

    public /* synthetic */ GridWidget(Header header, Layout layout, ImageInfoLayoutCard imageInfoLayoutCard, String str, GridElements gridElements, Footer footer, GridWidgetMeta gridWidgetMeta, Analytics analytics, AnimationConfig animationConfig, ScrollAnchor scrollAnchor, FrequencyCapping frequencyCapping, String str2, String str3, boolean z, boolean z2, boolean z3, ScrollIndicatorConfig scrollIndicatorConfig, ExploreMoreCard exploreMoreCard, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? null : layout, (i2 & 4) != 0 ? null : imageInfoLayoutCard, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? null : gridElements, (i2 & 32) != 0 ? null : footer, (i2 & 64) != 0 ? null : gridWidgetMeta, (i2 & 128) != 0 ? null : analytics, (i2 & 256) != 0 ? null : animationConfig, (i2 & 512) != 0 ? null : scrollAnchor, (i2 & 1024) != 0 ? null : frequencyCapping, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str2, (i2 & 4096) == 0 ? str3 : "", (i2 & 8192) != 0 ? false : z, (i2 & 16384) != 0 ? false : z2, (i2 & MessageValidator.MAX_MESSAGE_LEN) == 0 ? z3 : false, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : scrollIndicatorConfig, (i2 & 131072) != 0 ? null : exploreMoreCard, (i2 & 262144) != 0 ? ByteString.f88811d : byteString);
    }

    public static GridWidget a(GridWidget gridWidget, Header header, Layout layout, ImageInfoLayoutCard imageInfoLayoutCard, String str, GridElements gridElements, Footer footer, GridWidgetMeta gridWidgetMeta, Analytics analytics, AnimationConfig animationConfig, ScrollAnchor scrollAnchor, FrequencyCapping frequencyCapping, ScrollIndicatorConfig scrollIndicatorConfig, ExploreMoreCard exploreMoreCard, ByteString byteString, int i2) {
        Header header2 = (i2 & 1) != 0 ? gridWidget.header_ : header;
        Layout layout2 = (i2 & 2) != 0 ? gridWidget.layout : layout;
        ImageInfoLayoutCard imageInfoLayoutCard2 = (i2 & 4) != 0 ? gridWidget.image_grid_cards : imageInfoLayoutCard;
        String str2 = (i2 & 8) != 0 ? gridWidget.id : str;
        GridElements gridElements2 = (i2 & 16) != 0 ? gridWidget.grid_elements : gridElements;
        Footer footer2 = (i2 & 32) != 0 ? gridWidget.footer : footer;
        GridWidgetMeta gridWidgetMeta2 = (i2 & 64) != 0 ? gridWidget.meta : gridWidgetMeta;
        Analytics analytics2 = (i2 & 128) != 0 ? gridWidget.analytics : analytics;
        AnimationConfig animationConfig2 = (i2 & 256) != 0 ? gridWidget.animation : animationConfig;
        ScrollAnchor scrollAnchor2 = (i2 & 512) != 0 ? gridWidget.scroll_anchor : scrollAnchor;
        FrequencyCapping frequencyCapping2 = (i2 & 1024) != 0 ? gridWidget.frequency_capping : frequencyCapping;
        String str3 = gridWidget.entity_id;
        String str4 = gridWidget.entity_type;
        boolean z = gridWidget.show_arrow;
        boolean z2 = gridWidget.show_scroll_indicator;
        boolean z3 = gridWidget.disable_entrance_animation;
        ScrollIndicatorConfig scrollIndicatorConfig2 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? gridWidget.scroll_indicator_config : scrollIndicatorConfig;
        ExploreMoreCard exploreMoreCard2 = (i2 & 131072) != 0 ? gridWidget.explore_more : exploreMoreCard;
        ByteString byteStringUnknownFields = (i2 & 262144) != 0 ? gridWidget.unknownFields() : byteString;
        gridWidget.getClass();
        return new GridWidget(header2, layout2, imageInfoLayoutCard2, str2, gridElements2, footer2, gridWidgetMeta2, analytics2, animationConfig2, scrollAnchor2, frequencyCapping2, str3, str4, z, z2, z3, scrollIndicatorConfig2, exploreMoreCard2, byteStringUnknownFields);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GridWidget)) {
            return false;
        }
        GridWidget gridWidget = (GridWidget) obj;
        return Intrinsics.e(unknownFields(), gridWidget.unknownFields()) && Intrinsics.e(this.header_, gridWidget.header_) && Intrinsics.e(this.layout, gridWidget.layout) && Intrinsics.e(this.image_grid_cards, gridWidget.image_grid_cards) && Intrinsics.e(this.id, gridWidget.id) && Intrinsics.e(this.grid_elements, gridWidget.grid_elements) && Intrinsics.e(this.footer, gridWidget.footer) && Intrinsics.e(this.meta, gridWidget.meta) && Intrinsics.e(this.analytics, gridWidget.analytics) && Intrinsics.e(this.animation, gridWidget.animation) && Intrinsics.e(this.scroll_anchor, gridWidget.scroll_anchor) && Intrinsics.e(this.frequency_capping, gridWidget.frequency_capping) && Intrinsics.e(this.entity_id, gridWidget.entity_id) && Intrinsics.e(this.entity_type, gridWidget.entity_type) && this.show_arrow == gridWidget.show_arrow && this.show_scroll_indicator == gridWidget.show_scroll_indicator && this.disable_entrance_animation == gridWidget.disable_entrance_animation && Intrinsics.e(this.scroll_indicator_config, gridWidget.scroll_indicator_config) && Intrinsics.e(this.explore_more, gridWidget.explore_more);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final AnimationConfig getAnimation() {
        return this.animation;
    }

    public final boolean getDisable_entrance_animation() {
        return this.disable_entrance_animation;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    @NotNull
    public final String getEntity_type() {
        return this.entity_type;
    }

    public final ExploreMoreCard getExplore_more() {
        return this.explore_more;
    }

    public final Footer getFooter() {
        return this.footer;
    }

    public final FrequencyCapping getFrequency_capping() {
        return this.frequency_capping;
    }

    public final GridElements getGrid_elements() {
        return this.grid_elements;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final ImageInfoLayoutCard getImage_grid_cards() {
        return this.image_grid_cards;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final GridWidgetMeta getMeta() {
        return this.meta;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
    }

    public final ScrollIndicatorConfig getScroll_indicator_config() {
        return this.scroll_indicator_config;
    }

    public final boolean getShow_arrow() {
        return this.show_arrow;
    }

    public final boolean getShow_scroll_indicator() {
        return this.show_scroll_indicator;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Header header = this.header_;
        int iHashCode2 = (iHashCode + (header != null ? header.hashCode() : 0)) * 37;
        Layout layout = this.layout;
        int iHashCode3 = (iHashCode2 + (layout != null ? layout.hashCode() : 0)) * 37;
        ImageInfoLayoutCard imageInfoLayoutCard = this.image_grid_cards;
        int iB = defpackage.w.b((iHashCode3 + (imageInfoLayoutCard != null ? imageInfoLayoutCard.hashCode() : 0)) * 37, 37, this.id);
        GridElements gridElements = this.grid_elements;
        int iHashCode4 = (iB + (gridElements != null ? gridElements.hashCode() : 0)) * 37;
        Footer footer = this.footer;
        int iHashCode5 = (iHashCode4 + (footer != null ? footer.hashCode() : 0)) * 37;
        GridWidgetMeta gridWidgetMeta = this.meta;
        int iHashCode6 = (iHashCode5 + (gridWidgetMeta != null ? gridWidgetMeta.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode7 = (iHashCode6 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        AnimationConfig animationConfig = this.animation;
        int iHashCode8 = (iHashCode7 + (animationConfig != null ? animationConfig.hashCode() : 0)) * 37;
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode9 = (iHashCode8 + (scrollAnchor != null ? scrollAnchor.hashCode() : 0)) * 37;
        FrequencyCapping frequencyCapping = this.frequency_capping;
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b((iHashCode9 + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37, 37, this.entity_id), 37, this.entity_type), 37, this.show_arrow), 37, this.show_scroll_indicator), 37, this.disable_entrance_animation);
        ScrollIndicatorConfig scrollIndicatorConfig = this.scroll_indicator_config;
        int iHashCode10 = (iC + (scrollIndicatorConfig != null ? scrollIndicatorConfig.hashCode() : 0)) * 37;
        ExploreMoreCard exploreMoreCard = this.explore_more;
        int iHashCode11 = iHashCode10 + (exploreMoreCard != null ? exploreMoreCard.hashCode() : 0);
        this.hashCode = iHashCode11;
        return iHashCode11;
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
            h.x("header_=", header, arrayList);
        }
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        ImageInfoLayoutCard imageInfoLayoutCard = this.image_grid_cards;
        if (imageInfoLayoutCard != null) {
            arrayList.add("image_grid_cards=" + imageInfoLayoutCard);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        GridElements gridElements = this.grid_elements;
        if (gridElements != null) {
            arrayList.add("grid_elements=" + gridElements);
        }
        Footer footer = this.footer;
        if (footer != null) {
            arrayList.add("footer=" + footer);
        }
        GridWidgetMeta gridWidgetMeta = this.meta;
        if (gridWidgetMeta != null) {
            arrayList.add("meta=" + gridWidgetMeta);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        AnimationConfig animationConfig = this.animation;
        if (animationConfig != null) {
            arrayList.add("animation=" + animationConfig);
        }
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        com.appsflyer.internal.k.y("show_arrow=", arrayList, this.show_arrow);
        com.appsflyer.internal.k.y("show_scroll_indicator=", arrayList, this.show_scroll_indicator);
        com.appsflyer.internal.k.y("disable_entrance_animation=", arrayList, this.disable_entrance_animation);
        ScrollIndicatorConfig scrollIndicatorConfig = this.scroll_indicator_config;
        if (scrollIndicatorConfig != null) {
            arrayList.add("scroll_indicator_config=" + scrollIndicatorConfig);
        }
        ExploreMoreCard exploreMoreCard = this.explore_more;
        if (exploreMoreCard != null) {
            arrayList.add("explore_more=" + exploreMoreCard);
        }
        return CollectionsKt.b0(arrayList, ", ", "GridWidget{", "}", null, 56);
    }

    public GridWidget() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, 524287, null);
    }

    public GridWidget(Header header, Layout layout, ImageInfoLayoutCard imageInfoLayoutCard, @NotNull String str, GridElements gridElements, Footer footer, GridWidgetMeta gridWidgetMeta, Analytics analytics, AnimationConfig animationConfig, ScrollAnchor scrollAnchor, FrequencyCapping frequencyCapping, @NotNull String str2, @NotNull String str3, boolean z, boolean z2, boolean z3, ScrollIndicatorConfig scrollIndicatorConfig, ExploreMoreCard exploreMoreCard, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = header;
        this.layout = layout;
        this.image_grid_cards = imageInfoLayoutCard;
        this.id = str;
        this.grid_elements = gridElements;
        this.footer = footer;
        this.meta = gridWidgetMeta;
        this.analytics = analytics;
        this.animation = animationConfig;
        this.scroll_anchor = scrollAnchor;
        this.frequency_capping = frequencyCapping;
        this.entity_id = str2;
        this.entity_type = str3;
        this.show_arrow = z;
        this.show_scroll_indicator = z2;
        this.disable_entrance_animation = z3;
        this.scroll_indicator_config = scrollIndicatorConfig;
        this.explore_more = exploreMoreCard;
    }
}
