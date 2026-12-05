package in.swiggy.android.tejas.feature.search.api.results;

import in.swiggy.android.tejas.feature.common.a;
import in.swiggy.android.tejas.feature.landing.d;
import in.swiggy.android.tejas.feature.search.request.srp.SRPPostableRequest;
import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b;
import in.swiggy.android.tejas.network.utils.k;
import io.reactivex.t;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J4\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\t\u0010\nJQ\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00112\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u000e\u001a\u00020\r2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000fH'¢\u0006\u0004\b\u0012\u0010\u0013JE\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00112\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u000e\u001a\u00020\r2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000fH'¢\u0006\u0004\b\u0014\u0010\u0015JO\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00112\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u000e\u001a\u00020\r2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000fH'¢\u0006\u0004\b\u0016\u0010\u0013¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/search/api/results/ISearchResultsProtobufAPI;", "", "", b.LATITUDE, b.LONGITUDE, "Lin/swiggy/android/tejas/feature/search/request/a;", "request", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getPreSearchLayoutSection", "(DDLin/swiggy/android/tejas/feature/search/request/a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "tabId", "Lin/swiggy/android/tejas/feature/search/request/srp/SRPPostableRequest;", "searchRequest", "Lin/swiggy/android/tejas/feature/common/a;", d.COMMON_HEADERS_KEY, "Lio/reactivex/t;", "getSearchResults", "(Ljava/lang/String;DDLin/swiggy/android/tejas/feature/search/request/srp/SRPPostableRequest;Lin/swiggy/android/tejas/feature/common/a;)Lio/reactivex/t;", "getAiSearchResults", "(DDLin/swiggy/android/tejas/feature/search/request/srp/SRPPostableRequest;Lin/swiggy/android/tejas/feature/common/a;)Lio/reactivex/t;", "getAiSearchResultsForTab", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ISearchResultsProtobufAPI {
    static /* synthetic */ t getAiSearchResults$default(ISearchResultsProtobufAPI iSearchResultsProtobufAPI, double d2, double d3, SRPPostableRequest sRPPostableRequest, a aVar, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getAiSearchResults");
            return null;
        }
        if ((i2 & 8) != 0) {
            aVar = null;
        }
        return iSearchResultsProtobufAPI.getAiSearchResults(d2, d3, sRPPostableRequest, aVar);
    }

    static /* synthetic */ t getAiSearchResultsForTab$default(ISearchResultsProtobufAPI iSearchResultsProtobufAPI, String str, double d2, double d3, SRPPostableRequest sRPPostableRequest, a aVar, int i2, Object obj) {
        if (obj == null) {
            return iSearchResultsProtobufAPI.getAiSearchResultsForTab(str, d2, d3, sRPPostableRequest, (i2 & 16) != 0 ? null : aVar);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getAiSearchResultsForTab");
        return null;
    }

    static /* synthetic */ t getSearchResults$default(ISearchResultsProtobufAPI iSearchResultsProtobufAPI, String str, double d2, double d3, SRPPostableRequest sRPPostableRequest, a aVar, int i2, Object obj) {
        if (obj == null) {
            return iSearchResultsProtobufAPI.getSearchResults(str, d2, d3, sRPPostableRequest, (i2 & 16) != 0 ? null : aVar);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getSearchResults");
        return null;
    }

    @k
    @POST("api/v1/ai-search/")
    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> getAiSearchResults(@Query("lat") double latitude, @Query("lng") double longitude, @Body @NotNull SRPPostableRequest searchRequest, @Header(d.COMMON_HEADERS_KEY) a commonHeaders);

    @k
    @POST("api/v1/ai-search/{tabId}")
    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> getAiSearchResultsForTab(@Path("tabId") @NotNull String tabId, @Query("lat") double latitude, @Query("lng") double longitude, @Body @NotNull SRPPostableRequest searchRequest, @Header(d.COMMON_HEADERS_KEY) a commonHeaders);

    @k
    @POST("api/v1/layout-section/PRE_SEARCH")
    Object getPreSearchLayoutSection(@Query("lat") double d2, @Query("lng") double d3, @Body @NotNull in.swiggy.android.tejas.feature.search.request.a aVar, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("api/v3/search/{tabId}")
    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> getSearchResults(@Path("tabId") String tabId, @Query("lat") double latitude, @Query("lng") double longitude, @Body @NotNull SRPPostableRequest searchRequest, @Header(d.COMMON_HEADERS_KEY) a commonHeaders);
}
