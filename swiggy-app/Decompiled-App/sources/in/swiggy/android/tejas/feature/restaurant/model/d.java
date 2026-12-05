package in.swiggy.android.tejas.feature.restaurant.model;

import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR6\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u0013R6\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0013R6\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u0013R6\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u0013R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010&R$\u0010'\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0004\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010&R$\u0010*\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0004\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010&R$\u0010-\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0004\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010&R$\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0004\u001a\u0004\b8\u0010\u0006\"\u0004\b9\u0010&R$\u0010:\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0004\u001a\u0004\b;\u0010\u0006\"\u0004\b<\u0010&R$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010D\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010J\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u0004\u001a\u0004\bK\u0010\u0006\"\u0004\bL\u0010&R0\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010\u000b\u001a\u0004\bN\u0010\r\"\u0004\bO\u0010\u0013R0\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010\u000b\u001a\u0004\bQ\u0010\r\"\u0004\bR\u0010\u0013R$\u0010S\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010\u0004\u001a\u0004\bT\u0010\u0006\"\u0004\bU\u0010&R\u001c\u0010V\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bV\u0010\u0004\u001a\u0004\bW\u0010\u0006R\u001c\u0010X\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bX\u0010\u0004\u001a\u0004\bY\u0010\u0006R\u001c\u0010Z\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bZ\u0010\u0004\u001a\u0004\b[\u0010\u0006R\u001c\u0010\\\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\\\u0010\u0004\u001a\u0004\b]\u0010\u0006R.\u0010_\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020^0\u000e\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b_\u0010\u000b\u001a\u0004\b`\u0010\rR\u001a\u0010a\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\ba\u0010\u001f\u001a\u0004\bb\u0010 R\u001c\u0010d\u001a\u0004\u0018\u00010c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001a\u0010h\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bh\u0010\u001f\u001a\u0004\bh\u0010 R\u001c\u0010j\u001a\u0004\u0018\u00010i8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\"\u0010n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u001c\u0010r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\br\u0010\u0004\u001a\u0004\bs\u0010\u0006R\u001c\u0010u\u001a\u0004\u0018\u00010t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u001c\u0010y\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\by\u0010\u0004\u001a\u0004\bz\u0010\u0006R\u001c\u0010{\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b{\u0010\u0004\u001a\u0004\b|\u0010\u0006R\u001c\u0010}\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b}\u0010E\u001a\u0004\b~\u0010G¨\u0006\u007f"}, d2 = {"Lin/swiggy/android/tejas/feature/restaurant/model/d;", "", "", "nextOffset", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "sortAttribute", "getSortAttribute", "", "widgetOffset", "Ljava/util/Map;", "getWidgetOffset", "()Ljava/util/Map;", "", "Lin/swiggy/android/tejas/feature/listing/facets/model/FacetSelectionRequest;", "deselectedPrimaryFacets", "getDeselectedPrimaryFacets", "setDeselectedPrimaryFacets", "(Ljava/util/Map;)V", "deselectedFacets", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "k", "facets", "e", "l", "secondaryFacets", "getSecondaryFacets", "setSecondaryFacets", "", "isFiltered", "Z", "()Z", "setFiltered", "(Z)V", "queryId", "getQueryId", "setQueryId", "(Ljava/lang/String;)V", "tags", "j", "setTags", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getRestaurantId", "setRestaurantId", "collectionId", "c", "setCollectionId", "", "date", "Ljava/lang/Long;", "getDate", "()Ljava/lang/Long;", "setDate", "(Ljava/lang/Long;)V", "mode", "getMode", "setMode", "searchContext", "getSearchContext", "setSearchContext", "", "pageLimit", "Ljava/lang/Integer;", "getPageLimit", "()Ljava/lang/Integer;", "setPageLimit", "(Ljava/lang/Integer;)V", "vegFilter", "Ljava/lang/Boolean;", "getVegFilter", "()Ljava/lang/Boolean;", "setVegFilter", "(Ljava/lang/Boolean;)V", "businessLine", "b", "setBusinessLine", "metaMap", "f", "setMetaMap", "movieBeam", "getMovieBeam", "setMovieBeam", "trackingId", "getTrackingId", "setTrackingId", "subPage", "i", "userSignalKey", "getUserSignalKey", "userSignalValue", "getUserSignalValue", "rememberUserSignal", "getRememberUserSignal", "Lin/swiggy/android/tejas/feature/restaurant/model/g;", "primaryFacets", "getPrimaryFacets", "defaultPrimaryFacetSelected", "getDefaultPrimaryFacetSelected", "Lin/swiggy/android/tejas/feature/restaurant/model/f;", "primaryFiltersMetaData", "Lin/swiggy/android/tejas/feature/restaurant/model/f;", "getPrimaryFiltersMetaData", "()Lin/swiggy/android/tejas/feature/restaurant/model/f;", "isPreFiltered", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "flowContext", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "getFlowContext", "()Lin/swiggy/android/tejas/feature/menu/FlowContext;", "excludeEntityIds", "Ljava/util/List;", "getExcludeEntityIds", "()Ljava/util/List;", "itemId", "getItemId", "Lin/swiggy/android/tejas/feature/restaurant/model/h;", "selectedPathwayDetails", "Lin/swiggy/android/tejas/feature/restaurant/model/h;", "h", "()Lin/swiggy/android/tejas/feature/restaurant/model/h;", "tab", "getTab", "pageVersion", "getPageVersion", "organicVisit", "getOrganicVisit", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("businessLine")
    private String businessLine;

    @SerializedName("collection_id")
    private String collectionId;

    @SerializedName("date")
    private Long date;

    @SerializedName("defaultPrimaryFacetSelected")
    private final boolean defaultPrimaryFacetSelected;

    @SerializedName("deselectedFacets")
    private Map<String, ? extends List<FacetSelectionRequest>> deselectedFacets;

    @SerializedName("deselectedPrimaryFacets")
    private Map<String, ? extends List<FacetSelectionRequest>> deselectedPrimaryFacets;

    @SerializedName("excludeEntityIds")
    private final List<String> excludeEntityIds;

    @SerializedName("facets")
    private Map<String, ? extends List<FacetSelectionRequest>> facets;

    @SerializedName("flowContext")
    private final FlowContext flowContext;

    @SerializedName("isFiltered")
    private boolean isFiltered;

    @SerializedName("isPreFiltered")
    private final boolean isPreFiltered;

    @SerializedName("selectedItemId")
    private final String itemId;

    @SerializedName("metaMap")
    private Map<String, String> metaMap;

    @SerializedName("mode")
    private String mode;

    @SerializedName("moviebeam")
    private Map<String, String> movieBeam;

    @SerializedName("nextOffset")
    private final String nextOffset;

    @SerializedName("organic_visit")
    private final Boolean organicVisit;

    @SerializedName("pageLimit")
    private Integer pageLimit;

    @SerializedName("pageVersion")
    private final String pageVersion;

    @SerializedName("primaryFacets")
    private final Map<String, List<g>> primaryFacets;

    @SerializedName("primaryFacetMetaDetails")
    private final f primaryFiltersMetaData;

    @SerializedName("queryId")
    private String queryId;

    @SerializedName("rememberUserSignal")
    private final String rememberUserSignal;

    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    private String restaurantId;

    @SerializedName("search_context")
    private String searchContext;

    @SerializedName("secondaryFacets")
    private Map<String, ? extends List<FacetSelectionRequest>> secondaryFacets;

    @SerializedName("selectedPathwayDetails")
    private final h selectedPathwayDetails;

    @SerializedName("sortAttribute")
    private final String sortAttribute;

    @SerializedName("subPage")
    private final String subPage;

    @SerializedName("tab")
    private final String tab;

    @SerializedName("tags")
    private String tags;

    @SerializedName("trackingId")
    private String trackingId;

    @SerializedName("userSignalKey")
    private final String userSignalKey;

    @SerializedName("userSignalValue")
    private final String userSignalValue;

    @SerializedName("vegFilter")
    private Boolean vegFilter;

    @SerializedName("widgetOffset")
    private final Map<String, String> widgetOffset;

    public /* synthetic */ d(String str, String str2, Map map, HashMap map2, Map map3, Map map4, HashMap map5, boolean z, String str3, String str4, String str5, String str6, Long l2, String str7, String str8, Integer num, Boolean bool, String str9, Map map6, Map map7, String str10, String str11, String str12, String str13, String str14, Map map8, boolean z2, f fVar, boolean z3, FlowContext flowContext, List list, String str15, h hVar, String str16, String str17, Boolean bool2, int i2, int i3) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : map, (i2 & 8) != 0 ? null : map2, (i2 & 16) != 0 ? new HashMap() : map3, (i2 & 32) != 0 ? new HashMap() : map4, (i2 & 64) != 0 ? null : map5, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? null : str3, (i2 & 512) != 0 ? null : str4, (i2 & 1024) != 0 ? null : str5, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str6, (i2 & 4096) != 0 ? 0L : l2, (i2 & 8192) != 0 ? null : str7, (i2 & 16384) != 0 ? null : str8, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : num, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : bool, (i2 & 131072) != 0 ? null : str9, (i2 & 262144) != 0 ? null : map6, (i2 & 524288) != 0 ? null : map7, (i2 & 1048576) != 0 ? null : str10, (i2 & 2097152) != 0 ? null : str11, (i2 & 4194304) != 0 ? null : str12, (i2 & 8388608) != 0 ? null : str13, (i2 & 16777216) != 0 ? null : str14, (i2 & 33554432) != 0 ? new HashMap() : map8, (i2 & 67108864) != 0 ? false : z2, (i2 & 134217728) != 0 ? null : fVar, (i2 & 268435456) != 0 ? false : z3, (i2 & 536870912) != 0 ? null : flowContext, (i2 & 1073741824) != 0 ? null : list, (i2 & Integer.MIN_VALUE) != 0 ? null : str15, (i3 & 1) != 0 ? null : hVar, (i3 & 2) != 0 ? null : str16, (i3 & 4) != 0 ? null : str17, (i3 & 8) != 0 ? null : bool2);
    }

    public static d a(d dVar, int i2) {
        return new d(dVar.nextOffset, dVar.sortAttribute, dVar.widgetOffset, dVar.deselectedPrimaryFacets, dVar.deselectedFacets, dVar.facets, dVar.secondaryFacets, dVar.isFiltered, dVar.queryId, dVar.tags, dVar.restaurantId, dVar.collectionId, dVar.date, dVar.mode, dVar.searchContext, dVar.pageLimit, dVar.vegFilter, (i2 & 131072) != 0 ? dVar.businessLine : "BUSINESS_LINE_DINEOUT", dVar.metaMap, dVar.movieBeam, dVar.trackingId, (i2 & 2097152) != 0 ? dVar.subPage : null, dVar.userSignalKey, dVar.userSignalValue, dVar.rememberUserSignal, dVar.primaryFacets, dVar.defaultPrimaryFacetSelected, dVar.primaryFiltersMetaData, dVar.isPreFiltered, dVar.flowContext, dVar.excludeEntityIds, dVar.itemId, dVar.selectedPathwayDetails, dVar.tab, dVar.pageVersion, dVar.organicVisit);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBusinessLine() {
        return this.businessLine;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Map getDeselectedFacets() {
        return this.deselectedFacets;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Map getFacets() {
        return this.facets;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.nextOffset, dVar.nextOffset) && Intrinsics.e(this.sortAttribute, dVar.sortAttribute) && Intrinsics.e(this.widgetOffset, dVar.widgetOffset) && Intrinsics.e(this.deselectedPrimaryFacets, dVar.deselectedPrimaryFacets) && Intrinsics.e(this.deselectedFacets, dVar.deselectedFacets) && Intrinsics.e(this.facets, dVar.facets) && Intrinsics.e(this.secondaryFacets, dVar.secondaryFacets) && this.isFiltered == dVar.isFiltered && Intrinsics.e(this.queryId, dVar.queryId) && Intrinsics.e(this.tags, dVar.tags) && Intrinsics.e(this.restaurantId, dVar.restaurantId) && Intrinsics.e(this.collectionId, dVar.collectionId) && Intrinsics.e(this.date, dVar.date) && Intrinsics.e(this.mode, dVar.mode) && Intrinsics.e(this.searchContext, dVar.searchContext) && Intrinsics.e(this.pageLimit, dVar.pageLimit) && Intrinsics.e(this.vegFilter, dVar.vegFilter) && Intrinsics.e(this.businessLine, dVar.businessLine) && Intrinsics.e(this.metaMap, dVar.metaMap) && Intrinsics.e(this.movieBeam, dVar.movieBeam) && Intrinsics.e(this.trackingId, dVar.trackingId) && Intrinsics.e(this.subPage, dVar.subPage) && Intrinsics.e(this.userSignalKey, dVar.userSignalKey) && Intrinsics.e(this.userSignalValue, dVar.userSignalValue) && Intrinsics.e(this.rememberUserSignal, dVar.rememberUserSignal) && Intrinsics.e(this.primaryFacets, dVar.primaryFacets) && this.defaultPrimaryFacetSelected == dVar.defaultPrimaryFacetSelected && Intrinsics.e(this.primaryFiltersMetaData, dVar.primaryFiltersMetaData) && this.isPreFiltered == dVar.isPreFiltered && Intrinsics.e(this.flowContext, dVar.flowContext) && Intrinsics.e(this.excludeEntityIds, dVar.excludeEntityIds) && Intrinsics.e(this.itemId, dVar.itemId) && Intrinsics.e(this.selectedPathwayDetails, dVar.selectedPathwayDetails) && Intrinsics.e(this.tab, dVar.tab) && Intrinsics.e(this.pageVersion, dVar.pageVersion) && Intrinsics.e(this.organicVisit, dVar.organicVisit);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Map getMetaMap() {
        return this.metaMap;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getNextOffset() {
        return this.nextOffset;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final h getSelectedPathwayDetails() {
        return this.selectedPathwayDetails;
    }

    public final int hashCode() {
        String str = this.nextOffset;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sortAttribute;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.widgetOffset;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, ? extends List<FacetSelectionRequest>> map2 = this.deselectedPrimaryFacets;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, ? extends List<FacetSelectionRequest>> map3 = this.deselectedFacets;
        int iHashCode5 = (iHashCode4 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, ? extends List<FacetSelectionRequest>> map4 = this.facets;
        int iHashCode6 = (iHashCode5 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, ? extends List<FacetSelectionRequest>> map5 = this.secondaryFacets;
        int iC = w.c((iHashCode6 + (map5 == null ? 0 : map5.hashCode())) * 31, 31, this.isFiltered);
        String str3 = this.queryId;
        int iHashCode7 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tags;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.restaurantId;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.collectionId;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l2 = this.date;
        int iHashCode11 = (iHashCode10 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str7 = this.mode;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.searchContext;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.pageLimit;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.vegFilter;
        int iHashCode15 = (iHashCode14 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str9 = this.businessLine;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Map<String, String> map6 = this.metaMap;
        int iHashCode17 = (iHashCode16 + (map6 == null ? 0 : map6.hashCode())) * 31;
        Map<String, String> map7 = this.movieBeam;
        int iHashCode18 = (iHashCode17 + (map7 == null ? 0 : map7.hashCode())) * 31;
        String str10 = this.trackingId;
        int iHashCode19 = (iHashCode18 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.subPage;
        int iHashCode20 = (iHashCode19 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.userSignalKey;
        int iHashCode21 = (iHashCode20 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.userSignalValue;
        int iHashCode22 = (iHashCode21 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.rememberUserSignal;
        int iHashCode23 = (iHashCode22 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Map<String, List<g>> map8 = this.primaryFacets;
        int iC2 = w.c((iHashCode23 + (map8 == null ? 0 : map8.hashCode())) * 31, 31, this.defaultPrimaryFacetSelected);
        f fVar = this.primaryFiltersMetaData;
        int iC3 = w.c((iC2 + (fVar == null ? 0 : fVar.hashCode())) * 31, 31, this.isPreFiltered);
        FlowContext flowContext = this.flowContext;
        int iHashCode24 = (iC3 + (flowContext == null ? 0 : flowContext.hashCode())) * 31;
        List<String> list = this.excludeEntityIds;
        int iHashCode25 = (iHashCode24 + (list == null ? 0 : list.hashCode())) * 31;
        String str15 = this.itemId;
        int iHashCode26 = (iHashCode25 + (str15 == null ? 0 : str15.hashCode())) * 31;
        h hVar = this.selectedPathwayDetails;
        int iHashCode27 = (iHashCode26 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        String str16 = this.tab;
        int iHashCode28 = (iHashCode27 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.pageVersion;
        int iHashCode29 = (iHashCode28 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Boolean bool2 = this.organicVisit;
        return iHashCode29 + (bool2 != null ? bool2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getSubPage() {
        return this.subPage;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTags() {
        return this.tags;
    }

    public final void k(Map map) {
        this.deselectedFacets = map;
    }

    public final void l(Map map) {
        this.facets = map;
    }

    public final String toString() {
        String str = this.nextOffset;
        String str2 = this.sortAttribute;
        Map<String, String> map = this.widgetOffset;
        Map<String, ? extends List<FacetSelectionRequest>> map2 = this.deselectedPrimaryFacets;
        Map<String, ? extends List<FacetSelectionRequest>> map3 = this.deselectedFacets;
        Map<String, ? extends List<FacetSelectionRequest>> map4 = this.facets;
        Map<String, ? extends List<FacetSelectionRequest>> map5 = this.secondaryFacets;
        boolean z = this.isFiltered;
        String str3 = this.queryId;
        String str4 = this.tags;
        String str5 = this.restaurantId;
        String str6 = this.collectionId;
        Long l2 = this.date;
        String str7 = this.mode;
        String str8 = this.searchContext;
        Integer num = this.pageLimit;
        Boolean bool = this.vegFilter;
        String str9 = this.businessLine;
        Map<String, String> map6 = this.metaMap;
        Map<String, String> map7 = this.movieBeam;
        String str10 = this.trackingId;
        String str11 = this.subPage;
        String str12 = this.userSignalKey;
        String str13 = this.userSignalValue;
        String str14 = this.rememberUserSignal;
        Map<String, List<g>> map8 = this.primaryFacets;
        boolean z2 = this.defaultPrimaryFacetSelected;
        f fVar = this.primaryFiltersMetaData;
        boolean z3 = this.isPreFiltered;
        FlowContext flowContext = this.flowContext;
        List<String> list = this.excludeEntityIds;
        String str15 = this.itemId;
        h hVar = this.selectedPathwayDetails;
        String str16 = this.tab;
        String str17 = this.pageVersion;
        Boolean bool2 = this.organicVisit;
        StringBuilder sbW = w.w("CollectionRequest(nextOffset=", str, ", sortAttribute=", str2, ", widgetOffset=");
        sbW.append(map);
        sbW.append(", deselectedPrimaryFacets=");
        sbW.append(map2);
        sbW.append(", deselectedFacets=");
        sbW.append(map3);
        sbW.append(", facets=");
        sbW.append(map4);
        sbW.append(", secondaryFacets=");
        sbW.append(map5);
        sbW.append(", isFiltered=");
        sbW.append(z);
        sbW.append(", queryId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", tags=", str4, ", restaurantId=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", collectionId=", str6, ", date=");
        sbW.append(l2);
        sbW.append(", mode=");
        sbW.append(str7);
        sbW.append(", searchContext=");
        androidx.activity.a.y(num, str8, ", pageLimit=", ", vegFilter=", sbW);
        com.appsflyer.internal.k.A(sbW, bool, ", businessLine=", str9, ", metaMap=");
        sbW.append(map6);
        sbW.append(", movieBeam=");
        sbW.append(map7);
        sbW.append(", trackingId=");
        androidx.compose.ui.unit.a.z(sbW, str10, ", subPage=", str11, ", userSignalKey=");
        androidx.compose.ui.unit.a.z(sbW, str12, ", userSignalValue=", str13, ", rememberUserSignal=");
        sbW.append(str14);
        sbW.append(", primaryFacets=");
        sbW.append(map8);
        sbW.append(", defaultPrimaryFacetSelected=");
        sbW.append(z2);
        sbW.append(", primaryFiltersMetaData=");
        sbW.append(fVar);
        sbW.append(", isPreFiltered=");
        sbW.append(z3);
        sbW.append(", flowContext=");
        sbW.append(flowContext);
        sbW.append(", excludeEntityIds=");
        androidx.activity.a.B(sbW, list, ", itemId=", str15, ", selectedPathwayDetails=");
        sbW.append(hVar);
        sbW.append(", tab=");
        sbW.append(str16);
        sbW.append(", pageVersion=");
        sbW.append(str17);
        sbW.append(", organicVisit=");
        sbW.append(bool2);
        sbW.append(")");
        return sbW.toString();
    }

    public d(String str, String str2, Map map, Map map2, Map map3, Map map4, Map map5, boolean z, String str3, String str4, String str5, String str6, Long l2, String str7, String str8, Integer num, Boolean bool, String str9, Map map6, Map map7, String str10, String str11, String str12, String str13, String str14, Map map8, boolean z2, f fVar, boolean z3, FlowContext flowContext, List list, String str15, h hVar, String str16, String str17, Boolean bool2) {
        this.nextOffset = str;
        this.sortAttribute = str2;
        this.widgetOffset = map;
        this.deselectedPrimaryFacets = map2;
        this.deselectedFacets = map3;
        this.facets = map4;
        this.secondaryFacets = map5;
        this.isFiltered = z;
        this.queryId = str3;
        this.tags = str4;
        this.restaurantId = str5;
        this.collectionId = str6;
        this.date = l2;
        this.mode = str7;
        this.searchContext = str8;
        this.pageLimit = num;
        this.vegFilter = bool;
        this.businessLine = str9;
        this.metaMap = map6;
        this.movieBeam = map7;
        this.trackingId = str10;
        this.subPage = str11;
        this.userSignalKey = str12;
        this.userSignalValue = str13;
        this.rememberUserSignal = str14;
        this.primaryFacets = map8;
        this.defaultPrimaryFacetSelected = z2;
        this.primaryFiltersMetaData = fVar;
        this.isPreFiltered = z3;
        this.flowContext = flowContext;
        this.excludeEntityIds = list;
        this.itemId = str15;
        this.selectedPathwayDetails = hVar;
        this.tab = str16;
        this.pageVersion = str17;
        this.organicVisit = bool2;
    }

    public d() {
        this(null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -1, 15);
    }
}
