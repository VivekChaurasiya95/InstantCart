package in.swiggy.android.tejas.feature.search.api.suggestion;

import in.swiggy.android.tejas.feature.landing.d;
import in.swiggy.android.tejas.feature.search.request.suggestions.a;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JQ\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tH'¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/search/api/suggestion/ISearchSuggestionsProtobufAPI;", "", "", "tabId", "", b.LATITUDE, b.LONGITUDE, "Lin/swiggy/android/tejas/feature/search/request/suggestions/a;", "searchRequest", "Lin/swiggy/android/tejas/feature/common/a;", d.COMMON_HEADERS_KEY, "Lio/reactivex/t;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getPLSearchSuggestions", "(Ljava/lang/String;DDLin/swiggy/android/tejas/feature/search/request/suggestions/a;Lin/swiggy/android/tejas/feature/common/a;)Lio/reactivex/t;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ISearchSuggestionsProtobufAPI {
    static /* synthetic */ t getPLSearchSuggestions$default(ISearchSuggestionsProtobufAPI iSearchSuggestionsProtobufAPI, String str, double d2, double d3, a aVar, in.swiggy.android.tejas.feature.common.a aVar2, int i2, Object obj) {
        if (obj == null) {
            return iSearchSuggestionsProtobufAPI.getPLSearchSuggestions(str, d2, d3, aVar, (i2 & 16) != 0 ? null : aVar2);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getPLSearchSuggestions");
        return null;
    }

    @k
    @POST("api/v1/auto-suggest/{tabId}")
    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> getPLSearchSuggestions(@Path("tabId") String tabId, @Query("lat") double latitude, @Query("lng") double longitude, @Body @NotNull a searchRequest, @Header(d.COMMON_HEADERS_KEY) in.swiggy.android.tejas.feature.common.a commonHeaders);
}
