package in.swiggy.android.tejas.feature.search.request.srp;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R.\u0010%\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006R\u001c\u0010+\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0004\u001a\u0004\b,\u0010\u0006R\u001c\u0010-\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\u0004\u001a\u0004\b.\u0010\u0006R\u001c\u0010/\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\u0004\u001a\u0004\b0\u0010\u0006R\u001c\u00101\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\"\u00105\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001c\u00109\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010\u0004\u001a\u0004\b:\u0010\u0006R\u001c\u0010;\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010\u0004\u001a\u0004\b<\u0010\u0006R\"\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b>\u00106\u001a\u0004\b?\u00108R\"\u0010@\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u00106\u001a\u0004\bA\u00108R\u001c\u0010B\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bB\u0010\u0004\u001a\u0004\bC\u0010\u0006R\u001a\u0010D\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\bD\u0010\u001a\u001a\u0004\bE\u0010\u001cR(\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bF\u0010&\u001a\u0004\bG\u0010(R\u001c\u0010H\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010\u0004\u001a\u0004\bI\u0010\u0006R.\u0010K\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0#\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bK\u0010&\u001a\u0004\bL\u0010(R\u001c\u0010M\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bM\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001c\u0010N\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bN\u0010\u0004\u001a\u0004\bO\u0010\u0006R\u001c\u0010P\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bP\u0010\u0004\u001a\u0004\bQ\u0010\u0006R.\u0010R\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bR\u0010&\u001a\u0004\bS\u0010(R.\u0010U\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0#\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bU\u0010&\u001a\u0004\bV\u0010(R\u001a\u0010W\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\bW\u0010\u001a\u001a\u0004\bX\u0010\u001cR\u0017\u0010Y\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bY\u0010\u001a\u001a\u0004\bZ\u0010\u001c¨\u0006["}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/srp/g;", "", "", "query", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "tabId", "A", "", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, "D", "g", "()D", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "h", "trackingId", "B", "submitAction", "w", "metadata", "j", "suggestType", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "", "sldEnabled", "Z", "u", "()Z", "Lin/swiggy/android/tejas/feature/listing/pagination/model/a;", "pageOffset", "Lin/swiggy/android/tejas/feature/listing/pagination/model/a;", "l", "()Lin/swiggy/android/tejas/feature/listing/pagination/model/a;", "", "", "Lin/swiggy/android/tejas/feature/listing/facets/model/Facet;", "facets", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "queryUniqueId", "n", "trySpellCorrection", "C", "sortKey", "v", "category", "a", "redirection", "Ljava/lang/Boolean;", "o", "()Ljava/lang/Boolean;", "supportedTabs", "Ljava/util/List;", "z", "()Ljava/util/List;", "requestedTabId", "q", "searchOperation", "r", "Lin/swiggy/android/tejas/feature/listing/marketplace/model/MarketPlace;", "marketPlace", "i", "supportedMarketplaces", "y", "categoryPage", "b", "isSimilarRxFlow", "G", "metadataMap", "k", "entityType", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/tejas/feature/listing/facets/model/FacetSelectionRequest;", "deselectedFacets", "c", "userSignalKey", "userSignalValue", "E", "rememberUserSignal", "p", "secondaryFacets", "s", "Lin/swiggy/android/tejas/feature/search/request/srp/SrpGuidedFacetRequest;", "guidedFacets", "f", "showIntentLocation", "t", "isAiSearch", "F", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class g {

    @SerializedName("category")
    private final String category;

    @SerializedName("categoryPage")
    private final String categoryPage;

    @SerializedName("deselectedFacets")
    private final Map<String, List<FacetSelectionRequest>> deselectedFacets;

    @SerializedName("entityType")
    private final String entityType;

    @SerializedName("facets")
    private final Map<String, List<Facet>> facets;

    @SerializedName("guidedFacets")
    private final Map<String, List<SrpGuidedFacetRequest>> guidedFacets;
    private final transient boolean isAiSearch;

    @SerializedName("isSimilarRxFlow")
    private final boolean isSimilarRxFlow;

    @SerializedName(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE)
    private final double latitude;

    @SerializedName(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE)
    private final double longitude;

    @SerializedName("marketPlace")
    private final List<MarketPlace> marketPlace;

    @SerializedName("metadata")
    private final String metadata;

    @SerializedName("metaMap")
    private final Map<String, String> metadataMap;

    @SerializedName("pageOffset")
    private final in.swiggy.android.tejas.feature.listing.pagination.model.a pageOffset;

    @SerializedName("query")
    @NotNull
    private final String query;

    @SerializedName("queryUniqueId")
    private final String queryUniqueId;

    @SerializedName("redirection")
    private final Boolean redirection;

    @SerializedName("rememberUserSignal")
    private final String rememberUserSignal;

    @SerializedName("requestedTabId")
    private final String requestedTabId;

    @SerializedName("searchOperation")
    private final String searchOperation;

    @SerializedName("secondaryFacets")
    private final Map<String, List<Facet>> secondaryFacets;

    @SerializedName("showIntentLocation")
    @JsonAdapter(in.swiggy.android.tejas.feature.listing.splitcard.request.a.class)
    private final boolean showIntentLocation;

    @SerializedName("sldEnabled")
    private final boolean sldEnabled;

    @SerializedName("sortKey")
    private final String sortKey;

    @SerializedName("submitAction")
    @NotNull
    private final String submitAction;

    @SerializedName("suggestType")
    private final String suggestType;

    @SerializedName("supportedMarketplaces")
    private final List<MarketPlace> supportedMarketplaces;

    @SerializedName("supportedTabs")
    private final List<String> supportedTabs;

    @SerializedName("tabId")
    private final String tabId;

    @SerializedName("trackingId")
    @NotNull
    private final String trackingId;

    @SerializedName("trySpellCorrection")
    private final String trySpellCorrection;

    @SerializedName("userSignalKey")
    private final String userSignalKey;

    @SerializedName("userSignalValue")
    private final String userSignalValue;

    public g(String str, String str2, double d2, double d3, String str3, String str4, String str5, String str6, boolean z, in.swiggy.android.tejas.feature.listing.pagination.model.a aVar, Map map, String str7, String str8, String str9, String str10, Boolean bool, List list, String str11, String str12, List list2, List list3, String str13, boolean z2, Map map2, String str14, Map map3, String str15, String str16, String str17, Map map4, Map map5, boolean z3, boolean z4, int i2, int i3) {
        in.swiggy.android.tejas.feature.listing.pagination.model.a aVar2 = (i2 & 512) != 0 ? null : aVar;
        String str18 = (131072 & i2) != 0 ? null : str11;
        Map map6 = (1073741824 & i2) == 0 ? map5 : null;
        boolean z5 = (i2 & Integer.MIN_VALUE) != 0 ? false : z3;
        boolean z6 = (i3 & 1) == 0 ? z4 : false;
        androidx.compose.ui.unit.a.u(str, str3, str4);
        this.query = str;
        this.tabId = str2;
        this.latitude = d2;
        this.longitude = d3;
        this.trackingId = str3;
        this.submitAction = str4;
        this.metadata = str5;
        this.suggestType = str6;
        this.sldEnabled = z;
        this.pageOffset = aVar2;
        this.facets = map;
        this.queryUniqueId = str7;
        this.trySpellCorrection = str8;
        this.sortKey = str9;
        this.category = str10;
        this.redirection = bool;
        this.supportedTabs = list;
        this.requestedTabId = str18;
        this.searchOperation = str12;
        this.marketPlace = list2;
        this.supportedMarketplaces = list3;
        this.categoryPage = str13;
        this.isSimilarRxFlow = z2;
        this.metadataMap = map2;
        this.entityType = str14;
        this.deselectedFacets = map3;
        this.userSignalKey = str15;
        this.userSignalValue = str16;
        this.rememberUserSignal = str17;
        this.secondaryFacets = map4;
        this.guidedFacets = map6;
        this.showIntentLocation = z5;
        this.isAiSearch = z6;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final String getTabId() {
        return this.tabId;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getTrySpellCorrection() {
        return this.trySpellCorrection;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getUserSignalKey() {
        return this.userSignalKey;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final String getUserSignalValue() {
        return this.userSignalValue;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final boolean getIsAiSearch() {
        return this.isAiSearch;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final boolean getIsSimilarRxFlow() {
        return this.isSimilarRxFlow;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCategoryPage() {
        return this.categoryPage;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Map getDeselectedFacets() {
        return this.deselectedFacets;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Map getFacets() {
        return this.facets;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Map getGuidedFacets() {
        return this.guidedFacets;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final List getMarketPlace() {
        return this.marketPlace;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Map getMetadataMap() {
        return this.metadataMap;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final in.swiggy.android.tejas.feature.listing.pagination.model.a getPageOffset() {
        return this.pageOffset;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getQueryUniqueId() {
        return this.queryUniqueId;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getRedirection() {
        return this.redirection;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getRememberUserSignal() {
        return this.rememberUserSignal;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getRequestedTabId() {
        return this.requestedTabId;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getSearchOperation() {
        return this.searchOperation;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Map getSecondaryFacets() {
        return this.secondaryFacets;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getShowIntentLocation() {
        return this.showIntentLocation;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getSldEnabled() {
        return this.sldEnabled;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getSortKey() {
        return this.sortKey;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getSubmitAction() {
        return this.submitAction;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getSuggestType() {
        return this.suggestType;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final List getSupportedMarketplaces() {
        return this.supportedMarketplaces;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final List getSupportedTabs() {
        return this.supportedTabs;
    }
}
