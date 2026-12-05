package in.swiggy.android.tejas.feature.search.api;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.feature.search.api.dishadd.ISearchMoreOptionsApi;
import in.swiggy.android.tejas.feature.search.api.dishadd.ISearchMoreOptionsJsonApi;
import in.swiggy.android.tejas.feature.search.api.dishadd.ISearchMoreOptionsProtoApi;
import in.swiggy.android.tejas.feature.search.api.results.ISearchResultsApi;
import in.swiggy.android.tejas.feature.search.api.results.ISearchResultsJsonApi;
import in.swiggy.android.tejas.feature.search.api.results.ISearchResultsProtobufAPI;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchInlineAdsApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchInlineAdsJsonApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchInlineAdsProtobufApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsJsonApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsPLApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsProtobufAPI;
import in.swiggy.android.tejas.feature.search.request.moredish.ItemAddedPostableRequest;
import in.swiggy.android.tejas.feature.search.request.srp.SRPPostableRequest;
import io.reactivex.t;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements ISearchResultsApi, ISearchMoreOptionsApi, ISearchSuggestionsPLApi, ISearchInlineAdsApi {

    @NotNull
    private static final d Companion = new d(0);

    @Deprecated
    @NotNull
    public static final String DISH_TAB_ID = "DISH";

    @Deprecated
    @NotNull
    public static final String RESTAURANT_TAB_ID = "RESTAURANT";

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    @NotNull
    private final ISearchMoreOptionsJsonApi getMoreOptionsJsonApi;

    @NotNull
    private final ISearchMoreOptionsProtoApi getMoreOptionsProtoApi;

    @NotNull
    private final ISearchInlineAdsJsonApi searchInlineAdsJsonApi;

    @NotNull
    private final ISearchInlineAdsProtobufApi searchInlineAdsProtobufApi;

    @NotNull
    private final ISearchResultsJsonApi searchJsonApi;

    @NotNull
    private final ISearchResultsProtobufAPI searchProtobufAPI;

    @NotNull
    private final ISearchSuggestionsJsonApi suggestionsJsonApi;

    @NotNull
    private final ISearchSuggestionsProtobufAPI suggestionsProtoApi;

    public e(ISearchResultsProtobufAPI iSearchResultsProtobufAPI, ISearchResultsJsonApi iSearchResultsJsonApi, ISearchMoreOptionsJsonApi iSearchMoreOptionsJsonApi, ISearchMoreOptionsProtoApi iSearchMoreOptionsProtoApi, ISearchSuggestionsJsonApi iSearchSuggestionsJsonApi, ISearchSuggestionsProtobufAPI iSearchSuggestionsProtobufAPI, ISearchInlineAdsJsonApi iSearchInlineAdsJsonApi, ISearchInlineAdsProtobufApi iSearchInlineAdsProtobufApi, in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.searchProtobufAPI = iSearchResultsProtobufAPI;
        this.searchJsonApi = iSearchResultsJsonApi;
        this.getMoreOptionsJsonApi = iSearchMoreOptionsJsonApi;
        this.getMoreOptionsProtoApi = iSearchMoreOptionsProtoApi;
        this.suggestionsJsonApi = iSearchSuggestionsJsonApi;
        this.suggestionsProtoApi = iSearchSuggestionsProtobufAPI;
        this.searchInlineAdsJsonApi = iSearchInlineAdsJsonApi;
        this.searchInlineAdsProtobufApi = iSearchInlineAdsProtobufApi;
        this.appBuildDetails = aVar;
    }

    @Override // in.swiggy.android.tejas.feature.search.api.dishadd.ISearchMoreOptionsApi
    public final t getMoreOptionsFromRestaurant(double d2, double d3, ItemAddedPostableRequest itemAddedPostableRequest) {
        itemAddedPostableRequest.getClass();
        return ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g() ? this.getMoreOptionsProtoApi.getMoreOptionsFromRestaurant(d2, d3, itemAddedPostableRequest) : this.getMoreOptionsJsonApi.getMoreOptionsFromRestaurant(d2, d3, itemAddedPostableRequest);
    }

    @Override // in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsPLApi
    public final t getPLSearchSuggestions(String str, double d2, double d3, in.swiggy.android.tejas.feature.search.request.suggestions.a aVar, in.swiggy.android.tejas.feature.common.a aVar2) {
        aVar.getClass();
        return ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g() ? this.suggestionsProtoApi.getPLSearchSuggestions(str, d2, d3, aVar, aVar2) : this.suggestionsJsonApi.getPLSearchSuggestions(str, d2, d3, aVar, aVar2);
    }

    @Override // in.swiggy.android.tejas.feature.search.api.results.ISearchResultsApi
    public final Object getPreSearchLayoutSection(double d2, double d3, in.swiggy.android.tejas.feature.search.request.a aVar, kotlin.coroutines.d dVar) {
        return ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g() ? this.searchProtobufAPI.getPreSearchLayoutSection(d2, d3, aVar, dVar) : this.searchJsonApi.getPreSearchLayoutSection(d2, d3, aVar, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.search.api.suggestion.ISearchInlineAdsApi
    public final t getSearchInlineCollection(String str, String str2, String str3, String str4, Object obj) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        return ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g() ? this.searchInlineAdsProtobufApi.evaluatePage(str, str2, str3, str4, obj) : this.searchInlineAdsJsonApi.evaluatePageJson(str, str2, str3, str4, obj);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    @Override // in.swiggy.android.tejas.feature.search.api.results.ISearchResultsApi
    public final t getSearchResults(String str, double d2, double d3, SRPPostableRequest sRPPostableRequest, in.swiggy.android.tejas.feature.common.a aVar, boolean z) {
        String str2;
        sRPPostableRequest.getClass();
        if (!z) {
            return ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g() ? this.searchProtobufAPI.getSearchResults(str, d2, d3, sRPPostableRequest, aVar) : this.searchJsonApi.getSearchResults(str, d2, d3, sRPPostableRequest, aVar);
        }
        if (str != null) {
            Locale locale = Locale.ROOT;
            String strQ = o6.q(locale, str, locale);
            if (strQ.equals(DISH_TAB_ID) || strQ.equals(RESTAURANT_TAB_ID)) {
                str2 = strQ;
            } else {
                str2 = null;
            }
        } else {
            str2 = null;
        }
        if (((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g()) {
            ISearchResultsProtobufAPI iSearchResultsProtobufAPI = this.searchProtobufAPI;
            return str2 == null ? iSearchResultsProtobufAPI.getAiSearchResults(d2, d3, sRPPostableRequest, aVar) : iSearchResultsProtobufAPI.getAiSearchResultsForTab(str2, d2, d3, sRPPostableRequest, aVar);
        }
        String str3 = str2;
        ISearchResultsJsonApi iSearchResultsJsonApi = this.searchJsonApi;
        return str3 == null ? iSearchResultsJsonApi.getAiSearchResults(d2, d3, sRPPostableRequest, aVar) : iSearchResultsJsonApi.getAiSearchResultsForTab(str3, d2, d3, sRPPostableRequest, aVar);
    }
}
