package in.swiggy.android.tejas.feature.search;

import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.SecondaryFacetRequest;
import in.swiggy.android.tejas.feature.search.api.dishadd.ISearchMoreOptionsApi;
import in.swiggy.android.tejas.feature.search.api.e;
import in.swiggy.android.tejas.feature.search.api.results.ISearchResultsApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchInlineAdsApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsPLApi;
import in.swiggy.android.tejas.feature.search.request.AipSearchRequest;
import in.swiggy.android.tejas.feature.search.request.srp.SRPPostableRequest;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import io.reactivex.t;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private static final b Companion = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f66149a = 0;

    @NotNull
    private final in.swiggy.android.tejas.feature.search.api.b collectionDishSearchApi;

    @NotNull
    private final in.swiggy.android.tejas.api.c errorChecker;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c errorTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c exceptionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c listingResponseTransformer;

    @NotNull
    private final ISearchInlineAdsApi searchInlineAdsApi;

    @NotNull
    private final ISearchMoreOptionsApi searchMoreOptionsApi;

    @NotNull
    private final ISearchResultsApi searchResultsApi;

    @NotNull
    private final ISearchSuggestionsApi suggestionsApi;

    @NotNull
    private final ISearchSuggestionsPLApi suggestionsPLApi;

    public c(ISearchSuggestionsApi iSearchSuggestionsApi, e eVar, e eVar2, e eVar3, e eVar4, in.swiggy.android.tejas.feature.search.api.b bVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.api.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.e eVar5) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        this.suggestionsApi = iSearchSuggestionsApi;
        this.searchResultsApi = eVar;
        this.searchInlineAdsApi = eVar2;
        this.searchMoreOptionsApi = eVar3;
        this.suggestionsPLApi = eVar4;
        this.collectionDishSearchApi = bVar;
        this.listingResponseTransformer = cVar;
        this.errorChecker = cVar2;
        this.errorTransformer = cVar3;
        this.exceptionTransformer = eVar5;
    }

    public static io.reactivex.internal.operators.maybe.e a(c cVar, Throwable th) {
        th.getClass();
        s sVar = (s) cVar.exceptionTransformer.transform(th);
        return t.b(sVar != null ? new g(sVar, null, null, 30) : null);
    }

    public static f b(c cVar, Response response) {
        response.getClass();
        return r.INSTANCE.b(response, cVar.errorChecker, cVar.listingResponseTransformer, cVar.errorTransformer);
    }

    public static f c(c cVar, Response response) {
        response.getClass();
        return r.INSTANCE.b(response, cVar.errorChecker, cVar.listingResponseTransformer, cVar.errorTransformer);
    }

    public static io.reactivex.internal.operators.maybe.e d(c cVar, Throwable th) {
        th.getClass();
        s sVar = (s) cVar.exceptionTransformer.transform(th);
        return t.b(sVar != null ? new g(sVar, null, null, 30) : null);
    }

    public static io.reactivex.internal.operators.maybe.e e(c cVar, Throwable th) {
        th.getClass();
        s sVar = (s) cVar.exceptionTransformer.transform(th);
        return t.b(sVar != null ? new g(sVar, null, null, 30) : null);
    }

    public static io.reactivex.internal.operators.maybe.e f(c cVar, Throwable th) {
        th.getClass();
        s sVar = (s) cVar.exceptionTransformer.transform(th);
        return t.b(sVar != null ? new g(sVar, null, null, 30) : null);
    }

    public static f g(c cVar, Response response) {
        response.getClass();
        return r.INSTANCE.b(response, cVar.errorChecker, cVar.listingResponseTransformer, cVar.errorTransformer);
    }

    public static f h(c cVar, Response response) {
        response.getClass();
        return r.INSTANCE.b(response, cVar.errorChecker, cVar.listingResponseTransformer, cVar.errorTransformer);
    }

    public final io.reactivex.internal.operators.single.b i(double d2, double d3, String str) {
        str.getClass();
        t tVarA = this.collectionDishSearchApi.a(new AipSearchRequest(str, Boolean.TRUE, 28), d2, d3);
        in.swiggy.android.tejas.feature.order.a aVar = new in.swiggy.android.tejas.feature.order.a(12, new a(this, 2));
        tVarA.getClass();
        return new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.single.b(tVarA, aVar, 2), new in.swiggy.android.tejas.feature.order.a(13, new a(this, 3)), 1);
    }

    public final io.reactivex.internal.operators.single.b j(String str, double d2, double d3, in.swiggy.android.tejas.feature.restaurant.model.d dVar) {
        t<Response<com.swiggy.gandalf.widgets.v2.Response>> searchInlineCollection = this.searchInlineAdsApi.getSearchInlineCollection("dineout_collection", String.valueOf(d2), String.valueOf(d3), str, dVar);
        in.swiggy.android.tejas.feature.order.a aVar = new in.swiggy.android.tejas.feature.order.a(14, new a(this, 0));
        searchInlineCollection.getClass();
        return new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.single.b(searchInlineCollection, aVar, 2), new in.swiggy.android.tejas.feature.order.a(15, new a(this, 4)), 1);
    }

    public final io.reactivex.internal.operators.single.b k(String str, double d2, double d3, in.swiggy.android.tejas.feature.search.request.suggestions.a aVar, in.swiggy.android.tejas.feature.common.a aVar2) {
        t<Response<com.swiggy.gandalf.widgets.v2.Response>> pLSearchSuggestions = this.suggestionsPLApi.getPLSearchSuggestions(str, d2, d3, aVar, aVar2);
        in.swiggy.android.tejas.feature.order.a aVar3 = new in.swiggy.android.tejas.feature.order.a(18, new a(this, 7));
        pLSearchSuggestions.getClass();
        return new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.single.b(pLSearchSuggestions, aVar3, 2), new in.swiggy.android.tejas.feature.order.a(11, new a(this, 1)), 1);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object l(double d2, double d3, in.swiggy.android.tejas.feature.search.request.a aVar, ContinuationImpl continuationImpl) {
        SearchManager$getPreSearchLayoutSection$1 searchManager$getPreSearchLayoutSection$1;
        if (continuationImpl instanceof SearchManager$getPreSearchLayoutSection$1) {
            searchManager$getPreSearchLayoutSection$1 = (SearchManager$getPreSearchLayoutSection$1) continuationImpl;
            int i2 = searchManager$getPreSearchLayoutSection$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchManager$getPreSearchLayoutSection$1.label = i2 - Integer.MIN_VALUE;
            } else {
                searchManager$getPreSearchLayoutSection$1 = new SearchManager$getPreSearchLayoutSection$1(this, continuationImpl);
            }
        } else {
            searchManager$getPreSearchLayoutSection$1 = new SearchManager$getPreSearchLayoutSection$1(this, continuationImpl);
        }
        SearchManager$getPreSearchLayoutSection$1 searchManager$getPreSearchLayoutSection$2 = searchManager$getPreSearchLayoutSection$1;
        Object preSearchLayoutSection = searchManager$getPreSearchLayoutSection$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchManager$getPreSearchLayoutSection$2.label;
        try {
            if (i3 == 0) {
                l.b(preSearchLayoutSection);
                ISearchResultsApi iSearchResultsApi = this.searchResultsApi;
                searchManager$getPreSearchLayoutSection$2.L$0 = null;
                searchManager$getPreSearchLayoutSection$2.D$0 = d2;
                searchManager$getPreSearchLayoutSection$2.D$1 = d3;
                searchManager$getPreSearchLayoutSection$2.label = 1;
                preSearchLayoutSection = iSearchResultsApi.getPreSearchLayoutSection(d2, d3, aVar, searchManager$getPreSearchLayoutSection$2);
                if (preSearchLayoutSection == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(preSearchLayoutSection);
            }
            return r.INSTANCE.b((Response) preSearchLayoutSection, this.errorChecker, this.listingResponseTransformer, this.errorTransformer);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            s qVar = (s) this.exceptionTransformer.transform(e3);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }

    public final io.reactivex.internal.operators.single.b m(in.swiggy.android.tejas.feature.search.request.srp.g gVar, in.swiggy.android.tejas.feature.common.a aVar) {
        String query = gVar.getQuery();
        String metadata = gVar.getMetadata();
        String trackingId = gVar.getTrackingId();
        String submitAction = gVar.getSubmitAction();
        String suggestType = gVar.getSuggestType();
        boolean sldEnabled = gVar.getSldEnabled();
        Map facets = gVar.getFacets();
        String queryUniqueId = gVar.getQueryUniqueId();
        String trySpellCorrection = gVar.getTrySpellCorrection();
        String sortKey = gVar.getSortKey();
        String category = gVar.getCategory();
        Boolean redirection = gVar.getRedirection();
        List supportedTabs = gVar.getSupportedTabs();
        String requestedTabId = gVar.getRequestedTabId();
        String searchOperation = gVar.getSearchOperation();
        List marketPlace = gVar.getMarketPlace();
        List supportedMarketplaces = gVar.getSupportedMarketplaces();
        String categoryPage = gVar.getCategoryPage();
        boolean isSimilarRxFlow = gVar.getIsSimilarRxFlow();
        Map metadataMap = gVar.getMetadataMap();
        String entityType = gVar.getEntityType();
        Map deselectedFacets = gVar.getDeselectedFacets();
        String userSignalKey = gVar.getUserSignalKey();
        String userSignalValue = gVar.getUserSignalValue();
        String rememberUserSignal = gVar.getRememberUserSignal();
        Map secondaryFacets = gVar.getSecondaryFacets();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (secondaryFacets != null) {
            for (Map.Entry entry : secondaryFacets.entrySet()) {
                String str = query;
                String str2 = (String) entry.getKey();
                List<Facet> list = (List) entry.getValue();
                String str3 = metadata;
                ArrayList arrayList = new ArrayList();
                for (Facet facet : list) {
                    String str4 = trackingId;
                    String title = facet.getTitle();
                    String str5 = submitAction;
                    String operator = facet.getOperator();
                    String str6 = suggestType;
                    String id = facet.getId();
                    arrayList.add(new SecondaryFacetRequest(id, title, operator));
                    sldEnabled = sldEnabled;
                    trackingId = str4;
                    submitAction = str5;
                    suggestType = str6;
                }
                linkedHashMap.put(str2, arrayList);
                metadata = str3;
                query = str;
            }
        }
        SRPPostableRequest sRPPostableRequest = new SRPPostableRequest(query, metadata, trackingId, submitAction, suggestType, sldEnabled, facets, queryUniqueId, trySpellCorrection, sortKey, category, redirection, supportedTabs, requestedTabId, searchOperation, marketPlace, supportedMarketplaces, categoryPage, Boolean.valueOf(isSimilarRxFlow), metadataMap, entityType, deselectedFacets, userSignalKey, userSignalValue, rememberUserSignal, gVar.getShowIntentLocation(), linkedHashMap, gVar.getGuidedFacets());
        t<Response<com.swiggy.gandalf.widgets.v2.Response>> searchResults = this.searchResultsApi.getSearchResults(gVar.getTabId(), gVar.getLatitude(), gVar.getLongitude(), sRPPostableRequest, aVar, gVar.getIsAiSearch());
        in.swiggy.android.tejas.feature.order.a aVar2 = new in.swiggy.android.tejas.feature.order.a(16, new a(this, 5));
        searchResults.getClass();
        return new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.single.b(searchResults, aVar2, 2), new in.swiggy.android.tejas.feature.order.a(17, new a(this, 6)), 1);
    }
}
