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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SearchFilterSortWidget;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/SortConfig;", "sort_configs", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Facet;", "facet_list", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "sort_analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getSort_analytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getSort_configs", "()Ljava/util/List;", "getFacet_list", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SearchFilterSortWidget extends Message {

    @NotNull
    public static final ProtoAdapter<SearchFilterSortWidget> ADAPTER = new fl(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SearchFilterSortWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SearchFilterSortWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/search_filter_sort.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$Facet#ADAPTER", jsonName = "facetList", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<FacetWidget.Facet> facet_list;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "sortAnalytics", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Analytics sort_analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SortConfig#ADAPTER", jsonName = "sortConfigs", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<SortConfig> sort_configs;

    public SearchFilterSortWidget(List list, List list2, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? EmptyList.f87280a : list2, (i2 & 4) != 0 ? null : analytics, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SearchFilterSortWidget)) {
            return false;
        }
        SearchFilterSortWidget searchFilterSortWidget = (SearchFilterSortWidget) obj;
        return Intrinsics.e(unknownFields(), searchFilterSortWidget.unknownFields()) && Intrinsics.e(this.sort_configs, searchFilterSortWidget.sort_configs) && Intrinsics.e(this.facet_list, searchFilterSortWidget.facet_list) && Intrinsics.e(this.sort_analytics, searchFilterSortWidget.sort_analytics);
    }

    @NotNull
    public final List<FacetWidget.Facet> getFacet_list() {
        return this.facet_list;
    }

    public final Analytics getSort_analytics() {
        return this.sort_analytics;
    }

    @NotNull
    public final List<SortConfig> getSort_configs() {
        return this.sort_configs;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.sort_configs), 37, this.facet_list);
        Analytics analytics = this.sort_analytics;
        int iHashCode = iD + (analytics != null ? analytics.hashCode() : 0);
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
        if (!this.sort_configs.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("sort_configs=", arrayList, this.sort_configs);
        }
        if (!this.facet_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("facet_list=", arrayList, this.facet_list);
        }
        Analytics analytics = this.sort_analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("sort_analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "SearchFilterSortWidget{", "}", null, 56);
    }

    public SearchFilterSortWidget(@NotNull List<SortConfig> list, @NotNull List<FacetWidget.Facet> list2, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.sort_analytics = analytics;
        this.sort_configs = Internal.immutableCopyOf("sort_configs", list);
        this.facet_list = Internal.immutableCopyOf("facet_list", list2);
    }

    public SearchFilterSortWidget() {
        this(null, null, null, null, 15, null);
    }
}
