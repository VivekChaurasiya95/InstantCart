package in.swiggy.android.tejas.feature.search.api.results;

import in.swiggy.android.tejas.feature.search.request.AipSearchRequest;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import io.reactivex.t;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JO\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0014\b\u0001\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H'¢\u0006\u0004\b\r\u0010\u000eJO\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0014\b\u0001\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H'¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/search/api/results/IAipSearchAPI;", "", "Lin/swiggy/android/tejas/feature/search/request/AipSearchRequest;", "request", "", "lat", "lng", "", "", "headers", "Lio/reactivex/t;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getAipSearchResponse", "(Lin/swiggy/android/tejas/feature/search/request/AipSearchRequest;DDLjava/util/Map;)Lio/reactivex/t;", "getAipSearchJsonResponse", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IAipSearchAPI {
    @POST("/api/v1/menu/search/json")
    @l
    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> getAipSearchJsonResponse(@Body @NotNull AipSearchRequest request, @Query("lat") double lat, @Query("lng") double lng, @HeaderMap @NotNull Map<String, String> headers);

    @k
    @POST("/api/v1/menu/search")
    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> getAipSearchResponse(@Body @NotNull AipSearchRequest request, @Query("lat") double lat, @Query("lng") double lng, @HeaderMap @NotNull Map<String, String> headers);
}
