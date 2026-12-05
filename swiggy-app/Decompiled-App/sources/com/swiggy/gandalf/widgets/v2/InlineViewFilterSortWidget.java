package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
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
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b5\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002WXBÛ\u0001\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\b\u0002\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b1\u0010*R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00105\u001a\u0004\b6\u00107R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00108\u001a\u0004\b9\u0010:R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010>\u001a\u0004\b?\u0010@R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010D\u001a\u0004\bE\u0010FR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010G\u001a\u0004\bH\u0010IR\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010J\u001a\u0004\bK\u0010LR\"\u0010!\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010J\u0012\u0004\bN\u0010O\u001a\u0004\bM\u0010LR\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010P\u001a\u0004\bQ\u0010RR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010S\u001a\u0004\bT\u0010UR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010S\u001a\u0004\bV\u0010U¨\u0006Y"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/SortConfig;", "sort_configs", "", "restaurant_count", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Facet;", "facet_list", "Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig;", "fixed_facet_config", "Lcom/swiggy/gandalf/widgets/v2/QuickFacetConfig;", "quick_facet_config", "result_count", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type;", "type", "Lcom/swiggy/gandalf/widgets/v2/SortViewConfig;", "sort_view_config", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType;", "ui_type", "Lcom/swiggy/gandalf/widgets/v2/MoreFilter;", "more_filter", "Lcom/swiggy/gandalf/widgets/v2/GridElements;", "ftue_loader", "pmm_lottie", "Lcom/swiggy/gandalf/widgets/v2/PmmConfig;", "pmm_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;ILjava/util/List;Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig;Lcom/swiggy/gandalf/widgets/v2/QuickFacetConfig;ILcom/swiggy/gandalf/widgets/v2/Layout;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type;Lcom/swiggy/gandalf/widgets/v2/SortViewConfig;Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType;Lcom/swiggy/gandalf/widgets/v2/MoreFilter;Lcom/swiggy/gandalf/widgets/v2/GridElements;Lcom/swiggy/gandalf/widgets/v2/GridElements;Lcom/swiggy/gandalf/widgets/v2/PmmConfig;Lokio/ByteString;)V", "I", "getRestaurant_count", "()I", "Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig;", "getFixed_facet_config", "()Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig;", "Lcom/swiggy/gandalf/widgets/v2/QuickFacetConfig;", "getQuick_facet_config", "()Lcom/swiggy/gandalf/widgets/v2/QuickFacetConfig;", "getResult_count", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type;", "Lcom/swiggy/gandalf/widgets/v2/SortViewConfig;", "getSort_view_config", "()Lcom/swiggy/gandalf/widgets/v2/SortViewConfig;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType;", "getUi_type", "()Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType;", "Lcom/swiggy/gandalf/widgets/v2/MoreFilter;", "getMore_filter", "()Lcom/swiggy/gandalf/widgets/v2/MoreFilter;", "Lcom/swiggy/gandalf/widgets/v2/GridElements;", "getFtue_loader", "()Lcom/swiggy/gandalf/widgets/v2/GridElements;", "getPmm_lottie", "getPmm_lottie$annotations", "()V", "Lcom/swiggy/gandalf/widgets/v2/PmmConfig;", "getPmm_config", "()Lcom/swiggy/gandalf/widgets/v2/PmmConfig;", "Ljava/util/List;", "getSort_configs", "()Ljava/util/List;", "getFacet_list", "Type", "UIType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InlineViewFilterSortWidget extends Message {

    @NotNull
    public static final ProtoAdapter<InlineViewFilterSortWidget> ADAPTER = new rb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InlineViewFilterSortWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.InlineViewFilterSortWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/filter_sort.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$Facet#ADAPTER", jsonName = "facetList", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<FacetWidget.Facet> facet_list;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FixedFacetConfig#ADAPTER", jsonName = "fixedFacetConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final FixedFacetConfig fixed_facet_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GridElements#ADAPTER", jsonName = "ftueLoader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final GridElements ftue_loader;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Layout layout;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MoreFilter#ADAPTER", jsonName = "moreFilter", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final MoreFilter more_filter;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PmmConfig#ADAPTER", jsonName = "pmmConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final PmmConfig pmm_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GridElements#ADAPTER", jsonName = "pmmLottie", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final GridElements pmm_lottie;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.QuickFacetConfig#ADAPTER", jsonName = "quickFacetConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final QuickFacetConfig quick_facet_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "restaurantCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int restaurant_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "resultCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int result_count;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SortConfig#ADAPTER", jsonName = "sortConfigs", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<SortConfig> sort_configs;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SortViewConfig#ADAPTER", jsonName = "sortViewConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final SortViewConfig sort_view_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InlineViewFilterSortWidget$Type#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final Type type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InlineViewFilterSortWidget$UIType#ADAPTER", jsonName = "uiType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final UIType ui_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String widget_id;

    public InlineViewFilterSortWidget(List list, int i2, List list2, FixedFacetConfig fixedFacetConfig, QuickFacetConfig quickFacetConfig, int i3, Layout layout, String str, ScrollAnchor scrollAnchor, Analytics analytics, Type type, SortViewConfig sortViewConfig, UIType uIType, MoreFilter moreFilter, GridElements gridElements, GridElements gridElements2, PmmConfig pmmConfig, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? EmptyList.f87280a : list, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? EmptyList.f87280a : list2, (i4 & 8) != 0 ? null : fixedFacetConfig, (i4 & 16) != 0 ? null : quickFacetConfig, (i4 & 32) == 0 ? i3 : 0, (i4 & 64) != 0 ? null : layout, (i4 & 128) != 0 ? "" : str, (i4 & 256) != 0 ? null : scrollAnchor, (i4 & 512) != 0 ? null : analytics, (i4 & 1024) != 0 ? Type.TYPE_INVALID.INSTANCE : type, (i4 & Barcode.FORMAT_PDF417) != 0 ? null : sortViewConfig, (i4 & 4096) != 0 ? UIType.UI_TYPE_INVALID.INSTANCE : uIType, (i4 & 8192) != 0 ? null : moreFilter, (i4 & 16384) != 0 ? null : gridElements, (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : gridElements2, (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : pmmConfig, (i4 & 131072) != 0 ? ByteString.f88811d : byteString);
    }

    public static InlineViewFilterSortWidget a(InlineViewFilterSortWidget inlineViewFilterSortWidget, List list, List list2, FixedFacetConfig fixedFacetConfig, QuickFacetConfig quickFacetConfig, Layout layout, ScrollAnchor scrollAnchor, Analytics analytics, SortViewConfig sortViewConfig, MoreFilter moreFilter, GridElements gridElements, GridElements gridElements2, PmmConfig pmmConfig, ByteString byteString) {
        int i2 = inlineViewFilterSortWidget.restaurant_count;
        int i3 = inlineViewFilterSortWidget.result_count;
        String str = inlineViewFilterSortWidget.widget_id;
        Type type = inlineViewFilterSortWidget.type;
        UIType uIType = inlineViewFilterSortWidget.ui_type;
        inlineViewFilterSortWidget.getClass();
        return new InlineViewFilterSortWidget(list, i2, list2, fixedFacetConfig, quickFacetConfig, i3, layout, str, scrollAnchor, analytics, type, sortViewConfig, uIType, moreFilter, gridElements, gridElements2, pmmConfig, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getPmm_lottie$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InlineViewFilterSortWidget)) {
            return false;
        }
        InlineViewFilterSortWidget inlineViewFilterSortWidget = (InlineViewFilterSortWidget) obj;
        return Intrinsics.e(unknownFields(), inlineViewFilterSortWidget.unknownFields()) && Intrinsics.e(this.sort_configs, inlineViewFilterSortWidget.sort_configs) && this.restaurant_count == inlineViewFilterSortWidget.restaurant_count && Intrinsics.e(this.facet_list, inlineViewFilterSortWidget.facet_list) && Intrinsics.e(this.fixed_facet_config, inlineViewFilterSortWidget.fixed_facet_config) && Intrinsics.e(this.quick_facet_config, inlineViewFilterSortWidget.quick_facet_config) && this.result_count == inlineViewFilterSortWidget.result_count && Intrinsics.e(this.layout, inlineViewFilterSortWidget.layout) && Intrinsics.e(this.widget_id, inlineViewFilterSortWidget.widget_id) && Intrinsics.e(this.scroll_anchor, inlineViewFilterSortWidget.scroll_anchor) && Intrinsics.e(this.analytics, inlineViewFilterSortWidget.analytics) && Intrinsics.e(this.type, inlineViewFilterSortWidget.type) && Intrinsics.e(this.sort_view_config, inlineViewFilterSortWidget.sort_view_config) && Intrinsics.e(this.ui_type, inlineViewFilterSortWidget.ui_type) && Intrinsics.e(this.more_filter, inlineViewFilterSortWidget.more_filter) && Intrinsics.e(this.ftue_loader, inlineViewFilterSortWidget.ftue_loader) && Intrinsics.e(this.pmm_lottie, inlineViewFilterSortWidget.pmm_lottie) && Intrinsics.e(this.pmm_config, inlineViewFilterSortWidget.pmm_config);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<FacetWidget.Facet> getFacet_list() {
        return this.facet_list;
    }

    public final FixedFacetConfig getFixed_facet_config() {
        return this.fixed_facet_config;
    }

    public final GridElements getFtue_loader() {
        return this.ftue_loader;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final MoreFilter getMore_filter() {
        return this.more_filter;
    }

    public final PmmConfig getPmm_config() {
        return this.pmm_config;
    }

    public final GridElements getPmm_lottie() {
        return this.pmm_lottie;
    }

    public final QuickFacetConfig getQuick_facet_config() {
        return this.quick_facet_config;
    }

    public final int getRestaurant_count() {
        return this.restaurant_count;
    }

    public final int getResult_count() {
        return this.result_count;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
    }

    @NotNull
    public final List<SortConfig> getSort_configs() {
        return this.sort_configs;
    }

    public final SortViewConfig getSort_view_config() {
        return this.sort_view_config;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    @NotNull
    public final UIType getUi_type() {
        return this.ui_type;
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
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.restaurant_count, androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.sort_configs), 37), 37, this.facet_list);
        FixedFacetConfig fixedFacetConfig = this.fixed_facet_config;
        int iHashCode = (iD + (fixedFacetConfig != null ? fixedFacetConfig.hashCode() : 0)) * 37;
        QuickFacetConfig quickFacetConfig = this.quick_facet_config;
        int iB = androidx.camera.camera2.internal.l.b(this.result_count, (iHashCode + (quickFacetConfig != null ? quickFacetConfig.hashCode() : 0)) * 37, 37);
        Layout layout = this.layout;
        int iB2 = defpackage.w.b((iB + (layout != null ? layout.hashCode() : 0)) * 37, 37, this.widget_id);
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode2 = (iB2 + (scrollAnchor != null ? scrollAnchor.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = (this.type.hashCode() + ((iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37)) * 37;
        SortViewConfig sortViewConfig = this.sort_view_config;
        int iHashCode4 = (this.ui_type.hashCode() + ((iHashCode3 + (sortViewConfig != null ? sortViewConfig.hashCode() : 0)) * 37)) * 37;
        MoreFilter moreFilter = this.more_filter;
        int iHashCode5 = (iHashCode4 + (moreFilter != null ? moreFilter.hashCode() : 0)) * 37;
        GridElements gridElements = this.ftue_loader;
        int iHashCode6 = (iHashCode5 + (gridElements != null ? gridElements.hashCode() : 0)) * 37;
        GridElements gridElements2 = this.pmm_lottie;
        int iHashCode7 = (iHashCode6 + (gridElements2 != null ? gridElements2.hashCode() : 0)) * 37;
        PmmConfig pmmConfig = this.pmm_config;
        int iHashCode8 = iHashCode7 + (pmmConfig != null ? pmmConfig.hashCode() : 0);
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
        if (!this.sort_configs.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("sort_configs=", arrayList, this.sort_configs);
        }
        com.appsflyer.internal.k.q(this.restaurant_count, "restaurant_count=", arrayList);
        if (!this.facet_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("facet_list=", arrayList, this.facet_list);
        }
        FixedFacetConfig fixedFacetConfig = this.fixed_facet_config;
        if (fixedFacetConfig != null) {
            arrayList.add("fixed_facet_config=" + fixedFacetConfig);
        }
        QuickFacetConfig quickFacetConfig = this.quick_facet_config;
        if (quickFacetConfig != null) {
            arrayList.add("quick_facet_config=" + quickFacetConfig);
        }
        com.appsflyer.internal.k.q(this.result_count, "result_count=", arrayList);
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        arrayList.add("type=" + this.type);
        SortViewConfig sortViewConfig = this.sort_view_config;
        if (sortViewConfig != null) {
            arrayList.add("sort_view_config=" + sortViewConfig);
        }
        arrayList.add("ui_type=" + this.ui_type);
        MoreFilter moreFilter = this.more_filter;
        if (moreFilter != null) {
            arrayList.add("more_filter=" + moreFilter);
        }
        GridElements gridElements = this.ftue_loader;
        if (gridElements != null) {
            arrayList.add("ftue_loader=" + gridElements);
        }
        GridElements gridElements2 = this.pmm_lottie;
        if (gridElements2 != null) {
            arrayList.add("pmm_lottie=" + gridElements2);
        }
        PmmConfig pmmConfig = this.pmm_config;
        if (pmmConfig != null) {
            arrayList.add("pmm_config=" + pmmConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "InlineViewFilterSortWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TYPE_INVALID", "TYPE_DEFAULT", "TYPE_DROP_DOWN", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type$TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type$TYPE_DROP_DOWN;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Type implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Type> ADAPTER = new sb(kotlin.jvm.internal.q.a(Type.class), Syntax.PROTO_3, TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26749a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type$TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_DEFAULT extends Type {

            @NotNull
            public static final TYPE_DEFAULT INSTANCE = new TYPE_DEFAULT();

            private TYPE_DEFAULT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_DEFAULT);
            }

            public final int hashCode() {
                return 795195805;
            }

            public final String toString() {
                return "TYPE_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type$TYPE_DROP_DOWN;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_DROP_DOWN extends Type {

            @NotNull
            public static final TYPE_DROP_DOWN INSTANCE = new TYPE_DROP_DOWN();

            private TYPE_DROP_DOWN() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_DROP_DOWN);
            }

            public final int hashCode() {
                return 696718446;
            }

            public final String toString() {
                return "TYPE_DROP_DOWN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_INVALID extends Type {

            @NotNull
            public static final TYPE_INVALID INSTANCE = new TYPE_INVALID();

            private TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_INVALID);
            }

            public final int hashCode() {
                return 1210176851;
            }

            public final String toString() {
                return "TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$Type;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Type {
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

            @Override // com.swiggy.gandalf.widgets.v2.InlineViewFilterSortWidget.Type, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26750a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Type(int i2) {
            this.f26749a = i2;
        }

        @NotNull
        public static final Type fromValue(int i2) {
            if (i2 == 0) {
                return TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : TYPE_DROP_DOWN.INSTANCE;
            }
            return TYPE_DEFAULT.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26750a() {
            return this.f26749a;
        }

        public /* synthetic */ Type(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "UI_TYPE_INVALID", "UI_TYPE_DEFAULT", "UI_TYPE_SWIGGYAI", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType$UI_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType$UI_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType$UI_TYPE_SWIGGYAI;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class UIType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<UIType> ADAPTER = new tb(kotlin.jvm.internal.q.a(UIType.class), Syntax.PROTO_3, UI_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26750a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType$UI_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class UI_TYPE_DEFAULT extends UIType {

            @NotNull
            public static final UI_TYPE_DEFAULT INSTANCE = new UI_TYPE_DEFAULT();

            private UI_TYPE_DEFAULT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof UI_TYPE_DEFAULT);
            }

            public final int hashCode() {
                return 44666522;
            }

            public final String toString() {
                return "UI_TYPE_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType$UI_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class UI_TYPE_INVALID extends UIType {

            @NotNull
            public static final UI_TYPE_INVALID INSTANCE = new UI_TYPE_INVALID();

            private UI_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof UI_TYPE_INVALID);
            }

            public final int hashCode() {
                return 459647568;
            }

            public final String toString() {
                return "UI_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType$UI_TYPE_SWIGGYAI;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class UI_TYPE_SWIGGYAI extends UIType {

            @NotNull
            public static final UI_TYPE_SWIGGYAI INSTANCE = new UI_TYPE_SWIGGYAI();

            private UI_TYPE_SWIGGYAI() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof UI_TYPE_SWIGGYAI);
            }

            public final int hashCode() {
                return 643233987;
            }

            public final String toString() {
                return "UI_TYPE_SWIGGYAI";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget$UIType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends UIType {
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

            @Override // com.swiggy.gandalf.widgets.v2.InlineViewFilterSortWidget.UIType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26750a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private UIType(int i2) {
            this.f26750a = i2;
        }

        @NotNull
        public static final UIType fromValue(int i2) {
            if (i2 == 0) {
                return UI_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : UI_TYPE_SWIGGYAI.INSTANCE;
            }
            return UI_TYPE_DEFAULT.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26750a() {
            return this.f26750a;
        }

        public /* synthetic */ UIType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public InlineViewFilterSortWidget() {
        this(null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public InlineViewFilterSortWidget(@NotNull List<SortConfig> list, int i2, @NotNull List<FacetWidget.Facet> list2, FixedFacetConfig fixedFacetConfig, QuickFacetConfig quickFacetConfig, int i3, Layout layout, @NotNull String str, ScrollAnchor scrollAnchor, Analytics analytics, @NotNull Type type, SortViewConfig sortViewConfig, @NotNull UIType uIType, MoreFilter moreFilter, GridElements gridElements, GridElements gridElements2, PmmConfig pmmConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.restaurant_count = i2;
        this.fixed_facet_config = fixedFacetConfig;
        this.quick_facet_config = quickFacetConfig;
        this.result_count = i3;
        this.layout = layout;
        this.widget_id = str;
        this.scroll_anchor = scrollAnchor;
        this.analytics = analytics;
        this.type = type;
        this.sort_view_config = sortViewConfig;
        this.ui_type = uIType;
        this.more_filter = moreFilter;
        this.ftue_loader = gridElements;
        this.pmm_lottie = gridElements2;
        this.pmm_config = pmmConfig;
        this.sort_configs = Internal.immutableCopyOf("sort_configs", list);
        this.facet_list = Internal.immutableCopyOf("facet_list", list2);
    }
}
