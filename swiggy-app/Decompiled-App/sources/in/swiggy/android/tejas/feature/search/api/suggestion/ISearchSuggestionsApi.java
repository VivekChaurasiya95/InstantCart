package in.swiggy.android.tejas.feature.search.api.suggestion;

import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.feature.search.models.network.response.suggestions.b;
import io.reactivex.t;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/search/api/suggestion/ISearchSuggestionsApi;", "", "", "query", "Lin/swiggy/android/tejas/feature/search/request/suggestions/b;", "searchSuggestionsRequest", "Lio/reactivex/t;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/b;", "getSearchSuggestions", "(Ljava/lang/String;Lin/swiggy/android/tejas/feature/search/request/suggestions/b;)Lio/reactivex/t;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ISearchSuggestionsApi {
    @POST("api/search/suggest/v1")
    @NotNull
    t<a<b>> getSearchSuggestions(@NotNull @Query("q") String query, @Body @NotNull in.swiggy.android.tejas.feature.search.request.suggestions.b searchSuggestionsRequest);
}
