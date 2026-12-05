package in.swiggy.android.tejas.feature.search.api.results;

import in.swiggy.android.tejas.feature.common.a;
import in.swiggy.android.tejas.feature.landing.d;
import in.swiggy.android.tejas.feature.search.request.srp.SRPPostableRequest;
import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b;
import io.reactivex.t;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\t\u0010\nJS\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/search/api/results/ISearchResultsApi;", "", "", b.LATITUDE, b.LONGITUDE, "Lin/swiggy/android/tejas/feature/search/request/a;", "request", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getPreSearchLayoutSection", "(DDLin/swiggy/android/tejas/feature/search/request/a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "tabId", "Lin/swiggy/android/tejas/feature/search/request/srp/SRPPostableRequest;", "searchRequest", "Lin/swiggy/android/tejas/feature/common/a;", d.COMMON_HEADERS_KEY, "", "isAiSearch", "Lio/reactivex/t;", "getSearchResults", "(Ljava/lang/String;DDLin/swiggy/android/tejas/feature/search/request/srp/SRPPostableRequest;Lin/swiggy/android/tejas/feature/common/a;Z)Lio/reactivex/t;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ISearchResultsApi {
    static /* synthetic */ t getSearchResults$default(ISearchResultsApi iSearchResultsApi, String str, double d2, double d3, SRPPostableRequest sRPPostableRequest, a aVar, boolean z, int i2, Object obj) {
        if (obj == null) {
            return iSearchResultsApi.getSearchResults(str, d2, d3, sRPPostableRequest, (i2 & 16) != 0 ? null : aVar, (i2 & 32) != 0 ? false : z);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getSearchResults");
        return null;
    }

    Object getPreSearchLayoutSection(double d2, double d3, @NotNull in.swiggy.android.tejas.feature.search.request.a aVar, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> getSearchResults(String tabId, double latitude, double longitude, @NotNull SRPPostableRequest searchRequest, a commonHeaders, boolean isAiSearch);
}
