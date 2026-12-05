package in.swiggy.android.tejas.feature.search.api.results;

import in.swiggy.android.tejas.feature.search.request.CollectionSearchRequest;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import io.reactivex.t;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J9\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\f\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/search/api/results/ICollectionSearchAPI;", "", "Lin/swiggy/android/tejas/feature/search/request/CollectionSearchRequest;", "request", "", "lat", "lng", "Lio/reactivex/t;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getCollectionSearchResponse", "(Lin/swiggy/android/tejas/feature/search/request/CollectionSearchRequest;DD)Lio/reactivex/t;", "getCollectionSearchJsonResponse", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ICollectionSearchAPI {
    @POST("/api/v1/menu/search/json")
    @l
    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> getCollectionSearchJsonResponse(@Body @NotNull CollectionSearchRequest request, @Query("lat") double lat, @Query("lng") double lng);

    @k
    @POST("/api/v1/menu/search")
    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> getCollectionSearchResponse(@Body @NotNull CollectionSearchRequest request, @Query("lat") double lat, @Query("lng") double lng);
}
