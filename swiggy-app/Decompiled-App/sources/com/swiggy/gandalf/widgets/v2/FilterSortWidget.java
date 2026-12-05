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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BS\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FilterSortWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget;", "facets", "", "Lcom/swiggy/gandalf/widgets/v2/SortConfig;", "sort_configs", "", "restaurant_count", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Facet;", "facet_list", "Lcom/swiggy/gandalf/widgets/v2/SortViewConfig;", "sort_view_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/FacetWidget;Ljava/util/List;ILjava/util/List;Lcom/swiggy/gandalf/widgets/v2/SortViewConfig;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget;", "getFacets", "()Lcom/swiggy/gandalf/widgets/v2/FacetWidget;", "getFacets$annotations", "()V", "I", "getRestaurant_count", "()I", "Lcom/swiggy/gandalf/widgets/v2/SortViewConfig;", "getSort_view_config", "()Lcom/swiggy/gandalf/widgets/v2/SortViewConfig;", "Ljava/util/List;", "getSort_configs", "()Ljava/util/List;", "getFacet_list", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FilterSortWidget extends Message {

    @NotNull
    public static final ProtoAdapter<FilterSortWidget> ADAPTER = new k7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FilterSortWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FilterSortWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/filter_sort.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$Facet#ADAPTER", jsonName = "facetList", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<FacetWidget.Facet> facet_list;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final FacetWidget facets;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "restaurantCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int restaurant_count;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SortConfig#ADAPTER", jsonName = "sortConfigs", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<SortConfig> sort_configs;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SortViewConfig#ADAPTER", jsonName = "sortViewConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final SortViewConfig sort_view_config;

    public FilterSortWidget(FacetWidget facetWidget, List list, int i2, List list2, SortViewConfig sortViewConfig, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : facetWidget, (i3 & 2) != 0 ? EmptyList.f87280a : list, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? EmptyList.f87280a : list2, (i3 & 16) != 0 ? null : sortViewConfig, (i3 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static FilterSortWidget a(FilterSortWidget filterSortWidget, FacetWidget facetWidget, List list, List list2, SortViewConfig sortViewConfig, ByteString byteString) {
        int i2 = filterSortWidget.restaurant_count;
        filterSortWidget.getClass();
        return new FilterSortWidget(facetWidget, list, i2, list2, sortViewConfig, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getFacets$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FilterSortWidget)) {
            return false;
        }
        FilterSortWidget filterSortWidget = (FilterSortWidget) obj;
        return Intrinsics.e(unknownFields(), filterSortWidget.unknownFields()) && Intrinsics.e(this.facets, filterSortWidget.facets) && Intrinsics.e(this.sort_configs, filterSortWidget.sort_configs) && this.restaurant_count == filterSortWidget.restaurant_count && Intrinsics.e(this.facet_list, filterSortWidget.facet_list) && Intrinsics.e(this.sort_view_config, filterSortWidget.sort_view_config);
    }

    @NotNull
    public final List<FacetWidget.Facet> getFacet_list() {
        return this.facet_list;
    }

    public final FacetWidget getFacets() {
        return this.facets;
    }

    public final int getRestaurant_count() {
        return this.restaurant_count;
    }

    @NotNull
    public final List<SortConfig> getSort_configs() {
        return this.sort_configs;
    }

    public final SortViewConfig getSort_view_config() {
        return this.sort_view_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        FacetWidget facetWidget = this.facets;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.restaurant_count, androidx.camera.camera2.internal.l.d((iHashCode + (facetWidget != null ? facetWidget.hashCode() : 0)) * 37, 37, this.sort_configs), 37), 37, this.facet_list);
        SortViewConfig sortViewConfig = this.sort_view_config;
        int iHashCode2 = iD + (sortViewConfig != null ? sortViewConfig.hashCode() : 0);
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
        FacetWidget facetWidget = this.facets;
        if (facetWidget != null) {
            arrayList.add("facets=" + facetWidget);
        }
        if (!this.sort_configs.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("sort_configs=", arrayList, this.sort_configs);
        }
        com.appsflyer.internal.k.q(this.restaurant_count, "restaurant_count=", arrayList);
        if (!this.facet_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("facet_list=", arrayList, this.facet_list);
        }
        SortViewConfig sortViewConfig = this.sort_view_config;
        if (sortViewConfig != null) {
            arrayList.add("sort_view_config=" + sortViewConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "FilterSortWidget{", "}", null, 56);
    }

    public FilterSortWidget(FacetWidget facetWidget, @NotNull List<SortConfig> list, int i2, @NotNull List<FacetWidget.Facet> list2, SortViewConfig sortViewConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.facets = facetWidget;
        this.restaurant_count = i2;
        this.sort_view_config = sortViewConfig;
        this.sort_configs = Internal.immutableCopyOf("sort_configs", list);
        this.facet_list = Internal.immutableCopyOf("facet_list", list2);
    }

    public FilterSortWidget() {
        this(null, null, 0, null, null, null, 63, null);
    }
}
